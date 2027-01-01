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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.PrintableSheetExporter
import com.example.core.ScholarFeatureStore
import com.example.core.StudyHighlight
import com.example.core.WrongAnswerRecord
import com.example.core.rememberStudyAudioPlayer
import com.example.data.RajasthanGkMasterCatalog

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RajasthanGkMasterScreen(
    featureStore: ScholarFeatureStore,
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val player = rememberStudyAudioPlayer()
    val completedUnits by featureStore.completedCetUnits.collectAsStateWithLifecycle()

    var activeTab by remember { mutableIntStateOf(0) } // 0 = 10 Units, 1 = 15-Q Quiz
    var search by remember { mutableStateOf("") }
    var expandedUnitId by remember { mutableStateOf<String?>(RajasthanGkMasterCatalog.units.first().id) }
    val pickedQuiz = remember { mutableStateMapOf<String, Int>() }
    var quizGraded by remember { mutableStateOf(false) }

    val filteredUnits = remember(search) {
        val q = search.trim().lowercase()
        if (q.isEmpty()) RajasthanGkMasterCatalog.units
        else RajasthanGkMasterCatalog.units.filter { u ->
            u.titleEn.lowercase().contains(q) ||
                u.titleHi.lowercase().contains(q) ||
                u.topics.any { t ->
                    t.titleEn.lowercase().contains(q) ||
                        t.titleHi.lowercase().contains(q) ||
                        t.pointsEn.any { it.lowercase().contains(q) } ||
                        t.pointsHi.any { it.lowercase().contains(q) }
                }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Rajasthan GK (Full)", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("10 Units • 15 MCQs • EN + हिंदी", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("raj_gk_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            val entries = RajasthanGkMasterCatalog.units.map { u ->
                                "Unit ${u.unitNo}: ${u.titleEn} / ${u.titleHi}" to buildString {
                                    u.topics.forEach { t ->
                                        appendLine("[${t.titleEn} | ${t.titleHi}]")
                                        t.pointsEn.forEach { appendLine("• $it") }
                                        t.pointsHi.forEach { appendLine("  $it") }
                                    }
                                    appendLine("Trap: ${u.quickTrap}")
                                }
                            }
                            PrintableSheetExporter.exportTwoColumnCheatSheet(
                                context,
                                "ScholarDesk_Rajasthan_GK_Master",
                                "Complete Bilingual Rajasthan GK (10 Units)",
                                entries
                            ).onFailure { onShowMessage("PDF export failed: ${it.localizedMessage}") }
                        },
                        modifier = Modifier.testTag("raj_gk_export_pdf")
                    ) {
                        Icon(Icons.Rounded.PictureAsPdf, contentDescription = "Export Rajasthan GK PDF")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            PrimaryTabRow(selectedTabIndex = activeTab) {
                Tab(selected = activeTab == 0, onClick = { activeTab = 0 }, text = { Text("Full Notes (10)") }, modifier = Modifier.testTag("raj_gk_tab_notes"))
                Tab(selected = activeTab == 1, onClick = { activeTab = 1 }, text = { Text("Quiz (15 MCQs)") }, modifier = Modifier.testTag("raj_gk_tab_quiz"))
            }

            if (activeTab == 0) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize().testTag("raj_gk_list"),
                    contentPadding = PaddingValues(14.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item(key = "raj_gk_search_box") {
                        OutlinedTextField(
                            value = search,
                            onValueChange = { search = it },
                            placeholder = { Text("Search मेवाड़, किले, नदियाँ, बणी-ठणी, जनगणना, खनिज...") },
                            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                            trailingIcon = {
                                if (search.isNotEmpty()) {
                                    IconButton(onClick = { search = "" }) { Icon(Icons.Rounded.Close, contentDescription = "Clear") }
                                }
                            },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth().testTag("raj_gk_search")
                        )
                    }

                    items(filteredUnits, key = { it.id }) { unit ->
                        val isExpanded = expandedUnitId == unit.id || search.isNotBlank()
                        val done = unit.id in completedUnits
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.dp, if (done) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)),
                            color = MaterialTheme.colorScheme.surfaceContainerLowest
                        ) {
                            Column {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(if (done) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f) else MaterialTheme.colorScheme.surfaceContainerLow)
                                        .clickable { expandedUnitId = if (expandedUnitId == unit.id) null else unit.id }
                                        .padding(horizontal = 10.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Checkbox(
                                        checked = done,
                                        onCheckedChange = { featureStore.toggleCetUnitCompleted(unit.id) }
                                    )
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text("UNIT ${unit.unitNo} • ${unit.badge}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                                        Text(unit.titleEn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                        Text(unit.titleHi, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                    IconButton(onClick = {
                                        val txt = "${unit.titleEn}. " + unit.topics.joinToString(" ") { it.titleEn + ". " + it.pointsEn.joinToString(" ") }
                                        player.toggle(unit.id, txt)
                                    }) {
                                        Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Listen unit")
                                    }
                                    Icon(if (isExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore, contentDescription = "Expand")
                                }

                                if (isExpanded) {
                                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                        unit.topics.forEach { t ->
                                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                                Column(modifier = Modifier.weight(1f)) {
                                                    Text(t.titleEn, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                                                    Text(t.titleHi, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                                }
                                                IconButton(onClick = {
                                                    val ok = featureStore.addHighlight(
                                                        StudyHighlight(
                                                            id = "hl_${t.id}",
                                                            sourceTag = "Rajasthan GK • U${unit.unitNo}",
                                                            titleEn = t.titleEn,
                                                            textEn = t.pointsEn.joinToString("\n• ", prefix = "• "),
                                                            textHi = t.pointsHi.joinToString("\n• ", prefix = "• ")
                                                        )
                                                    )
                                                    onShowMessage(if (ok) "Saved to My Highlights" else "Already highlighted")
                                                }) {
                                                    Icon(Icons.Rounded.BookmarkAdd, contentDescription = "Highlight topic")
                                                }
                                            }
                                            t.pointsEn.forEach { p -> Text("• $p", style = MaterialTheme.typography.bodySmall) }
                                            t.pointsHi.forEach { p -> Text("  $p", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant) }
                                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.35f))
                                        }
                                        Surface(color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f), shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
                                            Text("⚠ Exam Trap: ${unit.quickTrap}", style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(8.dp))
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize().testTag("raj_gk_quiz_list"),
                    contentPadding = PaddingValues(14.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(RajasthanGkMasterCatalog.practiceMcqs, key = { it.id }) { q ->
                        val sel = pickedQuiz[q.id]
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)),
                            color = MaterialTheme.colorScheme.surfaceContainerLowest
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(q.subject, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                                Text(q.questionEn, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                                Text(q.questionHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                q.options.forEachIndexed { idx, opt ->
                                    val bg = when {
                                        quizGraded && idx == q.correctIndex -> MaterialTheme.colorScheme.primaryContainer
                                        quizGraded && sel == idx && idx != q.correctIndex -> MaterialTheme.colorScheme.errorContainer
                                        sel == idx -> MaterialTheme.colorScheme.secondaryContainer
                                        else -> MaterialTheme.colorScheme.surfaceContainerLow
                                    }
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .defaultMinSize(minHeight = 48.dp)
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(bg)
                                            .clickable(enabled = !quizGraded) { pickedQuiz[q.id] = idx }
                                            .padding(horizontal = 10.dp, vertical = 8.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text("${listOf("A", "B", "C", "D")[idx]}. $opt", style = MaterialTheme.typography.bodySmall)
                                    }
                                }
                                if (quizGraded) {
                                    Text("✔ ${q.explanationEn}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                    Text("   ${q.explanationHi}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                    item(key = "rgk_quiz_submit") {
                        if (!quizGraded) {
                            Button(
                                onClick = {
                                    quizGraded = true
                                    RajasthanGkMasterCatalog.practiceMcqs.forEach { q ->
                                        val p = pickedQuiz[q.id]
                                        if (p != null && p != q.correctIndex) {
                                            featureStore.recordWrongAnswer(
                                                WrongAnswerRecord(
                                                    id = q.id,
                                                    source = "Rajasthan GK",
                                                    questionEn = q.questionEn,
                                                    questionHi = q.questionHi,
                                                    options = q.options,
                                                    correctIndex = q.correctIndex,
                                                    explanationEn = q.explanationEn,
                                                    explanationHi = q.explanationHi
                                                )
                                            )
                                        }
                                    }
                                    onShowMessage("Rajasthan GK quiz graded! Missed items saved to Re-Test.")
                                },
                                modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp).testTag("raj_gk_submit_btn")
                            ) { Text("Check Rajasthan GK Score") }
                        } else {
                            val score = RajasthanGkMasterCatalog.practiceMcqs.count { pickedQuiz[it.id] == it.correctIndex }
                            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Text("Score: $score / ${RajasthanGkMasterCatalog.practiceMcqs.size}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                    TextButton(onClick = { pickedQuiz.clear(); quizGraded = false }) { Text("Retake Quiz") }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
