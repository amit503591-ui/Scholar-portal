package com.example.ui.screens

import android.content.Context
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.DocumentExporter
import com.example.core.PrintableSheetExporter
import com.example.core.rememberStudyAudioPlayer
import com.example.data.GrammarLanguage
import com.example.data.GrammarMasterCatalog
import com.example.data.GrammarTopic

private const val GRAMMAR_PREFS = "scholar_grammar_master_prefs"
private const val KEY_DONE_TOPICS = "done_grammar_ids"

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GrammarMasterScreen(
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val player = rememberStudyAudioPlayer()
    val prefs = remember(context) {
        runCatching { context.getSharedPreferences(GRAMMAR_PREFS, Context.MODE_PRIVATE) }.getOrNull()
    }

    var selectedLang by remember { mutableStateOf(GrammarLanguage.ALL) }
    var search by remember { mutableStateOf("") }
    var expandedId by remember { mutableStateOf<String?>(GrammarMasterCatalog.topics.firstOrNull()?.id) }
    var selectedAnswers by remember { mutableStateOf<Map<String, Int>>(emptyMap()) }
    var doneIds by remember {
        mutableStateOf(prefs?.getStringSet(KEY_DONE_TOPICS, emptySet())?.toSet() ?: emptySet())
    }

    val filtered = remember(selectedLang, search) {
        val q = search.trim().lowercase()
        GrammarMasterCatalog.topics.filter { t ->
            val langMatch = selectedLang == GrammarLanguage.ALL || t.language == selectedLang
            val qMatch = q.isEmpty() ||
                t.titleEn.lowercase().contains(q) ||
                t.titleHi.lowercase().contains(q) ||
                t.subtopics.any { it.lowercase().contains(q) } ||
                t.examples.any { it.lowercase().contains(q) }
            langMatch && qMatch
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Hindi & English Grammar", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text(
                            "${doneIds.size}/${GrammarMasterCatalog.topics.size} topics mastered • EN + हिंदी Full Coverage",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("grammar_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            val entries = filtered.map { t ->
                                "${t.number}. ${t.titleEn} / ${t.titleHi}" to buildString {
                                    appendLine(t.ruleSummaryEn)
                                    appendLine(t.ruleSummaryHi)
                                    t.subtopics.forEach { appendLine("• $it") }
                                    appendLine("Examples:")
                                    t.examples.forEach { appendLine("  - $it") }
                                }
                            }
                            PrintableSheetExporter.exportTwoColumnCheatSheet(
                                context,
                                "ScholarDesk_Full_Grammar_EN_HI",
                                "Complete Hindi (14) & English (14) Grammar Booklet",
                                entries
                            ).onFailure { onShowMessage("Export failed: ${it.localizedMessage}") }
                        },
                        modifier = Modifier.testTag("grammar_export_booklet_btn")
                    ) {
                        Icon(Icons.Rounded.PictureAsPdf, contentDescription = "Export Grammar Booklet PDF")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            OutlinedTextField(
                value = search,
                onValueChange = { search = it },
                placeholder = { Text("Search Sandhi, Samas, Tenses, Voice, Articles...") },
                leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp)
                    .testTag("grammar_search")
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                GrammarLanguage.entries.forEach { lang ->
                    FilterChip(
                        selected = selectedLang == lang,
                        onClick = { selectedLang = lang },
                        label = { Text(lang.label) },
                        modifier = Modifier.testTag("grammar_filter_${lang.name.lowercase()}")
                    )
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize().testTag("grammar_list"),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(filtered, key = { it.id }) { topic ->
                    GrammarTopicCard(
                        topic = topic,
                        expanded = expandedId == topic.id,
                        done = topic.id in doneIds,
                        pickedOption = selectedAnswers[topic.id],
                        onToggleExpand = { expandedId = if (expandedId == topic.id) null else topic.id },
                        onToggleDone = {
                            val next = if (topic.id in doneIds) doneIds - topic.id else doneIds + topic.id
                            doneIds = next
                            prefs?.edit()?.putStringSet(KEY_DONE_TOPICS, next)?.apply()
                        },
                        onPickOption = { optIdx -> selectedAnswers = selectedAnswers + (topic.id to optIdx) },
                        onSpeak = {
                            val speech = "${topic.titleEn}. ${topic.titleHi}. ${topic.ruleSummaryEn}. ${topic.ruleSummaryHi}."
                            player.toggle(topic.id, speech)
                        },
                        onExportPdf = {
                            val body = buildString {
                                appendLine(topic.ruleSummaryEn)
                                appendLine(topic.ruleSummaryHi)
                                appendLine("\nRULES & SUBTOPICS:")
                                topic.subtopics.forEach { appendLine("• $it") }
                                appendLine("\nWORKED EXAMPLES:")
                                topic.examples.forEach { appendLine("▸ $it") }
                                appendLine("\nCOMMON EXAM TRAPS:")
                                topic.examTraps.forEach { appendLine("⚠ $it") }
                                appendLine("\nPRACTICE MCQ:")
                                appendLine("Q: ${topic.practiceQ}\n   ${topic.practiceQHi}")
                                topic.practiceOptions.forEachIndexed { i, o -> appendLine("  ${'A' + i}) $o") }
                                appendLine("Answer: ${'A' + topic.correctIndex}) ${topic.practiceOptions[topic.correctIndex]}")
                                appendLine("${topic.explanationEn} | ${topic.explanationHi}")
                            }
                            DocumentExporter.exportPdfAndShare(
                                context,
                                "${topic.language.name}_${topic.number}_${topic.titleEn.take(28)}",
                                "${topic.titleHi} • ScholarDesk Full Grammar",
                                body
                            ).onFailure { onShowMessage("Export failed: ${it.localizedMessage}") }
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun GrammarTopicCard(
    topic: GrammarTopic,
    expanded: Boolean,
    done: Boolean,
    pickedOption: Int?,
    onToggleExpand: () -> Unit,
    onToggleDone: () -> Unit,
    onPickOption: (Int) -> Unit,
    onSpeak: () -> Unit,
    onExportPdf: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(
            1.dp,
            if (done) MaterialTheme.colorScheme.tertiary.copy(alpha = 0.6f)
            else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
        ),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onToggleExpand() }
            .testTag("grammar_card_${topic.id}")
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AssistChip(
                    onClick = {},
                    label = {
                        Text(
                            if (topic.language == GrammarLanguage.HINDI) "हिंदी #${topic.number}" else "EN #${topic.number}",
                            style = MaterialTheme.typography.labelSmall
                        )
                    }
                )
                Spacer(Modifier.weight(1f))
                IconButton(onClick = onToggleDone) {
                    Icon(
                        if (done) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                        contentDescription = if (done) "Mastered" else "Mark mastered",
                        tint = if (done) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.outline
                    )
                }
            }
            Text(topic.titleEn, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text(topic.titleHi, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary)
            Text(topic.ruleSummaryEn, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(topic.ruleSummaryHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)

            AnimatedVisibility(visible = expanded) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.padding(top = 6.dp)) {
                    HorizontalDivider()
                    Text("Rules & Complete Topic Coverage / नियम एवं उपविषय", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                    topic.subtopics.forEach { st ->
                        Text("• $st", style = MaterialTheme.typography.bodySmall)
                    }

                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text("Examples / उदाहरण", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                            topic.examples.forEach { ex ->
                                Text("▸ $ex", style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }

                    Surface(
                        color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.45f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            Text("Exam Traps / परीक्षा में सावधानी", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.error)
                            topic.examTraps.forEach { tr ->
                                Text("⚠ $tr", style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }

                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text("Practice MCQ / अभ्यास प्रश्न", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                            Text(topic.practiceQ, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold)
                            Text(topic.practiceQHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                            topic.practiceOptions.forEachIndexed { oIdx, opt ->
                                val picked = pickedOption == oIdx
                                val isRight = pickedOption != null && oIdx == topic.correctIndex
                                val isWrong = picked && !isRight
                                OutlinedButton(
                                    onClick = { onPickOption(oIdx) },
                                    colors = ButtonDefaults.outlinedButtonColors(
                                        containerColor = when {
                                            isRight -> MaterialTheme.colorScheme.tertiaryContainer
                                            isWrong -> MaterialTheme.colorScheme.errorContainer
                                            else -> MaterialTheme.colorScheme.surface
                                        }
                                    ),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text("${'A' + oIdx}) $opt", modifier = Modifier.fillMaxWidth(), style = MaterialTheme.typography.bodySmall)
                                }
                            }
                            if (pickedOption != null) {
                                Text(
                                    "${topic.explanationEn} | ${topic.explanationHi}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.tertiary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        OutlinedButton(onClick = onSpeak, modifier = Modifier.weight(1f)) {
                            Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Listen")
                        }
                        Button(onClick = onExportPdf, modifier = Modifier.weight(1f)) {
                            Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("PDF Sheet")
                        }
                    }
                }
            }
        }
    }
}
