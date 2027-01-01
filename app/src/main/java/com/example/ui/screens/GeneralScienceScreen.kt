package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import com.example.core.PrintableSheetExporter
import com.example.core.ScholarFeatureStore
import com.example.core.StudyCardImageSharer
import com.example.core.StudyHighlight
import com.example.core.WrongAnswerRecord
import com.example.core.rememberStudyAudioPlayer
import com.example.data.GeneralScienceCatalog
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GeneralScienceScreen(
    featureStore: ScholarFeatureStore,
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val player = rememberStudyAudioPlayer()

    var activeTab by remember { mutableIntStateOf(0) } // 0 = 12 Units, 1 = 15-Q Quiz
    var selectedSubject by remember { mutableStateOf("All") }
    var search by remember { mutableStateOf("") }
    var expandedUnitId by remember { mutableStateOf<String?>(GeneralScienceCatalog.units.first().id) }
    val pickedQuiz = remember { mutableStateMapOf<String, Int>() }
    var graded by remember { mutableStateOf(false) }

    val filteredUnits = remember(search, selectedSubject) {
        val q = search.trim().lowercase(Locale.US)
        GeneralScienceCatalog.units.filter { u ->
            val subjectOk = selectedSubject == "All" || u.subject == selectedSubject
            val queryOk = q.isEmpty() ||
                u.titleEn.lowercase(Locale.US).contains(q) ||
                u.titleHi.lowercase(Locale.US).contains(q) ||
                u.subject.lowercase(Locale.US).contains(q) ||
                u.topics.any { t ->
                    t.titleEn.lowercase(Locale.US).contains(q) ||
                        t.titleHi.lowercase(Locale.US).contains(q) ||
                        t.pointsEn.any { it.lowercase(Locale.US).contains(q) } ||
                        t.pointsHi.any { it.lowercase(Locale.US).contains(q) }
                }
            subjectOk && queryOk
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("General Science", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("Physics, Chem, Bio & Tech • 12 Units • EN + हिंदी", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("gen_sci_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            val entries = GeneralScienceCatalog.units.map { u ->
                                "Unit ${u.unitNo} [${u.subject}]: ${u.titleEn} / ${u.titleHi}" to buildString {
                                    u.topics.forEach { t ->
                                        appendLine("[${t.titleEn} | ${t.titleHi}]")
                                        t.pointsEn.forEach { appendLine("• $it") }
                                        t.pointsHi.forEach { appendLine("  $it") }
                                    }
                                    appendLine("Tip: ${u.examTip}")
                                }
                            }
                            PrintableSheetExporter.exportTwoColumnCheatSheet(
                                context,
                                "ScholarDesk_General_Science",
                                "Complete Bilingual General Science (12 Units)",
                                entries
                            ).onFailure { onShowMessage("PDF export failed: ${it.localizedMessage}") }
                        },
                        modifier = Modifier.testTag("gen_sci_pdf")
                    ) {
                        Icon(Icons.Rounded.PictureAsPdf, contentDescription = "Export General Science PDF")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            PrimaryTabRow(selectedTabIndex = activeTab) {
                Tab(selected = activeTab == 0, onClick = { activeTab = 0 }, text = { Text("Science (12)") }, modifier = Modifier.testTag("gen_sci_tab_notes"))
                Tab(selected = activeTab == 1, onClick = { activeTab = 1 }, text = { Text("Quiz (15 MCQs)") }, modifier = Modifier.testTag("gen_sci_tab_quiz"))
            }

            if (activeTab == 0) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize().testTag("gen_sci_list"),
                    contentPadding = PaddingValues(14.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item(key = "gs_search") {
                        OutlinedTextField(
                            value = search,
                            onValueChange = { search = it },
                            placeholder = { Text("Search SI units, vitamins, acids, DNA, mirrors, ISRO...") },
                            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                            trailingIcon = {
                                if (search.isNotEmpty()) {
                                    IconButton(onClick = { search = "" }) { Icon(Icons.Rounded.Close, contentDescription = "Clear") }
                                }
                            },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth().testTag("gen_sci_search_box")
                        )
                    }

                    item(key = "gs_filters") {
                        Row(
                            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            GeneralScienceCatalog.subjects.forEach { subj ->
                                FilterChip(
                                    selected = selectedSubject == subj,
                                    onClick = { selectedSubject = subj },
                                    label = { Text(subj) },
                                    modifier = Modifier.testTag("gen_sci_filter_${subj.lowercase(Locale.US)}")
                                )
                            }
                        }
                    }

                    items(filteredUnits, key = { it.id }) { unit ->
                        val expanded = expandedUnitId == unit.id || search.isNotBlank()
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.72f)),
                            color = MaterialTheme.colorScheme.surfaceContainerLowest
                        ) {
                            Column {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(MaterialTheme.colorScheme.surfaceContainerLow)
                                        .clickable { expandedUnitId = if (expandedUnitId == unit.id) null else unit.id }
                                        .padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text("UNIT ${unit.unitNo} • ${unit.subject.uppercase(Locale.US)}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                                        Text(unit.titleEn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                        Text(unit.titleHi, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                    Icon(if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore, contentDescription = null)
                                }

                                if (expanded) {
                                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                        unit.topics.forEach { t ->
                                            Surface(
                                                shape = RoundedCornerShape(10.dp),
                                                color = MaterialTheme.colorScheme.surfaceContainerLowest,
                                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                                            ) {
                                                Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                                        Column(modifier = Modifier.weight(1f)) {
                                                            Text(t.titleEn, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                                                            Text(t.titleHi, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                                        }
                                                        Row {
                                                            IconButton(onClick = { player.toggle(t.id, "${t.titleEn}. ${t.pointsEn.joinToString(". ")}") }) {
                                                                Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Listen", modifier = Modifier.size(18.dp))
                                                            }
                                                            IconButton(onClick = {
                                                                val ok = featureStore.addHighlight(
                                                                    StudyHighlight("hl_${t.id}", "General Science", t.titleEn, t.pointsEn.joinToString(" | "), t.pointsHi.joinToString(" | "))
                                                                )
                                                                onShowMessage(if (ok) "Saved to Highlights" else "Already saved")
                                                            }) {
                                                                Icon(Icons.Rounded.BookmarkAdd, contentDescription = "Highlight", modifier = Modifier.size(18.dp))
                                                            }
                                                            IconButton(onClick = {
                                                                StudyCardImageSharer.shareStudyCard(
                                                                    context, "General Science • ${unit.subject}", t.titleEn, t.titleHi,
                                                                    t.pointsEn.joinToString("\n• ", "• "),
                                                                    t.pointsHi.take(2).joinToString("\n• ", "• "),
                                                                    unit.examTip
                                                                ).onFailure { onShowMessage("Card share failed") }
                                                            }) {
                                                                Icon(Icons.Rounded.Image, contentDescription = "Share Card", modifier = Modifier.size(18.dp))
                                                            }
                                                        }
                                                    }
                                                    t.pointsEn.forEach { pt -> Text("• $pt", style = MaterialTheme.typography.bodySmall) }
                                                    Spacer(Modifier.height(2.dp))
                                                    t.pointsHi.forEach { pt ->
                                                        Text("• $pt", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                                    }
                                                }
                                            }
                                        }
                                        Surface(color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f), shape = RoundedCornerShape(8.dp)) {
                                            Text("Exam Tip: ${unit.examTip}", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(8.dp))
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                val mcqs = GeneralScienceCatalog.practiceMcqs
                LazyColumn(
                    modifier = Modifier.fillMaxSize().testTag("gen_sci_quiz_list"),
                    contentPadding = PaddingValues(14.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(mcqs, key = { it.id }) { q ->
                        val picked = pickedQuiz[q.id]
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLowest,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(q.questionEn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text(q.questionHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                q.options.forEachIndexed { idx, opt ->
                                    val isSel = picked == idx
                                    val isRight = graded && idx == q.correctIndex
                                    val isWrong = graded && isSel && idx != q.correctIndex
                                    val bg = when {
                                        isRight -> MaterialTheme.colorScheme.primaryContainer
                                        isWrong -> MaterialTheme.colorScheme.errorContainer
                                        isSel -> MaterialTheme.colorScheme.secondaryContainer
                                        else -> MaterialTheme.colorScheme.surfaceContainerLow
                                    }
                                    Surface(
                                        color = bg,
                                        shape = RoundedCornerShape(10.dp),
                                        modifier = Modifier.fillMaxWidth().clickable(enabled = !graded) { pickedQuiz[q.id] = idx }
                                    ) {
                                        Text("${('A' + idx)}. $opt", modifier = Modifier.padding(12.dp), style = MaterialTheme.typography.bodySmall, fontWeight = if (isSel || isRight) FontWeight.Bold else FontWeight.Normal)
                                    }
                                }
                                if (graded) {
                                    Text("${q.explanationEn}\n${q.explanationHi}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                }
                            }
                        }
                    }
                    item {
                        Button(
                            onClick = {
                                if (!graded) {
                                    graded = true
                                    var score = 0
                                    mcqs.forEach { q ->
                                        if (pickedQuiz[q.id] == q.correctIndex) score++
                                        else featureStore.recordWrongAnswer(
                                            WrongAnswerRecord(q.id, "General Science", q.questionEn, q.questionHi, q.options, q.correctIndex, q.explanationEn, q.explanationHi)
                                        )
                                    }
                                    onShowMessage("Score: $score / ${mcqs.size} • Missed items saved to Re-Test")
                                } else {
                                    graded = false
                                    pickedQuiz.clear()
                                }
                            },
                            modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp).testTag("gen_sci_submit_quiz")
                        ) {
                            Text(if (!graded) "Submit Quiz" else "Retry Quiz")
                        }
                    }
                }
            }
        }
    }
}
