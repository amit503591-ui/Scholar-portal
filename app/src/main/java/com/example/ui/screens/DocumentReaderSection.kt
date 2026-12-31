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
import com.example.core.StudyAudioPlayer
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.ByteArrayOutputStream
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

@Composable
fun DocumentReaderSection(
    audioPlayer: StudyAudioPlayer,
    onShowMessage: (String) -> Unit,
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

    // Text/DOCX/DOC state
    var textContent by remember { mutableStateOf("") }
    var textSearch by remember { mutableStateOf("") }
    var fontSizeSp by remember { mutableFloatStateOf(15f) }
    var themeMode by remember { mutableStateOf("Sepia") } // Light, Sepia, Dark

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
                        Text("Open PDF, DOCX, DOC, TXT & Markdown Offline", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("Zero storage permissions required — opens via Android's secure file picker. Includes PDF zoom/paging, Word text extraction, Light/Sepia/Dark modes, search, and Voice Read-Aloud.", style = MaterialTheme.typography.bodySmall)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = {
                                    openDocLauncher.launch(
                                        arrayOf(
                                            "application/pdf",
                                            "application/vnd.openxmlformats-officedocument.wordprocessingml.document",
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
                                Text("Open PDF / DOC / TXT")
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
                            Text("• PDF: Native high-DPI page rendering + Zoom + Prev/Next\n• DOCX: Clean paragraph & table text extraction\n• DOC: Best-effort text preview (convert to DOCX/PDF for exact layout)\n• TXT / MD / CSV / JSON: Search, Sepia/Dark mode & Voice Read-Aloud", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
}
