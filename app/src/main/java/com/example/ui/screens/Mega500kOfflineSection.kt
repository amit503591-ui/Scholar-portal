package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.DocumentExporter
import com.example.core.StudyAudioPlayer
import com.example.data.ContentLanguage
import com.example.data.Mega500kOfflineBankEngine
import com.example.data.MegaSubject

@Composable
fun Mega500kOfflineSection(
    audioPlayer: StudyAudioPlayer,
    bookmarkedIds: Set<String>,
    onToggleBookmark: (String) -> Unit,
    onShowMessage: (String) -> Unit,
    allowedSubjects: List<MegaSubject>? = null,
    initialSubject: MegaSubject? = null,
    sectionTitle: String? = null,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val isSpeaking by audioPlayer.isSpeaking.collectAsStateWithLifecycle()
    val activeKey by audioPlayer.activeKey.collectAsStateWithLifecycle()

    val subjectPool = remember(allowedSubjects) { allowedSubjects ?: MegaSubject.entries }
    var selectedSubject by remember(subjectPool, initialSubject) {
        mutableStateOf<MegaSubject?>(
            when {
                initialSubject != null && initialSubject in subjectPool -> initialSubject
                subjectPool.size == 1 -> subjectPool.first()
                else -> null
            }
        )
    }
    var pageIndex by remember { mutableIntStateOf(0) }
    var searchQuery by remember { mutableStateOf("") }
    val globalStudyLang = com.example.data.LocalStudyLanguage.current
    var contentLang by remember(globalStudyLang) { mutableStateOf(globalStudyLang) }
    var revealAll by remember { mutableStateOf(true) }
    var showJump by remember { mutableStateOf(false) }
    var jumpInput by remember { mutableStateOf("") }
    val revealedMap = remember { mutableStateMapOf<String, Boolean>() }

    val totalPoolCount = remember(subjectPool) { subjectPool.sumOf { it.count } }
    val effectiveSubject = selectedSubject ?: subjectPool.singleOrNull()
    val totalPages = remember(effectiveSubject, totalPoolCount) {
        if (effectiveSubject != null) Mega500kOfflineBankEngine.pageCountFor(effectiveSubject)
        else (totalPoolCount + Mega500kOfflineBankEngine.PAGE_SIZE - 1) / Mega500kOfflineBankEngine.PAGE_SIZE
    }
    val displayed = remember(effectiveSubject, pageIndex, searchQuery, subjectPool) {
        if (searchQuery.isNotBlank()) {
            Mega500kOfflineBankEngine.searchSample(effectiveSubject, searchQuery)
                .filter { it.subject in subjectPool }
        } else if (effectiveSubject != null) {
            Mega500kOfflineBankEngine.loadPage(effectiveSubject, pageIndex)
        } else {
            Mega500kOfflineBankEngine.loadPage(null, pageIndex)
                .filter { it.subject in subjectPool }
                .ifEmpty { Mega500kOfflineBankEngine.loadPage(subjectPool.first(), pageIndex) }
        }
    }

    fun exportPagePdf() {
        val body = displayed.joinToString("\n\n") { item ->
            "#${item.globalNum} [${item.subject.label} • ${item.tag}]\n" +
                "EN: ${item.promptEn}\nHI: ${item.promptHi}\n" +
                "Ans (EN): ${item.answerEn}\nउत्तर (HI): ${item.answerHi}\nTrick: ${item.trickEn}"
        }
        DocumentExporter.exportPdfAndShare(
            context,
            "ScholarDesk Offline Bank — ${effectiveSubject?.label ?: sectionTitle ?: "All"} (Page ${pageIndex + 1})",
            "Offline Hybrid Study Sheet (${displayed.size} of ${String.format(java.util.Locale.US, "%,d", if (effectiveSubject != null) Mega500kOfflineBankEngine.countFor(effectiveSubject) else totalPoolCount)} items)",
            body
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
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                        Text(sectionTitle ?: "MEGA OFFLINE STUDY BANK", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        Text("${String.format(java.util.Locale.US, "%,d", totalPoolCount)} Offline Items Across ${subjectPool.size} Subject${if (subjectPool.size == 1) "" else "s"}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("Zero-bloat hybrid offline engine combining ScholarDesk's curated syllabus facts with exact algorithmic bilingual drill generators.", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }

            if (subjectPool.size > 1) {
                item {
                    Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        val allLabel = if (totalPoolCount >= 1_000_000) {
                            "All (${String.format(java.util.Locale.US, "%.2fM", totalPoolCount / 1_000_000.0).trimEnd('0').trimEnd('.')}M)"
                        } else {
                            "All (${totalPoolCount / 1000}K)"
                        }
                        FilterChip(
                            selected = selectedSubject == null,
                            onClick = { selectedSubject = null; pageIndex = 0 },
                            label = { Text(allLabel) },
                            modifier = Modifier.testTag("mega_sub_all")
                        )
                        subjectPool.forEach { s ->
                            val shortCount = if (s.count >= 1_000_000) String.format(java.util.Locale.US, "%.2fM", s.count / 1_000_000.0).trimEnd('0').trimEnd('.') + "M"
                            else "${s.count / 1000}K"
                            FilterChip(
                                selected = selectedSubject == s,
                                onClick = { selectedSubject = s; pageIndex = 0 },
                                label = { Text("${s.label} ($shortCount)") }
                            )
                        }
                    }
                }
            }

            item {
                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    ContentLanguage.entries.forEach { l ->
                        FilterChip(selected = contentLang == l, onClick = { contentLang = l }, label = { Text(l.label) })
                    }
                    FilterChip(selected = revealAll, onClick = { revealAll = !revealAll }, label = { Text(if (revealAll) "Answers Shown" else "Tap to Reveal") })
                    OutlinedButton(onClick = { exportPagePdf() }) {
                        Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("PDF")
                    }
                }
            }

            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Search across subjects (Hectare, SI, Clock, Binary, संधि…)") },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth().testTag("mega_search_input")
                )
            }

            if (searchQuery.isBlank()) {
                item {
                    Surface(color = MaterialTheme.colorScheme.surfaceContainerHigh, shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
                        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 4.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                            IconButton(onClick = { if (pageIndex > 0) pageIndex-- }, enabled = pageIndex > 0) {
                                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Previous page")
                            }
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.clip(RoundedCornerShape(8.dp)).clickable { jumpInput = "${pageIndex + 1}"; showJump = true }.padding(horizontal = 12.dp, vertical = 4.dp)
                            ) {
                                Text("Page ${pageIndex + 1} / $totalPages", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text("Tap to jump • ${String.format("%,d", Mega500kOfflineBankEngine.countFor(selectedSubject))} items", style = MaterialTheme.typography.labelSmall)
                            }
                            IconButton(onClick = { if (pageIndex + 1 < totalPages) pageIndex++ }, enabled = pageIndex + 1 < totalPages) {
                                Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = "Next page")
                            }
                        }
                    }
                }
            }

            items(displayed, key = { it.id }) { item ->
                val shown = revealAll || (revealedMap[item.id] == true)
                val saved = item.id in bookmarkedIds
                val playing = isSpeaking && activeKey == item.id
                Surface(
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
                    modifier = Modifier.fillMaxWidth().clickable { if (!revealAll) revealedMap[item.id] = !(revealedMap[item.id] ?: false) }
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("#${String.format("%,d", item.globalNum)} • ${item.subject.label} • ${item.tag}", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, modifier = Modifier.weight(1f))
                            IconButton(onClick = { audioPlayer.toggle(item.id, "${item.promptEn}. ${item.answerEn}") }) {
                                Icon(if (playing) Icons.Rounded.Stop else Icons.Rounded.VolumeUp, contentDescription = "Read aloud", modifier = Modifier.size(18.dp))
                            }
                            IconButton(onClick = { onToggleBookmark(item.id) }) {
                                Icon(if (saved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder, contentDescription = "Bookmark", modifier = Modifier.size(18.dp))
                            }
                        }
                        if (contentLang != ContentLanguage.HINDI) Text(item.promptEn, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                        if (contentLang != ContentLanguage.ENGLISH) Text(item.promptHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                        AnimatedVisibility(visible = shown) {
                            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                if (contentLang != ContentLanguage.HINDI) Text("Ans: ${item.answerEn}", style = MaterialTheme.typography.bodyMedium)
                                if (contentLang != ContentLanguage.ENGLISH && item.answerHi != item.answerEn) Text("उत्तर: ${item.answerHi}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Icon(Icons.Rounded.Lightbulb, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary, modifier = Modifier.size(14.dp))
                                    Text(item.trickEn, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }

    if (showJump) {
        AlertDialog(
            onDismissRequest = { showJump = false },
            title = { Text("Jump to Page (1–$totalPages)") },
            text = {
                OutlinedTextField(
                    value = jumpInput,
                    onValueChange = { jumpInput = it.filter(Char::isDigit) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    val p = jumpInput.toIntOrNull()
                    if (p != null && p in 1..totalPages) pageIndex = p - 1
                    showJump = false
                }) { Text("Go") }
            },
            dismissButton = { TextButton(onClick = { showJump = false }) { Text("Cancel") } }
        )
    }
}
