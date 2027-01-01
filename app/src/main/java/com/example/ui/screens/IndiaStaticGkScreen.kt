package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import com.example.data.IndiaStaticGkCatalog
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IndiaStaticGkScreen(
    featureStore: ScholarFeatureStore,
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val player = rememberStudyAudioPlayer()

    var activeTab by remember { mutableIntStateOf(0) } // 0 = 10 Units, 1 = 15-Q Quiz
    var search by remember { mutableStateOf("") }
    var expandedUnitId by remember { mutableStateOf<String?>(IndiaStaticGkCatalog.units.first().id) }
    val pickedQuiz = remember { mutableStateMapOf<String, Int>() }
    var graded by remember { mutableStateOf(false) }

    val filteredUnits = remember(search) {
        val q = search.trim().lowercase(Locale.US)
        if (q.isEmpty()) IndiaStaticGkCatalog.units
        else IndiaStaticGkCatalog.units.filter { u ->
            u.titleEn.lowercase(Locale.US).contains(q) ||
                u.titleHi.lowercase(Locale.US).contains(q) ||
                u.topics.any { t ->
                    t.titleEn.lowercase(Locale.US).contains(q) ||
                        t.titleHi.lowercase(Locale.US).contains(q) ||
                        t.pointsEn.any { it.lowercase(Locale.US).contains(q) } ||
                        t.pointsHi.any { it.lowercase(Locale.US).contains(q) }
                }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("India Static GK", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("10 Complete Units • 15 MCQs • EN + हिंदी", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("india_gk_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            val entries = IndiaStaticGkCatalog.units.map { u ->
                                "Unit ${u.unitNo}: ${u.titleEn} / ${u.titleHi}" to buildString {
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
                                "ScholarDesk_India_Static_GK",
                                "Complete Bilingual India Static GK (10 Units)",
                                entries
                            ).onFailure { onShowMessage("PDF export failed: ${it.localizedMessage}") }
                        },
                        modifier = Modifier.testTag("india_gk_pdf")
                    ) {
                        Icon(Icons.Rounded.PictureAsPdf, contentDescription = "Export India Static GK PDF")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            PrimaryTabRow(selectedTabIndex = activeTab) {
                Tab(selected = activeTab == 0, onClick = { activeTab = 0 }, text = { Text("Static GK (10)") }, modifier = Modifier.testTag("india_gk_tab_notes"))
                Tab(selected = activeTab == 1, onClick = { activeTab = 1 }, text = { Text("Quiz (15 MCQs)") }, modifier = Modifier.testTag("india_gk_tab_quiz"))
            }

            if (activeTab == 0) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize().testTag("india_gk_list"),
                    contentPadding = PaddingValues(14.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item(key = "igk_search") {
                        OutlinedTextField(
                            value = search,
                            onValueChange = { search = it },
                            placeholder = { Text("Search rivers, articles, dances, ISRO, HQ, census...") },
                            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                            trailingIcon = {
                                if (search.isNotEmpty()) {
                                    IconButton(onClick = { search = "" }) { Icon(Icons.Rounded.Close, contentDescription = "Clear") }
                                }
                            },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth().testTag("india_gk_search_box")
                        )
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
                                        Text("UNIT ${unit.unitNo} • ${unit.badge}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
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
                                                                    StudyHighlight("hl_${t.id}", "India Static GK", t.titleEn, t.pointsEn.joinToString(" | "), t.pointsHi.joinToString(" | "))
                                                                )
                                                                onShowMessage(if (ok) "Saved to Highlights" else "Already saved")
                                                            }) {
                                                                Icon(Icons.Rounded.BookmarkAdd, contentDescription = "Highlight", modifier = Modifier.size(18.dp))
                                                            }
                                                            IconButton(onClick = {
                                                                StudyCardImageSharer.shareStudyCard(
                                                                    context, "India Static GK", t.titleEn, t.titleHi,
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
                val mcqs = IndiaStaticGkCatalog.practiceMcqs
                LazyColumn(
                    modifier = Modifier.fillMaxSize().testTag("india_gk_quiz_list"),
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
                                            WrongAnswerRecord(q.id, "India Static GK", q.questionEn, q.questionHi, q.options, q.correctIndex, q.explanationEn, q.explanationHi)
                                        )
                                    }
                                    onShowMessage("Score: $score / ${mcqs.size} • Missed items saved to Re-Test")
                                } else {
                                    graded = false
                                    pickedQuiz.clear()
                                }
                            },
                            modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp).testTag("india_gk_submit_quiz")
                        ) {
                            Text(if (!graded) "Submit Quiz" else "Retry Quiz")
                        }
                    }
                }
            }
        }
    }
}
