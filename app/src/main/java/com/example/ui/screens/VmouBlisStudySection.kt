package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.CetOfflineHubStore
import com.example.core.DocumentExporter
import com.example.core.StudyAudioPlayer
import com.example.data.BlisPaper
import com.example.data.ContentLanguage
import com.example.data.VmouBlisCatalog

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun VmouBlisStudySection(
    audioPlayer: StudyAudioPlayer,
    hubStore: CetOfflineHubStore,
    bookmarkedIds: Set<String>,
    onToggleBookmark: (String) -> Unit,
    onShowMessage: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val isSpeaking by audioPlayer.isSpeaking.collectAsStateWithLifecycle()
    val activeSpeechKey by audioPlayer.activeKey.collectAsStateWithLifecycle()

    val allPapers = remember { VmouBlisCatalog.papers }
    var typeFilter by remember { mutableStateOf("All") } // All, Theory, Practical
    var contentLang by remember { mutableStateOf(ContentLanguage.BOTH) }
    var searchQuery by remember { mutableStateOf("") }
    var expandedId by remember { mutableStateOf<String?>(allPapers.firstOrNull()?.id) }
    val qaChoices = remember { mutableStateMapOf<String, Int>() }

    val filtered = remember(typeFilter, searchQuery, allPapers) {
        val q = searchQuery.trim()
        allPapers.filter { p ->
            val tOk = typeFilter == "All" || p.type.equals(typeFilter, true)
            val qOk = q.isBlank() ||
                p.code.contains(q, true) ||
                p.titleEn.contains(q, true) ||
                p.titleHi.contains(q, true) ||
                p.notes.any { it.first.contains(q, true) || it.second.contains(q, true) }
            tOk && qOk
        }
    }

    fun exportPaperPdf(p: BlisPaper) {
        val body = buildString {
            appendLine(VmouBlisCatalog.UNIVERSITY_TITLE)
            appendLine("${p.code} (${p.type}) — ${p.titleEn}")
            appendLine("विषय: ${p.titleHi}")
            appendLine()
            p.notes.forEachIndexed { i, (en, hi) ->
                appendLine("${i + 1}. EN: $en")
                appendLine("   हिंदी: $hi")
                appendLine()
            }
            if (p.snippet.isNotBlank()) {
                appendLine("--- ${p.snippetTitle} ---")
                appendLine(p.snippet)
                appendLine()
            }
            if (p.qas.isNotEmpty()) {
                val letters = listOf("A", "B", "C", "D")
                appendLine("EXAM & VIVA Q&As:")
                p.qas.forEachIndexed { idx, qa ->
                    appendLine("Q${idx + 1}. ${qa.qEn} / ${qa.qHi}")
                    qa.options.forEachIndexed { oIdx, opt -> appendLine("   ${letters.getOrElse(oIdx) { "?" }}) $opt") }
                    appendLine("   Ans: (${letters.getOrElse(qa.correctIndex) { "?" }}) ${qa.ansEn}")
                    appendLine("   उत्तर: ${qa.ansHi}")
                    appendLine()
                }
            }
        }
        DocumentExporter.exportPdfAndShare(
            context, "VMOU Kota ${p.code} — ${p.titleEn}", "${p.type} Bilingual Revision Notes", body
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
                    color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f),
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.35f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                        Text(VmouBlisCatalog.UNIVERSITY_TITLE.uppercase(), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.tertiary)
                        Text("VMOU Kota BLIS Complete Study Hub (BLIS-01 to 08)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text(VmouBlisCatalog.PROGRAM_NOTE, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("All" to "All (8)", "Theory" to "Theory (6)", "Practical" to "Practical (2)").forEach { (k, l) ->
                            FilterChip(selected = typeFilter == k, onClick = { typeFilter = k }, label = { Text(l) }, modifier = Modifier.testTag("blis_filter_${k.lowercase()}"))
                        }
                        ContentLanguage.entries.forEach { l ->
                            FilterChip(selected = contentLang == l, onClick = { contentLang = l }, label = { Text(l.label) })
                        }
                    }
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = { Text("Search PMEST, DDC, CC, AACR-2R, POSDCORB, SOUL, KOHA…") },
                        leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            items(filtered, key = { it.id }) { p ->
                val expanded = expandedId == p.id
                val saved = p.id in bookmarkedIds
                val playing = isSpeaking && activeSpeechKey == p.id
                val letters = listOf("A", "B", "C", "D")

                Surface(
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(if (expanded) 1.5.dp else 1.dp, if (expanded) MaterialTheme.colorScheme.primary.copy(alpha = 0.5f) else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).clickable { expandedId = if (expanded) null else p.id }, verticalAlignment = Alignment.Top) {
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Surface(color = MaterialTheme.colorScheme.primary.copy(alpha = 0.14f), shape = RoundedCornerShape(6.dp)) {
                                    Text("${p.code} • ${p.type}", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp))
                                }
                                if (contentLang != ContentLanguage.HINDI) Text(p.titleEn, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                if (contentLang != ContentLanguage.ENGLISH) Text(p.titleHi, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                                if (contentLang != ContentLanguage.HINDI) Text(p.summaryEn, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                if (contentLang != ContentLanguage.ENGLISH) Text(p.summaryHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            IconButton(onClick = { onToggleBookmark(p.id) }) {
                                Icon(if (saved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder, contentDescription = "Bookmark", tint = if (saved) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }

                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            OutlinedButton(onClick = { expandedId = if (expanded) null else p.id }) {
                                Icon(if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(if (expanded) "Hide" else "Study Notes")
                            }
                            OutlinedButton(onClick = {
                                val text = "${p.titleEn}. ${p.summaryEn}. " + p.notes.joinToString(". ") { "${it.first}. ${it.second}" }
                                audioPlayer.toggle(p.id, text)
                            }) {
                                Icon(if (playing) Icons.Rounded.Stop else Icons.Rounded.VolumeUp, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(if (playing) "Stop" else "Voice")
                            }
                            OutlinedButton(onClick = { exportPaperPdf(p) }) {
                                Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("PDF")
                            }
                        }

                        AnimatedVisibility(visible = expanded) {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                HorizontalDivider()
                                p.notes.forEachIndexed { i, (en, hi) ->
                                    Surface(color = MaterialTheme.colorScheme.surface, shape = RoundedCornerShape(10.dp), modifier = Modifier.fillMaxWidth()) {
                                        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                            if (contentLang != ContentLanguage.HINDI) Text("${i + 1}. $en", style = MaterialTheme.typography.bodyMedium)
                                            if (contentLang != ContentLanguage.ENGLISH) Text(hi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                                        }
                                    }
                                }
                                if (p.snippet.isNotBlank()) {
                                    Surface(color = MaterialTheme.colorScheme.surfaceContainerHighest, shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
                                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                                Icon(Icons.Rounded.Code, contentDescription = null, modifier = Modifier.size(16.dp))
                                                Text(p.snippetTitle, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                                            }
                                            Text(p.snippet, style = MaterialTheme.typography.bodySmall, fontFamily = FontFamily.Monospace)
                                        }
                                    }
                                }
                                p.qas.forEachIndexed { qIdx, qa ->
                                    val qaKey = "${p.id}_q$qIdx"
                                    val choice = qaChoices[qaKey]
                                    Surface(color = MaterialTheme.colorScheme.surface, shape = RoundedCornerShape(12.dp), border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)), modifier = Modifier.fillMaxWidth()) {
                                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                            if (contentLang != ContentLanguage.HINDI) Text("Q${qIdx + 1}. ${qa.qEn}", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                                            if (contentLang != ContentLanguage.ENGLISH) Text(qa.qHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
                                            qa.options.forEachIndexed { oIdx, opt ->
                                                val isOk = oIdx == qa.correctIndex
                                                val bg = when {
                                                    choice != null && isOk -> MaterialTheme.colorScheme.primaryContainer
                                                    choice != null && choice == oIdx -> MaterialTheme.colorScheme.errorContainer
                                                    else -> MaterialTheme.colorScheme.surfaceContainerLowest
                                                }
                                                Surface(
                                                    color = bg, shape = RoundedCornerShape(8.dp),
                                                    border = BorderStroke(1.dp, if (choice != null && isOk) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant),
                                                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).clickable(enabled = choice == null) {
                                                        qaChoices[qaKey] = oIdx
                                                        hubStore.recordQaSolved()
                                                        if (!isOk) {
                                                            hubStore.addOrBumpMistake(qaKey, qa.qEn, qa.qHi, "${qa.options[qa.correctIndex]} — ${qa.ansEn}", qa.ansHi, "VMOU ${p.code}")
                                                            onShowMessage("Added to SM-2 Revision Queue")
                                                        }
                                                    }
                                                ) {
                                                    Row(modifier = Modifier.padding(horizontal = 10.dp, vertical = 9.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                                        Text("${letters.getOrElse(oIdx) { "?" }})", fontWeight = FontWeight.Bold)
                                                        Text(opt, style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
                                                        if (choice != null && isOk) Icon(Icons.Rounded.CheckCircle, contentDescription = "Correct", tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(16.dp))
                                                    }
                                                }
                                            }
                                            if (choice != null) {
                                                if (contentLang != ContentLanguage.HINDI) Text("Ans: ${qa.ansEn}", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium)
                                                if (contentLang != ContentLanguage.ENGLISH) Text("उत्तर: ${qa.ansHi}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
}
