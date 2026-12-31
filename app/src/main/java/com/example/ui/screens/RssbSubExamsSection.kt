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
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Lightbulb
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.CetOfflineHubStore
import com.example.core.DocumentExporter
import com.example.core.StudyAudioPlayer
import com.example.data.ContentLanguage
import com.example.data.RssbCetSubExamsCatalog
import com.example.data.RssbSubExamPack

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun RssbSubExamsSection(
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

    val allExams = remember { RssbCetSubExamsCatalog.exams }
    var levelFilter by remember { mutableStateOf("All") } // All, Graduation, 10+2
    var contentLang by remember { mutableStateOf(ContentLanguage.BOTH) }
    var searchQuery by remember { mutableStateOf("") }
    var expandedId by remember { mutableStateOf<String?>(allExams.firstOrNull()?.id) }
    val qaChoices = remember { mutableStateMapOf<String, Int>() }

    val filtered = remember(levelFilter, searchQuery, allExams) {
        val q = searchQuery.trim()
        allExams.filter { e ->
            val levelOk = levelFilter == "All" || e.cetLevel.equals(levelFilter, true)
            val queryOk = q.isBlank() ||
                e.nameEn.contains(q, true) ||
                e.nameHi.contains(q, true) ||
                e.keySubjectsEn.contains(q, true) ||
                e.keySubjectsHi.contains(q, true) ||
                e.trickEn.contains(q, true) ||
                e.notes.any { it.first.contains(q, true) || it.second.contains(q, true) }
            levelOk && queryOk
        }
    }

    fun exportExamPdf(exam: RssbSubExamPack) {
        val letters = listOf("A", "B", "C", "D")
        val body = buildString {
            appendLine("EXAM: ${exam.nameEn}  /  ${exam.nameHi}")
            appendLine("CET LEVEL: ${exam.cetLevel}  |  PATTERN: ${exam.patternHint}")
            appendLine("KEY SUBJECTS (EN): ${exam.keySubjectsEn}")
            appendLine("प्रमुख विषय (HI): ${exam.keySubjectsHi}")
            appendLine()
            appendLine("MASTER TRICK (EN): ${exam.trickEn}")
            appendLine("ट्रिक (HI): ${exam.trickHi}")
            appendLine()
            appendLine("HIGH-YIELD NOTES:")
            exam.notes.forEachIndexed { idx, (en, hi) ->
                appendLine("${idx + 1}. EN: $en")
                appendLine("   हिंदी: $hi")
                appendLine()
            }
            appendLine("PRACTICE Q&As (${exam.qas.size}):")
            exam.qas.forEachIndexed { idx, qa ->
                appendLine("Q${idx + 1}. ${qa.qEn}")
                appendLine("    ${qa.qHi}")
                qa.optionsEn.forEachIndexed { i, opt ->
                    appendLine("    ${letters.getOrElse(i) { "?" }}) $opt / ${qa.optionsHi.getOrElse(i) { opt }}")
                }
                appendLine("    Ans (EN): (${letters.getOrElse(qa.correctIndex) { "?" }}) ${qa.ansEn}")
                appendLine("    उत्तर (HI): ${qa.ansHi}")
                appendLine()
            }
        }
        DocumentExporter.exportPdfAndShare(
            context = context,
            title = "RSSB CET Exam — ${exam.nameEn}",
            subtitle = "${exam.cetLevel} Level Bilingual Study Pack",
            body = body
        ).onFailure { onShowMessage("PDF export failed: ${it.localizedMessage}") }
    }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 780.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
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
                        Text(
                            "ALL 13 RSSB EXAMS UNDER CET",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            "7 Graduation + 6 Senior Secondary (10+2) Exams",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            "Dedicated exam-specific notes, service rules, revenue/panchayati laws, typing norms, short tricks, and interactive bilingual Q&As for every post recruited via RSSB CET.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.88f)
                        )
                    }
                }
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf("All" to "All (13)", "Graduation" to "Graduation (7)", "10+2" to "10+2 (6)").forEach { (key, lbl) ->
                            FilterChip(
                                selected = levelFilter == key,
                                onClick = { levelFilter = key },
                                label = { Text(lbl) },
                                modifier = Modifier.testTag("rssb_sub_filter_${key.lowercase()}")
                            )
                        }
                    }
                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        ContentLanguage.entries.forEach { lang ->
                            FilterChip(
                                selected = contentLang == lang,
                                onClick = { contentLang = lang },
                                label = { Text(lang.label) }
                            )
                        }
                    }
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = { Text("Search Patwari, VDO, Accountant, Vanpal, LDC, Constable…") },
                        leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth().testTag("rssb_sub_search_input")
                    )
                }
            }

            items(filtered, key = { it.id }) { exam ->
                val expanded = expandedId == exam.id
                val bookmarked = exam.id in bookmarkedIds
                val isPlaying = isSpeaking && activeSpeechKey == exam.id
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
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(10.dp))
                                .clickable { expandedId = if (expanded) null else exam.id },
                            verticalAlignment = Alignment.Top
                        ) {
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Surface(
                                        color = if (exam.cetLevel == "Graduation") MaterialTheme.colorScheme.primary.copy(alpha = 0.14f)
                                        else MaterialTheme.colorScheme.secondaryContainer,
                                        shape = RoundedCornerShape(6.dp)
                                    ) {
                                        Text(
                                            "CET ${exam.cetLevel}",
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = if (exam.cetLevel == "Graduation") MaterialTheme.colorScheme.primary
                                            else MaterialTheme.colorScheme.onSecondaryContainer,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                        )
                                    }
                                    Surface(
                                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.75f),
                                        shape = RoundedCornerShape(6.dp)
                                    ) {
                                        Text(
                                            exam.patternHint,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onTertiaryContainer,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                        )
                                    }
                                }
                                if (contentLang != ContentLanguage.HINDI) {
                                    Text(exam.nameEn, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                }
                                if (contentLang != ContentLanguage.ENGLISH) {
                                    Text(
                                        exam.nameHi,
                                        style = if (contentLang == ContentLanguage.HINDI) MaterialTheme.typography.titleMedium else MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = if (contentLang == ContentLanguage.HINDI) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.primary
                                    )
                                }
                                if (contentLang != ContentLanguage.HINDI) {
                                    Text(exam.keySubjectsEn, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                if (contentLang != ContentLanguage.ENGLISH) {
                                    Text(exam.keySubjectsHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                            IconButton(onClick = { onToggleBookmark(exam.id) }) {
                                Icon(
                                    if (bookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                    contentDescription = if (bookmarked) "Remove bookmark" else "Bookmark exam",
                                    tint = if (bookmarked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        Surface(
                            color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.45f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(modifier = Modifier.padding(10.dp), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.Top) {
                                Icon(Icons.Rounded.Lightbulb, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary, modifier = Modifier.size(18.dp))
                                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                    if (contentLang != ContentLanguage.HINDI) Text(exam.trickEn, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                                    if (contentLang != ContentLanguage.ENGLISH) Text(exam.trickHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onTertiaryContainer)
                                }
                            }
                        }

                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            OutlinedButton(onClick = { expandedId = if (expanded) null else exam.id }) {
                                Icon(if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(if (expanded) "Hide" else "Notes & Q&A (${exam.qas.size})")
                            }
                            OutlinedButton(
                                onClick = {
                                    val spoken = buildString {
                                        if (contentLang != ContentLanguage.HINDI) append("${exam.nameEn}. ${exam.trickEn}. ")
                                        if (contentLang != ContentLanguage.ENGLISH) append("${exam.nameHi}. ${exam.trickHi}. ")
                                        exam.notes.forEach { (en, hi) ->
                                            if (contentLang != ContentLanguage.HINDI) append("$en. ")
                                            if (contentLang != ContentLanguage.ENGLISH) append("$hi. ")
                                        }
                                    }
                                    audioPlayer.toggle(exam.id, spoken)
                                }
                            ) {
                                Icon(if (isPlaying) Icons.Rounded.Stop else Icons.Rounded.VolumeUp, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(if (isPlaying) "Stop" else "Voice")
                            }
                            OutlinedButton(onClick = { exportExamPdf(exam) }) {
                                Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("PDF")
                            }
                        }

                        AnimatedVisibility(visible = expanded) {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                HorizontalDivider()
                                Text("SPECIAL SUBJECT NOTES", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                                exam.notes.forEachIndexed { idx, (en, hi) ->
                                    Surface(color = MaterialTheme.colorScheme.surface, shape = RoundedCornerShape(10.dp), modifier = Modifier.fillMaxWidth()) {
                                        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                            if (contentLang != ContentLanguage.HINDI) Text("${idx + 1}. $en", style = MaterialTheme.typography.bodyMedium)
                                            if (contentLang != ContentLanguage.ENGLISH) Text(hi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                                        }
                                    }
                                }
                                Text("PRACTICE Q&As", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
                                exam.qas.forEachIndexed { qIdx, qa ->
                                    val qaKey = "${exam.id}_q$qIdx"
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
                                            qa.optionsEn.forEachIndexed { oIdx, optEn ->
                                                val optHi = qa.optionsHi.getOrElse(oIdx) { optEn }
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
                                                                    answerEn = "${qa.optionsEn.getOrElse(qa.correctIndex) { "" }} — ${qa.ansEn}",
                                                                    answerHi = "${qa.optionsHi.getOrElse(qa.correctIndex) { "" }} — ${qa.ansHi}",
                                                                    sourceTag = exam.nameEn.substringBefore(" ")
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
                                                        Text(
                                                            when (contentLang) {
                                                                ContentLanguage.ENGLISH -> optEn
                                                                ContentLanguage.HINDI -> optHi
                                                                ContentLanguage.BOTH -> if (optHi != optEn) "$optEn / $optHi" else optEn
                                                            },
                                                            style = MaterialTheme.typography.bodySmall,
                                                            modifier = Modifier.weight(1f)
                                                        )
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

            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
}
