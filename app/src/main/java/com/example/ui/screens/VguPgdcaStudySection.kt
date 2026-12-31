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
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.CetOfflineHubStore
import com.example.core.DocumentExporter
import com.example.core.StudyAudioPlayer
import com.example.data.ContentLanguage
import com.example.data.PgdcaModule
import com.example.data.VguPgdcaCatalog

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun VguPgdcaStudySection(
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

    val allModules = remember { VguPgdcaCatalog.modules }
    var semFilter by remember { mutableIntStateOf(0) } // 0 = All, 1 = Sem 1, 2 = Sem 2
    var pgdcaViewMode by remember { mutableStateOf("Modules") } // Modules, Tracer, Viva, Synopsis
    var contentLang by remember { mutableStateOf(ContentLanguage.BOTH) }
    var searchQuery by remember { mutableStateOf("") }
    var expandedId by remember { mutableStateOf<String?>(allModules.firstOrNull()?.id) }
    val qaChoices = remember { mutableStateMapOf<String, Int>() }

    val filtered = remember(semFilter, searchQuery, allModules) {
        val q = searchQuery.trim()
        allModules.filter { m ->
            val semOk = semFilter == 0 || m.semester == semFilter
            val queryOk = q.isBlank() ||
                m.titleEn.contains(q, true) ||
                m.titleHi.contains(q, true) ||
                m.summaryEn.contains(q, true) ||
                m.notes.any { it.first.contains(q, true) || it.second.contains(q, true) } ||
                m.snippet.contains(q, true)
            semOk && queryOk
        }
    }

    fun exportModulePdf(m: PgdcaModule) {
        val body = buildString {
            appendLine(VguPgdcaCatalog.UNIVERSITY_TITLE)
            appendLine("PGDCA (${m.codeHint}) — ${m.titleEn}")
            appendLine("विषय: ${m.titleHi}")
            appendLine()
            m.notes.forEachIndexed { i, (en, hi) ->
                appendLine("${i + 1}. EN: $en")
                appendLine("   हिंदी: $hi")
                appendLine()
            }
            if (m.snippet.isNotBlank()) {
                appendLine("--- ${m.snippetTitle} ---")
                appendLine(m.snippet)
                appendLine()
            }
            if (m.qas.isNotEmpty()) {
                val letters = listOf("A", "B", "C", "D")
                appendLine("VIVA & EXAM Q&As:")
                m.qas.forEachIndexed { idx, qa ->
                    appendLine("Q${idx + 1}. ${qa.qEn} / ${qa.qHi}")
                    qa.options.forEachIndexed { oIdx, opt -> appendLine("   ${letters.getOrElse(oIdx) { "?" }}) $opt") }
                    appendLine("   Ans: (${letters.getOrElse(qa.correctIndex) { "?" }}) ${qa.ansEn}")
                    appendLine("   उत्तर: ${qa.ansHi}")
                    appendLine()
                }
            }
        }
        DocumentExporter.exportPdfAndShare(
            context = context,
            title = "VGU Online PGDCA — ${m.titleEn}",
            subtitle = "Semester ${m.semester} Bilingual Notes & Code",
            body = body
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
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f),
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                        Text(
                            VguPgdcaCatalog.UNIVERSITY_TITLE.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Text(
                            "PGDCA Diploma Complete Study Hub (10 Modules)",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(VguPgdcaCatalog.PROGRAM_NOTE, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }

            item {
                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("Modules" to "Modules (10)", "Tracer" to "Code Tracer", "Viva" to "Viva Cards", "Synopsis" to "Synopsis Builder").forEach { (key, lbl) ->
                        FilterChip(
                            selected = pgdcaViewMode == key,
                            onClick = { pgdcaViewMode = key },
                            label = { Text(lbl) },
                            modifier = Modifier.testTag("pgdca_mode_${key.lowercase()}")
                        )
                    }
                }
            }

            if (pgdcaViewMode == "Tracer") {
                item { PgdcaCodeTracerView() }
                item { Spacer(modifier = Modifier.height(24.dp)) }
                return@LazyColumn
            }
            if (pgdcaViewMode == "Viva") {
                item { PgdcaVivaFlashcardsView() }
                item { Spacer(modifier = Modifier.height(24.dp)) }
                return@LazyColumn
            }
            if (pgdcaViewMode == "Synopsis") {
                item { PgdcaSynopsisBuilderView(onShowMessage = onShowMessage) }
                item { Spacer(modifier = Modifier.height(24.dp)) }
                return@LazyColumn
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf(0 to "All (10)", 1 to "Semester 1 (5)", 2 to "Semester 2 (5)").forEach { (sem, lbl) ->
                            FilterChip(
                                selected = semFilter == sem,
                                onClick = { semFilter = sem },
                                label = { Text(lbl) },
                                modifier = Modifier.testTag("pgdca_sem_$sem")
                            )
                        }
                        ContentLanguage.entries.forEach { lang ->
                            FilterChip(selected = contentLang == lang, onClick = { contentLang = lang }, label = { Text(lang.label) })
                        }
                    }
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = { Text("Search C, SQL, Normalization, OOP, DSA, HTML, OSI, Project…") },
                        leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth().testTag("pgdca_search_input")
                    )
                }
            }

            items(filtered, key = { it.id }) { m ->
                val expanded = expandedId == m.id
                val saved = m.id in bookmarkedIds
                val isPlaying = isSpeaking && activeSpeechKey == m.id
                val letters = listOf("A", "B", "C", "D")

                Surface(
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(
                        if (expanded) 1.5.dp else 1.dp,
                        if (expanded) MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
                        else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).clickable { expandedId = if (expanded) null else m.id },
                            verticalAlignment = Alignment.Top
                        ) {
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Surface(color = MaterialTheme.colorScheme.primary.copy(alpha = 0.14f), shape = RoundedCornerShape(6.dp)) {
                                    Text(m.codeHint, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp))
                                }
                                if (contentLang != ContentLanguage.HINDI) Text(m.titleEn, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                if (contentLang != ContentLanguage.ENGLISH) Text(m.titleHi, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                                if (contentLang != ContentLanguage.HINDI) Text(m.summaryEn, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                if (contentLang != ContentLanguage.ENGLISH) Text(m.summaryHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            IconButton(onClick = { onToggleBookmark(m.id) }) {
                                Icon(
                                    if (saved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                    contentDescription = if (saved) "Remove bookmark" else "Bookmark module",
                                    tint = if (saved) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            OutlinedButton(onClick = { expandedId = if (expanded) null else m.id }) {
                                Icon(if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(if (expanded) "Hide" else "Study Notes")
                            }
                            OutlinedButton(onClick = {
                                val text = buildString {
                                    append("${m.titleEn}. ${m.summaryEn}. ")
                                    m.notes.forEach { (en, hi) ->
                                        if (contentLang != ContentLanguage.HINDI) append("$en. ")
                                        if (contentLang != ContentLanguage.ENGLISH) append("$hi. ")
                                    }
                                }
                                audioPlayer.toggle(m.id, text)
                            }) {
                                Icon(if (isPlaying) Icons.Rounded.Stop else Icons.Rounded.VolumeUp, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(if (isPlaying) "Stop" else "Voice")
                            }
                            OutlinedButton(onClick = { exportModulePdf(m) }) {
                                Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("PDF")
                            }
                        }

                        AnimatedVisibility(visible = expanded) {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                HorizontalDivider()
                                m.notes.forEachIndexed { idx, (en, hi) ->
                                    Surface(color = MaterialTheme.colorScheme.surface, shape = RoundedCornerShape(10.dp), modifier = Modifier.fillMaxWidth()) {
                                        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                            if (contentLang != ContentLanguage.HINDI) Text("${idx + 1}. $en", style = MaterialTheme.typography.bodyMedium)
                                            if (contentLang != ContentLanguage.ENGLISH) Text(hi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                                        }
                                    }
                                }

                                if (m.snippet.isNotBlank()) {
                                    Surface(
                                        color = MaterialTheme.colorScheme.surfaceContainerHighest,
                                        shape = RoundedCornerShape(12.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                                Icon(Icons.Rounded.Code, contentDescription = null, modifier = Modifier.size(18.dp))
                                                Text(m.snippetTitle, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                                            }
                                            Text(m.snippet, style = MaterialTheme.typography.bodySmall, fontFamily = FontFamily.Monospace)
                                        }
                                    }
                                }

                                if (m.qas.isNotEmpty()) {
                                    Text("EXAM & VIVA Q&As", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
                                    m.qas.forEachIndexed { qIdx, qa ->
                                        val qaKey = "${m.id}_q$qIdx"
                                        val choice = qaChoices[qaKey]
                                        Surface(
                                            color = MaterialTheme.colorScheme.surface,
                                            shape = RoundedCornerShape(12.dp),
                                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                                if (contentLang != ContentLanguage.HINDI) Text("Q${qIdx + 1}. ${qa.qEn}", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                                                if (contentLang != ContentLanguage.ENGLISH) Text(qa.qHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
                                                qa.options.forEachIndexed { oIdx, opt ->
                                                    val isCorrect = oIdx == qa.correctIndex
                                                    val isPicked = choice == oIdx
                                                    val bg = when {
                                                        choice != null && isCorrect -> MaterialTheme.colorScheme.primaryContainer
                                                        choice != null && isPicked && !isCorrect -> MaterialTheme.colorScheme.errorContainer
                                                        else -> MaterialTheme.colorScheme.surfaceContainerLowest
                                                    }
                                                    Surface(
                                                        color = bg,
                                                        shape = RoundedCornerShape(8.dp),
                                                        border = BorderStroke(1.dp, if (choice != null && isCorrect) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant),
                                                        modifier = Modifier
                                                            .fillMaxWidth()
                                                            .clip(RoundedCornerShape(8.dp))
                                                            .clickable(enabled = choice == null) {
                                                                qaChoices[qaKey] = oIdx
                                                                hubStore.recordQaSolved()
                                                                if (oIdx != qa.correctIndex) {
                                                                    hubStore.addOrBumpMistake(
                                                                        id = qaKey,
                                                                        titleEn = qa.qEn,
                                                                        titleHi = qa.qHi,
                                                                        answerEn = "${qa.options.getOrElse(qa.correctIndex) { "" }} — ${qa.ansEn}",
                                                                        answerHi = "${qa.options.getOrElse(qa.correctIndex) { "" }} — ${qa.ansHi}",
                                                                        sourceTag = "VGU PGDCA"
                                                                    )
                                                                    onShowMessage("Added to SM-2 Revision Queue")
                                                                }
                                                            }
                                                    ) {
                                                        Row(
                                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 9.dp),
                                                            verticalAlignment = Alignment.CenterVertically,
                                                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                                                        ) {
                                                            Text("${letters.getOrElse(oIdx) { "?" }})", fontWeight = FontWeight.Bold)
                                                            Text(opt, style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
                                                            if (choice != null && isCorrect) {
                                                                Icon(Icons.Rounded.CheckCircle, contentDescription = "Correct", tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(16.dp))
                                                            }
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
            }
            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
}
