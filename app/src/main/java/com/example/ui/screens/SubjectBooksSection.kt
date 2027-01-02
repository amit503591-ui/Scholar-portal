package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import android.content.Intent
import android.net.Uri
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.BookmarkAdd
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.OpenInNew
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.CetOfflineHubStore
import com.example.core.DocumentExporter
import com.example.core.StudyAudioPlayer
import com.example.data.CbseBooksCatalog
import com.example.data.ContentLanguage
import com.example.data.LocalStudyLanguage
import com.example.data.StudyBook
import com.example.data.SubjectBooksLibrary
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

private enum class ReaderTheme(val label: String, val bg: Color, val fg: Color) {
    LIGHT("Light", Color(0xFFFFFFFF), Color(0xFF1C1B1F)),
    SEPIA("Sepia", Color(0xFFF6EFE2), Color(0xFF3A2E20)),
    DARK("Dark", Color(0xFF17191C), Color(0xFFE6E4DF))
}

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
fun SubjectBooksSection(
    audioPlayer: StudyAudioPlayer,
    onShowMessage: (String) -> Unit,
    hubStore: CetOfflineHubStore? = null,
    onOpenCommuteAudio: (() -> Unit)? = null,
    allowedGroups: List<String>? = null,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val isSpeaking by audioPlayer.isSpeaking.collectAsStateWithLifecycle()
    val activeSpeechKey by audioPlayer.activeKey.collectAsStateWithLifecycle()
    val highlightsMap = hubStore?.bookHighlights?.collectAsStateWithLifecycle()?.value ?: emptyMap()

    val allBooks = remember(allowedGroups) {
        val raw = SubjectBooksLibrary.books
        if (allowedGroups == null) raw else raw.filter { it.group in allowedGroups }
    }
    var groupFilter by remember(allowedGroups) {
        mutableStateOf(allowedGroups?.singleOrNull() ?: "All")
    }
    val globalStudyLang = LocalStudyLanguage.current
    var contentLang by remember(globalStudyLang) { mutableStateOf(globalStudyLang) }
    var searchQuery by remember { mutableStateOf("") }
    var readingBook by remember { mutableStateOf<StudyBook?>(null) }
    var readingText by remember { mutableStateOf("") }
    var exportingBookId by remember { mutableStateOf<String?>(null) }
    var readerTheme by remember { mutableStateOf(ReaderTheme.SEPIA) }
    var readerFontSp by remember { mutableFloatStateOf(15f) }
    var customHighlightInput by remember { mutableStateOf("") }
    var showGlossaryDialog by remember { mutableStateOf(false) }
    var glossaryQuery by remember { mutableStateOf("") }

    val groups = remember(allowedGroups) {
        if (allowedGroups != null) {
            if (allowedGroups.size <= 1) allowedGroups else listOf("All") + allowedGroups
        } else {
            listOf("All", "CBSE 6–8", "CBSE 9–10", "CBSE 11–12", "CET Core", "RSSB Exams", "VGU PGDCA", "VMOU BLIS", "PDF Blueprints")
        }
    }

    val filtered = remember(groupFilter, searchQuery, allBooks) {
        val q = searchQuery.trim()
        allBooks.filter { b ->
            val gOk = groupFilter == "All" || b.group == groupFilter
            val qOk = q.isBlank() ||
                b.titleEn.contains(q, true) ||
                b.titleHi.contains(q, true) ||
                b.descriptionEn.contains(q, true) ||
                b.descriptionHi.contains(q, true)
            gOk && qOk
        }
    }

    fun downloadPdf(book: StudyBook) {
        if (exportingBookId != null) return
        exportingBookId = book.id
        scope.launch {
            val result = withContext(Dispatchers.IO) {
                val text = book.buildFullText(contentLang)
                DocumentExporter.exportPdfAndShare(
                    context = context,
                    title = book.titleEn,
                    subtitle = "${book.group} • ${contentLang.label} • ${book.chapterCount} Chapters • Original ScholarDesk Edition",
                    body = text
                )
            }
            exportingBookId = null
            result.onFailure { onShowMessage("PDF generation failed: ${it.localizedMessage}") }
        }
    }

    fun downloadTxt(book: StudyBook) {
        if (exportingBookId != null) return
        exportingBookId = book.id
        scope.launch {
            val result = withContext(Dispatchers.IO) {
                val text = book.buildFullText(contentLang)
                DocumentExporter.exportTextAndShare(
                    context = context,
                    title = book.titleEn,
                    subtitle = "${book.group} • ${contentLang.label} • ${book.chapterCount} Chapters • ScholarDesk Text Edition",
                    body = text
                )
            }
            exportingBookId = null
            result.onFailure { onShowMessage("TXT export failed: ${it.localizedMessage}") }
        }
    }

    fun exportHighlightsPdf(book: StudyBook, lines: List<String>) {
        if (lines.isEmpty()) return
        DocumentExporter.exportPdfAndShare(
            context = context,
            title = "Highlights — ${book.titleEn}",
            subtitle = "Personal Revision Sheet (${lines.size} saved lines)",
            body = lines.mapIndexed { i, s -> "${i + 1}. $s" }.joinToString("\n\n")
        ).onFailure { onShowMessage("PDF export failed: ${it.localizedMessage}") }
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
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("COMPLETE STUDY & CBSE BOOKS LIBRARY", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        Text("${allBooks.size} Full Subject & CBSE Books (PDF & Text)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("Includes Class 6–12 CBSE Books in Text & PDF format, Light/Sepia/Dark reader, saved reading position, highlights, Audio TTS & official NCERT PDF portals.", style = MaterialTheme.typography.bodySmall)
                        if (allowedGroups == null) {
                            Row(
                                modifier = Modifier.horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                CbseBooksCatalog.officialPortals.forEach { portal ->
                                    AssistChip(
                                        onClick = {
                                            runCatching {
                                                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(portal.url)))
                                            }.onFailure { onShowMessage("Unable to open ${portal.label}") }
                                        },
                                        label = { Text(portal.label, style = MaterialTheme.typography.labelSmall) },
                                        leadingIcon = { Icon(Icons.Rounded.OpenInNew, contentDescription = null, modifier = Modifier.size(16.dp)) },
                                        modifier = Modifier.testTag("cbse_portal_${portal.label.lowercase().replace(Regex("[^a-z0-9]+"), "_")}")
                                    )
                                }
                            }
                        }
                        if (onOpenCommuteAudio != null) {
                            OutlinedButton(onClick = onOpenCommuteAudio, modifier = Modifier.testTag("books_open_commute_audio")) {
                                Icon(Icons.Rounded.Headphones, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Open Commute Audio Playlist")
                            }
                        }
                    }
                }
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        groups.forEach { g ->
                            FilterChip(
                                selected = groupFilter == g,
                                onClick = { groupFilter = g },
                                label = { Text(if (g == "All") "All (${allBooks.size})" else g) },
                                modifier = Modifier.testTag("books_group_${g.lowercase().replace(" ", "_")}")
                            )
                        }
                    }
                    Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        ContentLanguage.entries.forEach { l ->
                            FilterChip(selected = contentLang == l, onClick = { contentLang = l }, label = { Text(l.label) })
                        }
                    }
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = { Text("Search books (Rajasthan, Polity, Science, Maths, Hindi, PGDCA…)") },
                        leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth().testTag("books_search_input")
                    )
                }
            }

            items(filtered, key = { it.id }) { book ->
                val isExporting = exportingBookId == book.id
                val hlCount = highlightsMap[book.id]?.size ?: 0
                Surface(
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(verticalAlignment = Alignment.Top, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Surface(
                                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.14f),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.size(48.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(Icons.Rounded.AutoStories, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                }
                            }
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Surface(color = MaterialTheme.colorScheme.secondaryContainer, shape = RoundedCornerShape(6.dp)) {
                                        Text(book.group, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp))
                                    }
                                    Text(
                                        "${book.chapterCount} Ch • ~${book.estimatedPages}p" + if (hlCount > 0) " • $hlCount highlights" else "",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                if (contentLang != ContentLanguage.HINDI) Text(book.titleEn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                if (contentLang != ContentLanguage.ENGLISH) Text(book.titleHi, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.primary)
                                if (contentLang != ContentLanguage.HINDI) Text(book.descriptionEn, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                if (contentLang != ContentLanguage.ENGLISH) Text(book.descriptionHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                            OutlinedButton(
                                onClick = {
                                    readingText = book.buildFullText(contentLang)
                                    readingBook = book
                                },
                                modifier = Modifier.weight(1.1f).testTag("read_book_${book.id}")
                            ) {
                                Icon(Icons.Rounded.AutoStories, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Read", maxLines = 1)
                            }
                            OutlinedButton(
                                onClick = { downloadTxt(book) },
                                enabled = exportingBookId == null,
                                modifier = Modifier.weight(0.95f).testTag("download_txt_${book.id}")
                            ) {
                                Icon(Icons.Rounded.Description, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("TXT", maxLines = 1)
                            }
                            Button(
                                onClick = { downloadPdf(book) },
                                enabled = exportingBookId == null,
                                modifier = Modifier.weight(0.95f).testTag("download_pdf_${book.id}")
                            ) {
                                if (isExporting) {
                                    CircularProgressIndicator(modifier = Modifier.size(15.dp), strokeWidth = 2.dp, color = MaterialTheme.colorScheme.onPrimary)
                                } else {
                                    Icon(Icons.Rounded.Download, contentDescription = null, modifier = Modifier.size(16.dp))
                                }
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(if (isExporting) "…" else "PDF", maxLines = 1)
                            }
                        }
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }

    readingBook?.let { book ->
        val isPlaying = isSpeaking && activeSpeechKey == book.id
        val scrollState = rememberScrollState()
        val lines = remember(readingText) { readingText.split("\n") }
        val tocEntries = remember(lines) {
            lines.mapIndexedNotNull { idx, line ->
                val t = line.trim()
                if (t.startsWith("CHAPTER ")) idx to t.take(32) else null
            }
        }
        val bookHighlights = highlightsMap[book.id] ?: emptyList()

        LaunchedEffect(book.id) {
            val savedY = hubStore?.getBookScrollPos(book.id) ?: 0
            if (savedY > 0) scrollState.scrollTo(savedY)
        }
        DisposableEffect(book.id) {
            onDispose { hubStore?.saveBookScrollPos(book.id, scrollState.value) }
        }

        Dialog(
            onDismissRequest = { readingBook = null },
            properties = DialogProperties(usePlatformDefaultWidth = false)
        ) {
            Scaffold(
                containerColor = readerTheme.bg,
                topBar = {
                    TopAppBar(
                        title = { Text(book.titleEn, maxLines = 1, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold) },
                        navigationIcon = {
                            IconButton(onClick = { readingBook = null }) {
                                Icon(Icons.Rounded.Close, contentDescription = "Close reader")
                            }
                        },
                        actions = {
                            IconButton(
                                onClick = { showGlossaryDialog = true },
                                modifier = Modifier.testTag("reader_glossary_btn")
                            ) {
                                Icon(Icons.Rounded.Translate, contentDescription = "Inline Glossary")
                            }
                            IconButton(onClick = { audioPlayer.toggle(book.id, readingText.take(3500)) }) {
                                Icon(if (isPlaying) Icons.Rounded.Stop else Icons.Rounded.VolumeUp, contentDescription = if (isPlaying) "Stop audio" else "Read aloud")
                            }
                            IconButton(onClick = { downloadTxt(book) }) {
                                Icon(Icons.Rounded.Description, contentDescription = "Download TXT")
                            }
                            IconButton(onClick = { downloadPdf(book) }) {
                                Icon(Icons.Rounded.PictureAsPdf, contentDescription = "Download PDF")
                            }
                        }
                    )
                }
            ) { pad ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(pad)
                        .padding(horizontal = 14.dp)
                ) {
                    // Eye-comfort themes + font slider + TOC
                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()).padding(top = 6.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        ReaderTheme.entries.forEach { t ->
                            FilterChip(selected = readerTheme == t, onClick = { readerTheme = t }, label = { Text(t.label) })
                        }
                        if (tocEntries.isNotEmpty()) {
                            tocEntries.forEach { (lineIdx, label) ->
                                FilterChip(
                                    selected = false,
                                    onClick = {
                                        val approxY = ((lineIdx.toFloat() / lines.size.coerceAtLeast(1)) * scrollState.maxValue).toInt()
                                        scope.launch { scrollState.animateScrollTo(approxY) }
                                    },
                                    label = { Text(label, maxLines = 1) }
                                )
                            }
                        }
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Font ${readerFontSp.toInt()}sp", color = readerTheme.fg, style = MaterialTheme.typography.labelSmall, modifier = Modifier.width(68.dp))
                        Slider(value = readerFontSp, onValueChange = { readerFontSp = it }, valueRange = 13f..24f, modifier = Modifier.weight(1f))
                    }

                    // Reader body
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .verticalScroll(scrollState)
                            .padding(vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        lines.forEach { line ->
                            if (line.isBlank()) {
                                Spacer(modifier = Modifier.height(4.dp))
                            } else {
                                val isChapter = line.startsWith("CHAPTER ") || line.startsWith("===")
                                Text(
                                    text = line,
                                    color = readerTheme.fg,
                                    fontSize = (if (isChapter) readerFontSp + 2f else readerFontSp).sp,
                                    fontWeight = if (isChapter) FontWeight.Bold else FontWeight.Normal,
                                    lineHeight = (readerFontSp * 1.45f).sp,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable(enabled = hubStore != null && line.length > 10 && !line.startsWith("---")) {
                                            hubStore?.addBookHighlight(book.id, line)
                                            onShowMessage("Highlighted! Saved to Revision PDF")
                                        }
                                )
                            }
                        }

                        if (hubStore != null) {
                            Spacer(modifier = Modifier.height(12.dp))
                            Surface(color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f), shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Text("Tap any line above to highlight (${bookHighlights.size} saved)", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        OutlinedTextField(
                                            value = customHighlightInput,
                                            onValueChange = { customHighlightInput = it },
                                            placeholder = { Text("Add quick note/highlight…") },
                                            singleLine = true,
                                            modifier = Modifier.weight(1f)
                                        )
                                        IconButton(onClick = {
                                            if (customHighlightInput.isNotBlank()) {
                                                hubStore.addBookHighlight(book.id, customHighlightInput)
                                                customHighlightInput = ""
                                            }
                                        }) { Icon(Icons.Rounded.BookmarkAdd, contentDescription = "Save highlight") }
                                    }
                                    bookHighlights.take(8).forEach { hl ->
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Text("• $hl", style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
                                            IconButton(onClick = { hubStore.removeBookHighlight(book.id, hl) }) {
                                                Icon(Icons.Rounded.Delete, contentDescription = "Remove highlight", modifier = Modifier.size(16.dp))
                                            }
                                        }
                                    }
                                    if (bookHighlights.isNotEmpty()) {
                                        Button(onClick = { exportHighlightsPdf(book, bookHighlights) }, modifier = Modifier.fillMaxWidth()) {
                                            Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(18.dp))
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text("Export Highlights as Revision PDF")
                                        }
                                    }
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(32.dp))
                    }
                }
            }
        }
    }

    if (showGlossaryDialog) {
        val lookup = remember(glossaryQuery) {
            if (glossaryQuery.trim().isBlank()) null
            else com.example.core.TranslatorEngine.translateOffline(glossaryQuery.trim())
        }
        AlertDialog(
            onDismissRequest = { showGlossaryDialog = false },
            title = { Text("Quick Glossary / शब्दार्थ") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = glossaryQuery,
                        onValueChange = { glossaryQuery = it },
                        placeholder = { Text("Type English or Hindi word (e.g. Benevolent, कमल)...") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("reader_glossary_input")
                    )
                    if (lookup != null) {
                        Text(lookup.translatedText, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        if (lookup.synonyms.isNotEmpty()) Text("Synonyms: ${lookup.synonyms.joinToString(", ")}", style = MaterialTheme.typography.bodySmall)
                        if (lookup.antonyms.isNotEmpty()) Text("Antonyms: ${lookup.antonyms.joinToString(", ")}", style = MaterialTheme.typography.bodySmall)
                        if (lookup.paryayvachi.isNotEmpty()) Text("पर्यायवाची: ${lookup.paryayvachi.joinToString(", ")}", style = MaterialTheme.typography.bodySmall)
                        if (lookup.vilom.isNotEmpty()) Text("विलोम: ${lookup.vilom.joinToString(", ")}", style = MaterialTheme.typography.bodySmall)
                    } else {
                        Text("Works 100% offline inside the reader for quick vocabulary, synonyms, antonyms, पर्यायवाची & विलोमशब्द.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            },
            confirmButton = {
                Button(onClick = { showGlossaryDialog = false }) { Text("Done") }
            }
        )
    }
}
