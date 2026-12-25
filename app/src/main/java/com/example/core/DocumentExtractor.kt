package com.example.core

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.pdf.PdfRenderer
import android.net.Uri
import android.provider.OpenableColumns
import android.util.Xml
import com.example.data.model.SourceKind
import com.example.data.model.UploadedSource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.xmlpull.v1.XmlPullParser
import java.io.BufferedReader
import java.io.ByteArrayOutputStream
import java.io.InputStream
import java.io.InputStreamReader
import java.util.UUID
import java.util.concurrent.TimeUnit
import java.util.zip.ZipInputStream

object DocumentExtractor {
    private const val MAX_TEXT_CHARS = 120_000
    private const val MAX_PDF_PAGES = 6
    private const val MAX_URL_BYTES = 12_000_000

    private val httpClient by lazy {
        OkHttpClient.Builder()
            .connectTimeout(12, TimeUnit.SECONDS)
            .readTimeout(15, TimeUnit.SECONDS)
            .followRedirects(true)
            .build()
    }

    suspend fun extractFromUri(context: Context, uri: Uri): Result<UploadedSource> =
        withContext(Dispatchers.IO) {
            runCatching {
                val displayName = resolveDisplayName(context, uri)
                val mimeType = context.contentResolver.getType(uri).orEmpty().lowercase()
                val lowerName = displayName.lowercase()

                when {
                    mimeType.contains("pdf") || lowerName.endsWith(".pdf") -> {
                        val bitmaps = renderPdfPages(context, uri, MAX_PDF_PAGES)
                        if (bitmaps.isEmpty()) {
                            throw IllegalStateException("Could not read pages from PDF '$displayName'.")
                        }
                        UploadedSource(
                            id = UUID.randomUUID().toString(),
                            name = displayName,
                            kind = SourceKind.PDF,
                            pageBitmaps = bitmaps,
                            infoLabel = "${bitmaps.size} page${if (bitmaps.size == 1) "" else "s"} rendered"
                        )
                    }

                    mimeType.contains("wordprocessingml") || lowerName.endsWith(".docx") -> {
                        val text = context.contentResolver.openInputStream(uri)?.use { stream ->
                            extractDocxText(stream)
                        }.orEmpty().take(MAX_TEXT_CHARS)
                        if (text.isBlank()) {
                            throw IllegalStateException("No readable text found inside '$displayName'.")
                        }
                        UploadedSource(
                            id = UUID.randomUUID().toString(),
                            name = displayName,
                            kind = SourceKind.DOCX,
                            extractedText = text,
                            infoLabel = "${text.length} chars extracted"
                        )
                    }

                    mimeType == "application/msword" || lowerName.endsWith(".doc") -> {
                        val text = context.contentResolver.openInputStream(uri)?.use { stream ->
                            extractLegacyDocText(stream)
                        }.orEmpty().take(MAX_TEXT_CHARS)
                        if (text.length < 40) {
                            throw IllegalStateException(
                                "Legacy binary .doc couldn't be fully parsed. Please re-save '$displayName' as .docx or .pdf."
                            )
                        }
                        UploadedSource(
                            id = UUID.randomUUID().toString(),
                            name = displayName,
                            kind = SourceKind.DOCX,
                            extractedText = text,
                            infoLabel = "${text.length} chars extracted"
                        )
                    }

                    else -> {
                        val text = context.contentResolver.openInputStream(uri)?.use { stream ->
                            BufferedReader(InputStreamReader(stream, Charsets.UTF_8)).readText()
                        }.orEmpty().take(MAX_TEXT_CHARS)
                        if (text.isBlank()) {
                            throw IllegalStateException("File '$displayName' appears to be empty.")
                        }
                        UploadedSource(
                            id = UUID.randomUUID().toString(),
                            name = displayName,
                            kind = SourceKind.TXT,
                            extractedText = text,
                            infoLabel = "${text.length} chars loaded"
                        )
                    }
                }
            }
        }

    suspend fun extractFromUrl(rawUrl: String): Result<UploadedSource> =
        withContext(Dispatchers.IO) {
            runCatching {
                val normalized = validateSafeHttpsUrl(rawUrl)
                val parsedUri = Uri.parse(normalized)
                val host = parsedUri.host.orEmpty()

                val request = Request.Builder()
                    .url(normalized)
                    .header("User-Agent", "Mozilla/5.0 (Linux; Android 14) ScholarDesk/1.0")
                    .build()

                httpClient.newCall(request).execute().use { response ->
                    if (!response.isSuccessful) {
                        throw IllegalStateException("Website returned HTTP ${response.code}. Try another link or paste the text.")
                    }
                    val contentType = response.header("Content-Type").orEmpty().lowercase()
                    val bodyStream = response.body?.byteStream()
                        ?: throw IllegalStateException("Empty response from website.")
                    val bytes = bodyStream.readUpTo(MAX_URL_BYTES)
                    val lowerUrl = normalized.lowercase()

                    when {
                        contentType.contains("pdf") || lowerUrl.substringBefore('?').endsWith(".pdf") -> {
                            throw IllegalStateException("Direct PDF link detected. Use the Paper Solver 'Fetch Link' button to download and process all PDF pages.")
                        }
                        contentType.contains("text/plain") || lowerUrl.substringBefore('?').endsWith(".txt") -> {
                            val cleanText = String(bytes, Charsets.UTF_8).trim().take(MAX_TEXT_CHARS)
                            if (cleanText.length < 10) {
                                throw IllegalStateException("Text file at $host appears empty.")
                            }
                            UploadedSource(
                                id = UUID.randomUUID().toString(),
                                name = host + (parsedUri.path?.take(22).orEmpty()),
                                kind = SourceKind.URL,
                                extractedText = cleanText,
                                infoLabel = "${cleanText.length} chars fetched"
                            )
                        }
                        else -> {
                            val rawHtml = String(bytes, Charsets.UTF_8)
                            val cleanText = htmlToReadableText(rawHtml).take(MAX_TEXT_CHARS)
                            if (cleanText.length < 40) {
                                throw IllegalStateException("Could not extract readable text from $host. Try pasting the text instead.")
                            }
                            UploadedSource(
                                id = UUID.randomUUID().toString(),
                                name = host + (parsedUri.path?.take(22).orEmpty()),
                                kind = SourceKind.URL,
                                extractedText = cleanText,
                                infoLabel = "${cleanText.length} chars fetched"
                            )
                        }
                    }
                }
            }
        }

    data class FetchedLinkPayload(
        val displayName: String,
        val extractedText: String = "",
        val cachedPdfFile: java.io.File? = null,
        val pdfPageCount: Int = 0
    )

    private fun validateSafeHttpsUrl(rawUrl: String): String {
        val trimmed = rawUrl.trim()
        if (trimmed.isBlank()) {
            throw IllegalArgumentException("Enter a valid HTTPS URL.")
        }
        val normalized = when {
            trimmed.startsWith("https://", true) -> trimmed
            trimmed.startsWith("http://", true) -> "https://" + trimmed.substring(7)
            else -> "https://$trimmed"
        }
        val uri = Uri.parse(normalized)
        val host = uri.host?.lowercase().orEmpty()
        if (host.isBlank() || !host.contains('.')) {
            throw IllegalArgumentException("Enter a valid public website URL (e.g. https://example.com/paper.pdf).")
        }
        if (host == "localhost" ||
            host.startsWith("127.") ||
            host.startsWith("10.") ||
            host.startsWith("192.168.") ||
            host.startsWith("169.254.") ||
            host.startsWith("0.") ||
            host == "::1" ||
            host.endsWith(".local")
        ) {
            throw IllegalArgumentException("Private or local network URLs are blocked for security.")
        }
        return normalized
    }

    suspend fun fetchPaperFromUrl(context: Context, rawUrl: String): Result<FetchedLinkPayload> =
        withContext(Dispatchers.IO) {
            runCatching {
                val normalized = validateSafeHttpsUrl(rawUrl)
                val parsedUri = Uri.parse(normalized)
                val host = parsedUri.host.orEmpty()

                val request = Request.Builder()
                    .url(normalized)
                    .header("User-Agent", "Mozilla/5.0 (Linux; Android 14) ScholarDesk/1.0")
                    .build()

                httpClient.newCall(request).execute().use { response ->
                    if (!response.isSuccessful) {
                        throw IllegalStateException("Link returned HTTP ${response.code}. Check the URL and try again.")
                    }
                    val contentType = response.header("Content-Type").orEmpty().lowercase()
                    val bodyStream = response.body?.byteStream()
                        ?: throw IllegalStateException("Empty response from link.")
                    val bytes = bodyStream.readUpTo(MAX_URL_BYTES)
                    val pathLower = parsedUri.path.orEmpty().lowercase()
                    val name = (parsedUri.lastPathSegment?.takeIf { it.isNotBlank() } ?: host).take(48)

                    when {
                        contentType.contains("pdf") || pathLower.endsWith(".pdf") -> {
                            val dir = java.io.File(context.cacheDir, "fetched_papers").apply { mkdirs() }
                            val pdfFile = java.io.File(dir, "paper_${System.currentTimeMillis()}.pdf")
                            pdfFile.writeBytes(bytes)
                            val pageCount = countPdfPages(pdfFile)
                            if (pageCount <= 0) {
                                pdfFile.delete()
                                throw IllegalStateException("Downloaded file is not a valid readable PDF.")
                            }
                            FetchedLinkPayload(
                                displayName = name,
                                cachedPdfFile = pdfFile,
                                pdfPageCount = pageCount
                            )
                        }
                        contentType.contains("wordprocessingml") || pathLower.endsWith(".docx") -> {
                            val text = extractDocxText(java.io.ByteArrayInputStream(bytes)).take(MAX_TEXT_CHARS)
                            if (text.isBlank()) throw IllegalStateException("No readable text found in DOCX link.")
                            FetchedLinkPayload(displayName = name, extractedText = text)
                        }
                        contentType.contains("text/plain") || pathLower.endsWith(".txt") -> {
                            val text = String(bytes, Charsets.UTF_8).trim().take(MAX_TEXT_CHARS)
                            if (text.isBlank()) throw IllegalStateException("Text link appears empty.")
                            FetchedLinkPayload(displayName = name, extractedText = text)
                        }
                        else -> {
                            val text = htmlToReadableText(String(bytes, Charsets.UTF_8)).take(MAX_TEXT_CHARS)
                            if (text.length < 30) throw IllegalStateException("No readable text found at $host.")
                            FetchedLinkPayload(displayName = name, extractedText = text)
                        }
                    }
                }
            }
        }

    fun countPdfPages(file: java.io.File): Int = runCatching {
        android.os.ParcelFileDescriptor.open(file, android.os.ParcelFileDescriptor.MODE_READ_ONLY).use { pfd ->
            PdfRenderer(pfd).use { it.pageCount }
        }
    }.getOrDefault(0)

    fun countPdfPages(context: Context, uri: Uri): Int = runCatching {
        context.contentResolver.openFileDescriptor(uri, "r")?.use { pfd ->
            PdfRenderer(pfd).use { it.pageCount }
        } ?: 0
    }.getOrDefault(0)

    suspend fun renderPdfPageBatch(
        file: java.io.File,
        startPage: Int,
        count: Int,
        maxSide: Float = 1150f
    ): List<Bitmap> = withContext(Dispatchers.IO) {
        val out = mutableListOf<Bitmap>()
        runCatching {
            android.os.ParcelFileDescriptor.open(file, android.os.ParcelFileDescriptor.MODE_READ_ONLY).use { pfd ->
                PdfRenderer(pfd).use { renderer ->
                    val end = (startPage + count).coerceAtMost(renderer.pageCount)
                    for (i in startPage until end) {
                        renderer.openPage(i).use { page ->
                            val scale = (maxSide / maxOf(page.width, page.height)).coerceAtMost(1.8f)
                            val w = (page.width * scale).toInt().coerceAtLeast(1)
                            val h = (page.height * scale).toInt().coerceAtLeast(1)
                            val bmp = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
                            bmp.eraseColor(Color.WHITE)
                            page.render(bmp, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                            out.add(bmp)
                        }
                    }
                }
            }
        }
        out
    }

    suspend fun copyPdfUriToCache(context: Context, uri: Uri): Result<Pair<java.io.File, Int>> =
        withContext(Dispatchers.IO) {
            runCatching {
                val dir = java.io.File(context.cacheDir, "fetched_papers").apply { mkdirs() }
                val pdfFile = java.io.File(dir, "local_${System.currentTimeMillis()}.pdf")
                context.contentResolver.openInputStream(uri)?.use { input ->
                    pdfFile.outputStream().use { output -> input.copyTo(output) }
                } ?: throw IllegalStateException("Could not open PDF file.")
                val pages = countPdfPages(pdfFile)
                if (pages <= 0) {
                    pdfFile.delete()
                    throw IllegalStateException("No readable pages in this PDF.")
                }
                pdfFile to pages
            }
        }

    private fun resolveDisplayName(context: Context, uri: Uri): String {
        runCatching {
            context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use { cursor ->
                if (cursor.moveToFirst()) {
                    val idx = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                    if (idx >= 0) return cursor.getString(idx)
                }
            }
        }
        return uri.lastPathSegment?.substringAfterLast('/') ?: "Uploaded Document"
    }

    private fun renderPdfPages(context: Context, uri: Uri, maxPages: Int): List<Bitmap> {
        val pfd = context.contentResolver.openFileDescriptor(uri, "r") ?: return emptyList()
        val bitmaps = mutableListOf<Bitmap>()
        pfd.use { descriptor ->
            PdfRenderer(descriptor).use { renderer ->
                val count = renderer.pageCount.coerceAtMost(maxPages)
                for (i in 0 until count) {
                    renderer.openPage(i).use { page ->
                        val maxSide = 1100f
                        val scale = (maxSide / maxOf(page.width, page.height)).coerceAtMost(1.8f)
                        val w = (page.width * scale).toInt().coerceAtLeast(1)
                        val h = (page.height * scale).toInt().coerceAtLeast(1)
                        val bmp = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
                        bmp.eraseColor(Color.WHITE)
                        page.render(bmp, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                        bitmaps.add(bmp)
                    }
                }
            }
        }
        return bitmaps
    }

    private fun extractDocxText(inputStream: InputStream): String {
        val sb = StringBuilder()
        ZipInputStream(inputStream).use { zip ->
            var entry = zip.nextEntry
            while (entry != null) {
                if (entry.name == "word/document.xml") {
                    val parser = Xml.newPullParser()
                    parser.setInput(zip, "UTF-8")
                    var eventType = parser.eventType
                    while (eventType != XmlPullParser.END_DOCUMENT) {
                        when (eventType) {
                            XmlPullParser.START_TAG -> {
                                if (parser.name == "t") {
                                    sb.append(parser.nextText())
                                } else if (parser.name == "tab") {
                                    sb.append(" ")
                                }
                            }
                            XmlPullParser.END_TAG -> {
                                if (parser.name == "p") sb.append("\n")
                            }
                        }
                        eventType = parser.next()
                    }
                    break
                }
                entry = zip.nextEntry
            }
        }
        return sb.toString().replace(Regex("\n{3,}"), "\n\n").trim()
    }

    private fun extractLegacyDocText(inputStream: InputStream): String {
        val bytes = inputStream.readUpTo(200_000)
        val raw = String(bytes, Charsets.ISO_8859_1)
        val chunks = Regex("[A-Za-z0-9][A-Za-z0-9 ,.;:()'\"\\-?!/%\\n]{12,}")
            .findAll(raw)
            .map { it.value.trim() }
            .filter { it.count(Char::isLetter) > it.length * 0.45 }
            .toList()
        return chunks.joinToString("\n")
    }

    private fun htmlToReadableText(html: String): String {
        val withoutScripts = html
            .replace(Regex("(?is)<script[^>]*>.*?</script>"), " ")
            .replace(Regex("(?is)<style[^>]*>.*?</style>"), " ")
            .replace(Regex("(?is)<noscript[^>]*>.*?</noscript>"), " ")
            .replace(Regex("(?is)<!--.*?-->"), " ")
        val withBreaks = withoutScripts
            .replace(Regex("(?i)</(p|div|li|h[1-6]|tr|br)\\s*>"), "\n")
            .replace(Regex("(?i)<br\\s*/?>"), "\n")
        val stripped = withBreaks.replace(Regex("<[^>]+>"), " ")
        return stripped
            .replace("&nbsp;", " ")
            .replace("&amp;", "&")
            .replace("&lt;", "<")
            .replace("&gt;", ">")
            .replace("&quot;", "\"")
            .replace("&#39;", "'")
            .replace(Regex("[ \\t]+"), " ")
            .replace(Regex(" *\n *"), "\n")
            .replace(Regex("\n{3,}"), "\n\n")
            .trim()
    }

    private fun InputStream.readUpTo(maxBytes: Int): ByteArray {
        val output = ByteArrayOutputStream()
        val buffer = ByteArray(8 * 1024)
        var remaining = maxBytes
        while (remaining > 0) {
            val toRead = minOf(buffer.size, remaining)
            val count = read(buffer, 0, toRead)
            if (count == -1) break
            output.write(buffer, 0, count)
            remaining -= count
        }
        return output.toByteArray()
    }
}
