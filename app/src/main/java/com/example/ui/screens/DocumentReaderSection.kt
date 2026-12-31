package com.example.ui.screens

import android.content.Context
import android.graphics.Bitmap
import android.graphics.pdf.PdfRenderer
import android.net.Uri
import android.os.ParcelFileDescriptor
import android.provider.OpenableColumns
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.FolderOpen
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.CetOfflineHubStore
import com.example.core.StudyAudioPlayer
import com.example.data.CetQaBilingualHelper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.ByteArrayOutputStream
import java.util.Locale
import java.util.zip.ZipInputStream

private enum class DocKind { NONE, PDF, TEXT }

private fun queryDisplayName(context: Context, uri: Uri): String = runCatching {
    context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use { c ->
        if (c.moveToFirst()) c.getString(0) else null
    }
}.getOrNull() ?: uri.lastPathSegment?.substringAfterLast('/') ?: "Document"

private fun readDocxText(bytes: ByteArray): String {
    val xml = ZipInputStream(bytes.inputStream()).use { zis ->
        var entry = zis.nextEntry
        while (entry != null) {
            if (entry.name == "word/document.xml") {
                val out = ByteArrayOutputStream()
                zis.copyTo(out)
                return@use out.toString("UTF-8")
            }
            entry = zis.nextEntry
        }
        ""
    }
    if (xml.isBlank()) return "Could not locate word/document.xml inside this DOCX file."
    return xml
        .replace(Regex("</w:p>"), "\n")
        .replace(Regex("<w:tab[^>]*/?>"), "    ")
        .replace(Regex("<w:br[^>]*/?>"), "\n")
        .replace(Regex("<[^>]+>"), "")
        .replace("&amp;", "&")
        .replace("&lt;", "<")
        .replace("&gt;", ">")
        .replace("&quot;", "\"")
        .replace("&apos;", "'")
        .lines()
        .map { it.trimEnd() }
        .joinToString("\n")
        .replace(Regex("\n{3,}"), "\n\n")
        .trim()
}

private fun readLegacyDocBestEffort(bytes: ByteArray): String {
    // Extracts readable ASCII + Devanagari/UTF-16LE runs from legacy binary .doc without external dependencies
    val raw = String(bytes, Charsets.ISO_8859_1)
    val runs = Regex("[\\x20-\\x7E\\r\\n]{6,}").findAll(raw).map { it.value.trim() }.filter {
        it.length >= 6 && !it.startsWith("Root Entry") && !it.contains("Microsoft Word")
    }.toList()
    return if (runs.isNotEmpty()) {
        "[Legacy .doc preview — formatting may vary; save as .docx or .pdf for exact layout]\n\n" +
            runs.take(400).joinToString("\n")
    } else {
        "Unable to extract plain text from this legacy binary .doc file. Please convert it to .docx or .pdf."
    }
}

private fun stripBasicXml(xml: String): String = xml
    .replace(Regex("</(p|div|h[1-6]|li|tr|a:p)>", RegexOption.IGNORE_CASE), "\n")
    .replace(Regex("<br\\s*/?>", RegexOption.IGNORE_CASE), "\n")
    .replace(Regex("<[^>]+>"), " ")
    .replace("&amp;", "&").replace("&lt;", "<").replace("&gt;", ">")
    .replace("&quot;", "\"").replace("&apos;", "'").replace("&nbsp;", " ")
    .lines().map { it.trim().replace(Regex("\\s{2,}"), " ") }.filter { it.isNotBlank() }
    .joinToString("\n")

private fun readPptxText(bytes: ByteArray): String {
    val slides = mutableListOf<Pair<Int, String>>()
    ZipInputStream(bytes.inputStream()).use { zis ->
        var entry = zis.nextEntry
        while (entry != null) {
            val match = Regex("ppt/slides/slide(\\d+)\\.xml").matchEntire(entry.name)
            if (match != null) {
                val out = ByteArrayOutputStream()
                zis.copyTo(out)
                val slideNo = match.groupValues[1].toIntOrNull() ?: 0
                val txt = stripBasicXml(out.toString("UTF-8"))
                if (txt.isNotBlank()) slides.add(slideNo to "=== SLIDE $slideNo ===\n$txt")
            }
            entry = zis.nextEntry
        }
    }
    return slides.sortedBy { it.first }.joinToString("\n\n") { it.second }
        .ifBlank { "No readable slide text found in this PPTX file." }
}

private fun readXlsxText(bytes: ByteArray): String {
    val shared = mutableListOf<String>()
    var sheetXml = ""
    ZipInputStream(bytes.inputStream()).use { zis ->
        var entry = zis.nextEntry
        while (entry != null) {
            when {
                entry.name == "xl/sharedStrings.xml" -> {
                    val out = ByteArrayOutputStream(); zis.copyTo(out)
                    Regex("<si>(.*?)</si>", RegexOption.DOT_MATCHES_ALL).findAll(out.toString("UTF-8"))
                        .forEach { m -> shared.add(stripBasicXml(m.groupValues[1]).replace("\n", " ")) }
                }
                entry.name == "xl/worksheets/sheet1.xml" -> {
                    val out = ByteArrayOutputStream(); zis.copyTo(out)
                    sheetXml = out.toString("UTF-8")
                }
            }
            entry = zis.nextEntry
        }
    }
    if (shared.isEmpty() && sheetXml.isBlank()) return "No spreadsheet text found in XLSX file."
    val sb = StringBuilder("=== XLSX SHEET 1 PREVIEW ===\n\n")
    if (shared.isNotEmpty()) {
        sb.append(shared.take(250).chunked(5).joinToString("\n") { it.joinToString(" | ") })
    } else {
        sb.append(stripBasicXml(sheetXml).take(5000))
    }
    return sb.toString()
}

private fun readEpubText(bytes: ByteArray): String {
    val chapters = mutableListOf<Pair<String, String>>()
    ZipInputStream(bytes.inputStream()).use { zis ->
        var entry = zis.nextEntry
        while (entry != null) {
            val lower = entry.name.lowercase(Locale.US)
            if ((lower.endsWith(".xhtml") || lower.endsWith(".html") || lower.endsWith(".htm")) && !lower.contains("nav.")) {
                val out = ByteArrayOutputStream(); zis.copyTo(out)
                val clean = stripBasicXml(out.toString("UTF-8"))
                if (clean.length > 40) chapters.add(entry.name to clean)
            }
            entry = zis.nextEntry
        }
    }
    return chapters.sortedBy { it.first }.take(15).joinToString("\n\n---\n\n") { it.second }
        .ifBlank { "No readable XHTML chapter text found in this EPUB file." }
}

private data class AutoDocQuizItem(val prompt: String, val answer: String, val options: List<String>)

private fun generateOfflineDocQuiz(text: String, maxItems: Int = 8): List<AutoDocQuizItem> {
    val candidateWords = Regex("\\b[A-Za-z]{5,18}\\b")
        .findAll(text).map { it.value }.distinct()
        .filterNot { it.lowercase(Locale.US) in setOf("which", "about", "there", "their", "these", "those", "where", "would", "could", "should", "through", "between", "because", "under", "after", "before", "while", "using", "other") }
        .toList()
    if (candidateWords.size < 4) return emptyList()
    val lines = text.lines().map { it.trim() }.filter { it.length in 35..220 }
    val out = mutableListOf<AutoDocQuizItem>()
    for ((idx, line) in lines.withIndex()) {
        if (out.size >= maxItems) break
        val keyWord = candidateWords.firstOrNull { w -> line.contains(Regex("\\b${Regex.escape(w)}\\b")) } ?: continue
        val blanked = line.replaceFirst(Regex("\\b${Regex.escape(keyWord)}\\b"), "______")
        val distractors = candidateWords.filterNot { it.equals(keyWord, true) }
            .drop((idx * 3) % (candidateWords.size - 1).coerceAtLeast(1)).take(3)
        if (distractors.size == 3) {
            val opts = (distractors + keyWord).shuffled()
            out.add(AutoDocQuizItem(prompt = blanked, answer = keyWord, options = opts))
        }
    }
    return out
}

@Composable
fun DocumentReaderSection(
    audioPlayer: StudyAudioPlayer,
    onShowMessage: (String) -> Unit,
    hubStore: CetOfflineHubStore? = null,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val isSpeaking by audioPlayer.isSpeaking.collectAsStateWithLifecycle()
    val activeSpeechKey by audioPlayer.activeKey.collectAsStateWithLifecycle()

    var docKind by remember { mutableStateOf(DocKind.NONE) }
    var docName by remember { mutableStateOf("") }
    var loading by remember { mutableStateOf(false) }

    // PDF state
    var pdfFd by remember { mutableStateOf<ParcelFileDescriptor?>(null) }
    var pdfRenderer by remember { mutableStateOf<PdfRenderer?>(null) }
    var pdfPageCount by remember { mutableIntStateOf(0) }
    var pdfPageIndex by remember { mutableIntStateOf(0) }
    var pdfBitmap by remember { mutableStateOf<Bitmap?>(null) }
    var pdfZoom by remember { mutableFloatStateOf(1f) }

    // Text/DOCX/DOC/EPUB/PPTX/XLSX state
    var textContent by remember { mutableStateOf("") }
    var textSearch by remember { mutableStateOf("") }
    var fontSizeSp by remember { mutableFloatStateOf(15f) }
    var themeMode by remember { mutableStateOf("Sepia") } // Light, Sepia, Dark
    var showMarginNotes by remember { mutableStateOf(false) }
    var marginNoteInput by remember { mutableStateOf("") }
    var lookupTerm by remember { mutableStateOf("") }
    var showAutoQuiz by remember { mutableStateOf(false) }
    var autoQuizItems by remember { mutableStateOf<List<AutoDocQuizItem>>(emptyList()) }
    var autoQuizPicked by remember { mutableStateOf<Map<Int, String>>(emptyMap()) }

    fun closePdf() {
        runCatching { pdfRenderer?.close() }
        runCatching { pdfFd?.close() }
        pdfRenderer = null
        pdfFd = null
        pdfBitmap = null
        pdfPageCount = 0
        pdfPageIndex = 0
    }

    DisposableEffect(Unit) {
        onDispose { closePdf() }
    }

    fun renderPdfPage(index: Int) {
        val renderer = pdfRenderer ?: return
        val safeIdx = index.coerceIn(0, (renderer.pageCount - 1).coerceAtLeast(0))
        scope.launch {
            val bmp = withContext(Dispatchers.IO) {
                renderer.openPage(safeIdx).use { page ->
                    val scale = 2.0f * pdfZoom.coerceIn(0.8f, 2.2f)
                    val w = (page.width * scale).toInt().coerceIn(300, 2200)
                    val h = (page.height * scale).toInt().coerceIn(300, 3000)
                    Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888).also { b ->
                        b.eraseColor(android.graphics.Color.WHITE)
                        page.render(b, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                    }
                }
            }
            pdfPageIndex = safeIdx
            pdfBitmap = bmp
        }
    }

    fun openUri(uri: Uri) {
        loading = true
        closePdf()
        scope.launch {
            val name = queryDisplayName(context, uri)
            val mime = context.contentResolver.getType(uri).orEmpty()
            val lower = name.lowercase()
            val result = withContext(Dispatchers.IO) {
                runCatching {
                    when {
                        mime == "application/pdf" || lower.endsWith(".pdf") -> {
                            val fd = context.contentResolver.openFileDescriptor(uri, "r")
                                ?: error("Cannot open PDF descriptor")
                            val renderer = PdfRenderer(fd)
                            Triple(DocKind.PDF, name, Pair(fd to renderer, ""))
                        }
                        lower.endsWith(".docx") || mime.contains("wordprocessingml") -> {
                            val bytes = context.contentResolver.openInputStream(uri)?.use { it.readBytes() }
                                ?: error("Cannot read DOCX stream")
                            Triple(DocKind.TEXT, name, Pair(null, readDocxText(bytes)))
                        }
                        lower.endsWith(".doc") || mime == "application/msword" -> {
                            val bytes = context.contentResolver.openInputStream(uri)?.use { it.readBytes() }
                                ?: error("Cannot read DOC stream")
                            Triple(DocKind.TEXT, name, Pair(null, readLegacyDocBestEffort(bytes)))
                        }
                        lower.endsWith(".epub") || mime == "application/epub+zip" -> {
                            val bytes = context.contentResolver.openInputStream(uri)?.use { it.readBytes() }
                                ?: error("Cannot read EPUB stream")
                            Triple(DocKind.TEXT, name, Pair(null, readEpubText(bytes)))
                        }
                        lower.endsWith(".pptx") || mime.contains("presentationml") -> {
                            val bytes = context.contentResolver.openInputStream(uri)?.use { it.readBytes() }
                                ?: error("Cannot read PPTX stream")
                            Triple(DocKind.TEXT, name, Pair(null, readPptxText(bytes)))
                        }
                        lower.endsWith(".xlsx") || mime.contains("spreadsheetml") -> {
                            val bytes = context.contentResolver.openInputStream(uri)?.use { it.readBytes() }
                                ?: error("Cannot read XLSX stream")
                            Triple(DocKind.TEXT, name, Pair(null, readXlsxText(bytes)))
                        }
                        else -> {
                            val text = context.contentResolver.openInputStream(uri)?.use {
                                it.bufferedReader(Charsets.UTF_8).readText()
                            } ?: error("Cannot read text file")
                            Triple(DocKind.TEXT, name, Pair(null, text))
                        }
                    }
                }
            }
            loading = false
            result.onSuccess { (kind, displayName, payload) ->
                docName = displayName
                docKind = kind
                textSearch = ""
                if (kind == DocKind.PDF && payload.first != null) {
                    val (fd, renderer) = payload.first!!
                    pdfFd = fd
                    pdfRenderer = renderer
                    pdfPageCount = renderer.pageCount
                    pdfPageIndex = 0
                    renderPdfPage(0)
                    onShowMessage("Opened PDF: $displayName (${renderer.pageCount} pages)")
                } else {
                    textContent = payload.second
                    onShowMessage("Opened: $displayName")
                }
            }.onFailure {
                onShowMessage("Failed to open file: ${it.localizedMessage}")
            }
        }
    }

    val openDocLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) openUri(uri)
    }

    val bgColor = when (themeMode) {
        "Dark" -> Color(0xFF17191C)
        "Sepia" -> Color(0xFFF6EFE2)
        else -> Color.White
    }
    val fgColor = when (themeMode) {
        "Dark" -> Color(0xFFE6E4DF)
        "Sepia" -> Color(0xFF3A2E20)
        else -> Color(0xFF1C1B1F)
    }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier.fillMaxSize().widthIn(max = 780.dp),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("UNIVERSAL DOCUMENT READER", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        Text("Open PDF, DOCX, DOC, EPUB, PPTX, XLSX & TXT", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("Zero storage permissions — Android system picker. Includes PDF zoom, Split-View margin notes, offline bilingual term lookup & Auto-Quiz generator.", style = MaterialTheme.typography.bodySmall)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = {
                                    openDocLauncher.launch(
                                        arrayOf(
                                            "application/pdf",
                                            "application/vnd.openxmlformats-officedocument.wordprocessingml.document",
                                            "application/vnd.openxmlformats-officedocument.presentationml.presentation",
                                            "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                                            "application/epub+zip",
                                            "application/msword",
                                            "text/plain",
                                            "text/markdown",
                                            "text/csv",
                                            "application/json",
                                            "*/*"
                                        )
                                    )
                                },
                                modifier = Modifier.testTag("doc_reader_open_btn")
                            ) {
                                Icon(Icons.Rounded.FolderOpen, contentDescription = null)
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Open File")
                            }
                        }
                    }
                }
            }

            if (loading) {
                item {
                    Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }
            } else if (docKind == DocKind.PDF) {
                item {
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                Text(docName, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, maxLines = 1, modifier = Modifier.weight(1f))
                                Text("${pdfPageIndex + 1} / $pdfPageCount", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("Zoom ${String.format("%.1f", pdfZoom)}×", style = MaterialTheme.typography.labelSmall, modifier = Modifier.width(72.dp))
                                Slider(
                                    value = pdfZoom,
                                    onValueChange = { pdfZoom = it },
                                    onValueChangeFinished = { renderPdfPage(pdfPageIndex) },
                                    valueRange = 0.8f..2.0f,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                OutlinedButton(onClick = { renderPdfPage(pdfPageIndex - 1) }, enabled = pdfPageIndex > 0) {
                                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null)
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Prev Page")
                                }
                                Button(onClick = { renderPdfPage(pdfPageIndex + 1) }, enabled = pdfPageIndex + 1 < pdfPageCount) {
                                    Text("Next Page")
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null)
                                }
                            }
                        }
                    }
                }
                pdfBitmap?.let { bmp ->
                    item {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Image(
                                bitmap = bmp.asImageBitmap(),
                                contentDescription = "PDF page ${pdfPageIndex + 1}",
                                contentScale = ContentScale.FillWidth,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }
            } else if (docKind == DocKind.TEXT) {
                val isPlaying = isSpeaking && activeSpeechKey == "doc_reader_$docName"
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Rounded.Description, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text(docName, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, maxLines = 1, modifier = Modifier.weight(1f))
                            IconButton(onClick = { audioPlayer.toggle("doc_reader_$docName", textContent.take(3500)) }) {
                                Icon(if (isPlaying) Icons.Rounded.Stop else Icons.Rounded.VolumeUp, contentDescription = "Read aloud")
                            }
                        }
                        Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("Light", "Sepia", "Dark").forEach { m ->
                                FilterChip(selected = themeMode == m, onClick = { themeMode = m }, label = { Text(m) })
                            }
                            FilterChip(
                                selected = showMarginNotes,
                                onClick = { showMarginNotes = !showMarginNotes },
                                label = { Text("Split Notes") },
                                modifier = Modifier.testTag("doc_split_notes_chip")
                            )
                            OutlinedButton(
                                onClick = {
                                    autoQuizItems = generateOfflineDocQuiz(textContent)
                                    autoQuizPicked = emptyMap()
                                    if (autoQuizItems.isEmpty()) onShowMessage("Need more English prose lines to generate MCQs.")
                                    else showAutoQuiz = true
                                },
                                modifier = Modifier.testTag("doc_auto_quiz_btn")
                            ) { Text("Auto-Quiz") }
                        }
                        if (showMarginNotes) {
                            Surface(
                                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Text("SPLIT-VIEW MARGIN NOTE & BILINGUAL LOOKUP", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                                    OutlinedTextField(
                                        value = marginNoteInput,
                                        onValueChange = { marginNoteInput = it },
                                        placeholder = { Text("Jot a summary or tricky point from $docName…") },
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Button(
                                            onClick = {
                                                if (marginNoteInput.isNotBlank()) {
                                                    hubStore?.addTrickyNote("Doc: ${docName.take(18)}", marginNoteInput)
                                                    onShowMessage("Saved margin note to Tricky Notes!")
                                                    marginNoteInput = ""
                                                }
                                            },
                                            enabled = hubStore != null && marginNoteInput.isNotBlank()
                                        ) { Text("Save Note") }
                                        OutlinedTextField(
                                            value = lookupTerm,
                                            onValueChange = { lookupTerm = it },
                                            placeholder = { Text("EN→HI term") },
                                            singleLine = true,
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                    if (lookupTerm.isNotBlank()) {
                                        val translated = remember(lookupTerm) { CetQaBilingualHelper.toHindiText(lookupTerm) }
                                        Text("Lookup: $lookupTerm → $translated", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.primary)
                                    }
                                }
                            }
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("Font ${fontSizeSp.toInt()}sp", style = MaterialTheme.typography.labelSmall, modifier = Modifier.width(68.dp))
                            Slider(value = fontSizeSp, onValueChange = { fontSizeSp = it }, valueRange = 13f..24f, modifier = Modifier.weight(1f))
                        }
                        OutlinedTextField(
                            value = textSearch,
                            onValueChange = { textSearch = it },
                            placeholder = { Text("Filter paragraphs by keyword…") },
                            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
                item {
                    val displayed = remember(textContent, textSearch) {
                        val q = textSearch.trim()
                        if (q.isBlank()) textContent
                        else textContent.lines().filter { it.contains(q, true) }.joinToString("\n\n").ifBlank { "No matching lines for \"$q\"." }
                    }
                    Surface(
                        color = bgColor,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = displayed,
                            color = fgColor,
                            fontSize = fontSizeSp.sp,
                            lineHeight = (fontSizeSp * 1.48f).sp,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            } else {
                item {
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text("No document open yet", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text("• PDF: Native high-DPI page rendering + Zoom + Prev/Next\n• DOCX / DOC: Word text extraction (.doc is best-effort)\n• EPUB / PPTX / XLSX: eBooks, lecture slides & spreadsheets\n• TXT / MD / CSV / JSON: Split notes, lookup, Auto-Quiz & voice", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }

    if (showAutoQuiz) {
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { showAutoQuiz = false },
            title = { Text("Offline Auto-Quiz (${autoQuizItems.size} Qs)") },
            text = {
                Column(
                    modifier = Modifier.verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    val correctCount = autoQuizItems.indices.count { i -> autoQuizPicked[i] == autoQuizItems[i].answer }
                    Text("Score: $correctCount / ${autoQuizItems.size} • Generated offline from $docName", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                    autoQuizItems.forEachIndexed { idx, q ->
                        val picked = autoQuizPicked[idx]
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text("Q${idx + 1}. ${q.prompt}", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                                q.options.forEach { opt ->
                                    FilterChip(
                                        selected = picked == opt,
                                        onClick = { autoQuizPicked = autoQuizPicked + (idx to opt) },
                                        label = {
                                            Text(
                                                opt + if (picked != null && opt == q.answer) " ✓" else if (picked == opt && opt != q.answer) " ✕" else ""
                                            )
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = {
                androidx.compose.material3.TextButton(onClick = { showAutoQuiz = false }) { Text("Done") }
            }
        )
    }
}
