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
import com.example.data.CetGrad2026Unit
import com.example.data.RssbCetGrad2026Catalog

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RssbCetGrad2026Screen(
    featureStore: ScholarFeatureStore,
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val player = rememberStudyAudioPlayer()
    val completedUnits by featureStore.completedCetUnits.collectAsStateWithLifecycle()

    var activeTab by remember { mutableIntStateOf(0) } // 0 = Full Syllabus (14 Units), 1 = 15-Q Quiz (Opt E)
    var search by remember { mutableStateOf("") }
    var expandedUnitId by remember { mutableStateOf<String?>(RssbCetGrad2026Catalog.units.first().id) }
    val selectedQuizAnswers = remember { mutableStateMapOf<String, Int>() } // 0..3 = A..D, 4 = Option E
    var quizSubmitted by remember { mutableStateOf(false) }

    val filteredUnits = remember(search) {
        val q = search.trim().lowercase()
        if (q.isEmpty()) RssbCetGrad2026Catalog.units
        else RssbCetGrad2026Catalog.units.filter { u ->
            u.titleEn.lowercase().contains(q) ||
                u.titleHi.lowercase().contains(q) ||
                u.topics.any {
                    it.topicEn.lowercase().contains(q) ||
                        it.topicHi.lowercase().contains(q) ||
                        it.notesEn.lowercase().contains(q) ||
                        it.notesHi.lowercase().contains(q)
                }
        }
    }

    val cetUnitIds = remember { RssbCetGrad2026Catalog.units.map { it.id }.toSet() }
    val completedCetCount = completedUnits.count { it in cetUnitIds }
    val masteryPct = (completedCetCount * 100) / RssbCetGrad2026Catalog.units.size

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("RSSB CET Graduation 2026", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text(
                            "14 Units • $masteryPct% Mastered • EN + हिंदी",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("cet_grad_2026_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            val entries = RssbCetGrad2026Catalog.units.map { u ->
                                "Unit ${u.unitNo}: ${u.titleEn} / ${u.titleHi}" to buildString {
                                    u.topics.forEach { t ->
                                        appendLine("• ${t.topicEn} (${t.topicHi})")
                                        appendLine("  ${t.notesEn}")
                                        appendLine("  ${t.notesHi}")
                                    }
                                    if (u.examTraps.isNotEmpty()) {
                                        appendLine("Exam Traps: ${u.examTraps.joinToString(" | ")}")
                                    }
                                }
                            }
                            PrintableSheetExporter.exportTwoColumnCheatSheet(
                                context,
                                "ScholarDesk_RSSB_CET_Grad_2026_Syllabus",
                                RssbCetGrad2026Catalog.EXAM_SCHEME_SUBTITLE,
                                entries
                            ).onFailure { onShowMessage("PDF export failed: ${it.localizedMessage}") }
                        },
                        modifier = Modifier.testTag("cet_grad_2026_export_pdf")
                    ) {
                        Icon(Icons.Rounded.PictureAsPdf, contentDescription = "Export CET 2026 PDF")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            PrimaryTabRow(selectedTabIndex = activeTab) {
                Tab(
                    selected = activeTab == 0,
                    onClick = { activeTab = 0 },
                    text = { Text("Syllabus Notes (14)") },
                    modifier = Modifier.testTag("cet26_tab_notes")
                )
                Tab(
                    selected = activeTab == 1,
                    onClick = { activeTab = 1 },
                    text = { Text("New Topics Quiz (Opt E)") },
                    modifier = Modifier.testTag("cet26_tab_quiz")
                )
            }

            if (activeTab == 0) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize().testTag("cet26_units_list"),
                    contentPadding = PaddingValues(14.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Official Exam Scheme Summary Card
                    item(key = "scheme_card") {
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f)),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f))
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(
                                    RssbCetGrad2026Catalog.EXAM_SCHEME_TITLE,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                                Text(
                                    RssbCetGrad2026Catalog.EXAM_SCHEME_SUBTITLE,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(RssbCetGrad2026Catalog.NEGATIVE_RULE_EN, style = MaterialTheme.typography.bodySmall)
                                Text(
                                    RssbCetGrad2026Catalog.NEGATIVE_RULE_HI,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                LinearProgressIndicator(
                                    progress = { masteryPct / 100f },
                                    modifier = Modifier.fillMaxWidth().padding(top = 4.dp)
                                )
                                Text(
                                    "Syllabus Progress: ${completedUnits.size} / ${RssbCetGrad2026Catalog.units.size} units completed ($masteryPct%)",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }

                    // Search
                    item(key = "search_bar") {
                        OutlinedTextField(
                            value = search,
                            onValueChange = { search = it },
                            placeholder = { Text("Search VB-G RAM G, CPR, Act 2022, AI, राजभाषा, पत्र...") },
                            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                            trailingIcon = {
                                if (search.isNotEmpty()) {
                                    IconButton(onClick = { search = "" }) {
                                        Icon(Icons.Rounded.Close, contentDescription = "Clear search")
                                    }
                                }
                            },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth().testTag("cet26_search_input")
                        )
                    }

                    // 14 Full Units
                    items(filteredUnits, key = { it.id }) { unit ->
                        CetGradUnitCard(
                            unit = unit,
                            isExpanded = expandedUnitId == unit.id || search.isNotBlank(),
                            isCompleted = unit.id in completedUnits,
                            onToggleExpand = {
                                expandedUnitId = if (expandedUnitId == unit.id) null else unit.id
                            },
                            onToggleComplete = { featureStore.toggleCetUnitCompleted(unit.id) },
                            onSpeak = {
                                val text = "${unit.titleEn}. " + unit.topics.joinToString(" ") { "${it.topicEn}: ${it.notesEn}" }
                                player.toggle(unit.id, text)
                            },
                            onHighlight = { topicTitle, notesEn, notesHi ->
                                val added = featureStore.addHighlight(
                                    StudyHighlight(
                                        id = "hl_${topicTitle.hashCode()}",
                                        sourceTag = "CET Grad 2026 • U${unit.unitNo}",
                                        titleEn = topicTitle,
                                        textEn = notesEn,
                                        textHi = notesHi
                                    )
                                )
                                onShowMessage(if (added) "Saved to My Highlights" else "Already highlighted")
                            }
                        )
                    }
                }
            } else {
                // 15-Q Quiz with Option E (Not Attempted)
                LazyColumn(
                    modifier = Modifier.fillMaxSize().testTag("cet26_quiz_list"),
                    contentPadding = PaddingValues(14.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item(key = "quiz_header") {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f))
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    "RSSB 2026 Marking Scheme: +2 Correct | −0.67 Wrong | E = Not Attempted",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    "Wrong answers automatically save to your Wrong-Answer Re-Test bank.",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                    }

                    items(RssbCetGrad2026Catalog.practiceMcqs, key = { it.id }) { q ->
                        val picked = selectedQuizAnswers[q.id]
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)),
                            color = MaterialTheme.colorScheme.surfaceContainerLowest,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(q.subject, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                                Text(q.questionEn, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                                Text(q.questionHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)

                                val allOpts = q.options + "E: Not Attempted / अनुत्तरित"
                                allOpts.forEachIndexed { idx, opt ->
                                    val isSel = picked == idx
                                    val isCorrectOpt = idx == q.correctIndex
                                    val bg = when {
                                        quizSubmitted && isCorrectOpt -> MaterialTheme.colorScheme.primaryContainer
                                        quizSubmitted && isSel && idx != 4 && !isCorrectOpt -> MaterialTheme.colorScheme.errorContainer
                                        isSel -> MaterialTheme.colorScheme.secondaryContainer
                                        else -> MaterialTheme.colorScheme.surfaceContainerLow
                                    }
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .defaultMinSize(minHeight = 48.dp)
                                            .clip(RoundedCornerShape(10.dp))
                                            .background(bg)
                                            .clickable(enabled = !quizSubmitted) { selectedQuizAnswers[q.id] = idx }
                                            .padding(horizontal = 12.dp, vertical = 10.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        val prefix = listOf("A", "B", "C", "D", "E")[idx]
                                        Text(
                                            if (idx == 4) opt else "$prefix. $opt",
                                            style = MaterialTheme.typography.bodySmall,
                                            fontWeight = if (isSel || (quizSubmitted && isCorrectOpt)) FontWeight.Bold else FontWeight.Normal
                                        )
                                    }
                                }
                                if (quizSubmitted) {
                                    Text("✔ ${q.explanationEn}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                    Text("   ${q.explanationHi}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }

                    item(key = "quiz_footer") {
                        if (!quizSubmitted) {
                            Button(
                                onClick = {
                                    quizSubmitted = true
                                    RssbCetGrad2026Catalog.practiceMcqs.forEach { q ->
                                        val p = selectedQuizAnswers[q.id]
                                        if (p != null && p != 4 && p != q.correctIndex) {
                                            featureStore.recordWrongAnswer(
                                                WrongAnswerRecord(
                                                    id = q.id,
                                                    source = "CET Grad 2026",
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
                                    onShowMessage("Quiz graded! Missed questions saved to Re-Test.")
                                },
                                modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp).testTag("cet26_submit_quiz_btn")
                            ) {
                                Text("Submit & Calculate Score (1/3 Neg)")
                            }
                        } else {
                            var correct = 0
                            var wrong = 0
                            var blank = 0
                            RssbCetGrad2026Catalog.practiceMcqs.forEach { q ->
                                when (val p = selectedQuizAnswers[q.id]) {
                                    q.correctIndex -> correct++
                                    null, 4 -> blank++
                                    else -> wrong++
                                }
                            }
                            val score = (correct * 2f) - (wrong * (2f / 3f))
                            Card(
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
                            ) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Text(
                                        "Score: ${"%.2f".format(score)} / ${RssbCetGrad2026Catalog.practiceMcqs.size * 2}",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text("Correct: $correct  •  Wrong: $wrong  •  Option E/Blank: $blank", style = MaterialTheme.typography.bodySmall)
                                    TextButton(onClick = {
                                        selectedQuizAnswers.clear()
                                        quizSubmitted = false
                                    }) {
                                        Text("Retake Quiz")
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

@Composable
private fun CetGradUnitCard(
    unit: CetGrad2026Unit,
    isExpanded: Boolean,
    isCompleted: Boolean,
    onToggleExpand: () -> Unit,
    onToggleComplete: () -> Unit,
    onSpeak: () -> Unit,
    onHighlight: (String, String, String) -> Unit
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(
            1.dp,
            if (isCompleted) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)
        ),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        modifier = Modifier.fillMaxWidth().testTag("cet26_unit_${unit.id}")
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(if (isCompleted) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f) else MaterialTheme.colorScheme.surfaceContainerLow)
                    .clickable(onClick = onToggleExpand)
                    .padding(horizontal = 10.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Checkbox(
                    checked = isCompleted,
                    onCheckedChange = { onToggleComplete() },
                    modifier = Modifier.testTag("cet26_check_${unit.id}")
                )
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            "UNIT ${unit.unitNo}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Surface(
                            color = MaterialTheme.colorScheme.tertiaryContainer,
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                unit.weightHint,
                                style = MaterialTheme.typography.labelSmall,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 1.dp)
                            )
                        }
                    }
                    Text(unit.titleEn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Text(unit.titleHi, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                IconButton(onClick = onSpeak) {
                    Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Listen unit")
                }
                Icon(
                    if (isExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = "Expand"
                )
            }

            if (isExpanded) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    unit.topics.forEach { t ->
                        Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text("• ${t.topicEn}", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                                    Text(t.topicHi, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                }
                                IconButton(
                                    onClick = { onHighlight(t.topicEn, t.notesEn, t.notesHi) },
                                    modifier = Modifier.testTag("cet26_hl_${t.id}")
                                ) {
                                    Icon(Icons.Rounded.BookmarkAdd, contentDescription = "Highlight note")
                                }
                            }
                            Text(t.notesEn, style = MaterialTheme.typography.bodySmall)
                            Text(t.notesHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.35f))
                    }
                    if (unit.examTraps.isNotEmpty()) {
                        Surface(
                            color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.4f),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                Text("Exam Traps / परीक्षा सावधानियाँ", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                                unit.examTraps.forEach { trap ->
                                    Text("⚠ $trap", style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
