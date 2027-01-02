package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.ScholarFeatureStore
import com.example.core.WrongAnswerRecord
import com.example.data.BilingualMcq
import com.example.data.RssbCetGrad2026Catalog
import com.example.data.SmartRevisionCatalogs
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PracticeArcadeScreen(
    featureStore: ScholarFeatureStore,
    initialTab: Int = 0,
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler { onBack() }
    var activeTab by remember { mutableIntStateOf(initialTab.coerceIn(0, 2)) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Exam Practice Arcade", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("OMR (Opt E) • Re-Test • Lightning Drills", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("practice_arcade_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            PrimaryTabRow(selectedTabIndex = activeTab) {
                Tab(selected = activeTab == 0, onClick = { activeTab = 0 }, text = { Text("OMR (Opt E)") }, modifier = Modifier.testTag("arcade_tab_omr"))
                Tab(selected = activeTab == 1, onClick = { activeTab = 1 }, text = { Text("Re-Test") }, modifier = Modifier.testTag("arcade_tab_retest"))
                Tab(selected = activeTab == 2, onClick = { activeTab = 2 }, text = { Text("Speed Drill") }, modifier = Modifier.testTag("arcade_tab_speed"))
            }

            when (activeTab) {
                0 -> OmrOptionESheetTab(featureStore, onShowMessage)
                1 -> WrongAnswerRetestTab(featureStore, onJumpToOmr = { activeTab = 0 }, onShowMessage = onShowMessage)
                2 -> LightningSpeedDrillTab(featureStore, onShowMessage)
            }
        }
    }
}

@Composable
private fun OmrOptionESheetTab(
    featureStore: ScholarFeatureStore,
    onShowMessage: (String) -> Unit
) {
    val sets = remember {
        listOf(
            "CET Grad 2026" to RssbCetGrad2026Catalog.practiceMcqs,
            "Advance Vault (110 MCQs)" to com.example.data.AdvanceContentHub.gradedExamMcqs.map { it.mcq },
            "Aug 2026 Capsule" to SmartRevisionCatalogs.aug2026Quiz,
            "Nov 2026 Capsule" to SmartRevisionCatalogs.nov2026Quiz
        )
    }
    var setIdx by remember { mutableIntStateOf(0) }
    val questions = sets[setIdx].second
    val answers = remember(setIdx) { mutableStateMapOf<Int, Int>() } // 0..3 = A..D, 4 = E (Not Attempted)
    var graded by remember(setIdx) { mutableStateOf(false) }

    val unbubbledCount = questions.indices.count { !answers.containsKey(it) }
    val pctUnbubbled = if (questions.isEmpty()) 0 else (unbubbledCount * 100) / questions.size

    LazyColumn(
        modifier = Modifier.fillMaxSize().testTag("omr_opt_e_list"),
        contentPadding = PaddingValues(14.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item(key = "omr_set_picker") {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    sets.forEachIndexed { idx, (label, _) ->
                        FilterChip(
                            selected = setIdx == idx,
                            onClick = { setIdx = idx },
                            label = { Text(label) },
                            modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                        )
                    }
                }
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            "RSSB / RPSC 5-Bubble OMR Rule (विकल्प E नियम)",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "Fill A–D to answer (+2 / −0.67). Fill E if skipping. Leaving >10% bubbles blank triggers disqualification warning!",
                            style = MaterialTheme.typography.bodySmall
                        )
                        if (unbubbledCount > 0 && !graded) {
                            Text(
                                "⚠ Unbubbled: $unbubbledCount / ${questions.size} ($pctUnbubbled%)" +
                                    if (pctUnbubbled > 10) " — Fill E before submitting!" else "",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (pctUnbubbled > 10) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }

        itemsIndexed(questions, key = { i, q -> "${setIdx}_${q.id}_$i" }) { idx, q ->
            val picked = answers[idx]
            Surface(
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)),
                color = MaterialTheme.colorScheme.surfaceContainerLowest
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Q${idx + 1}. ${q.questionEn}", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold)
                    Text(q.questionHi, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    q.options.forEachIndexed { oIdx, opt ->
                        Text("${listOf("A", "B", "C", "D")[oIdx]}. $opt", style = MaterialTheme.typography.labelSmall)
                    }
                    // Authentic 5-Bubble OMR Row (A B C D E)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        listOf("A", "B", "C", "D", "E").forEachIndexed { bIdx, letter ->
                            val isSelected = picked == bIdx
                            val isCorrect = graded && bIdx == q.correctIndex
                            val isWrongPicked = graded && isSelected && bIdx != 4 && bIdx != q.correctIndex
                            val bubbleBg = when {
                                isCorrect -> MaterialTheme.colorScheme.primary
                                isWrongPicked -> MaterialTheme.colorScheme.error
                                isSelected && bIdx == 4 -> MaterialTheme.colorScheme.tertiary
                                isSelected -> MaterialTheme.colorScheme.onSurface
                                else -> MaterialTheme.colorScheme.surface
                            }
                            val bubbleFg = when {
                                isCorrect -> MaterialTheme.colorScheme.onPrimary
                                isWrongPicked -> MaterialTheme.colorScheme.onError
                                isSelected && bIdx == 4 -> MaterialTheme.colorScheme.onTertiary
                                isSelected -> MaterialTheme.colorScheme.surface
                                else -> MaterialTheme.colorScheme.onSurface
                            }
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .size(38.dp)
                                    .clip(CircleShape)
                                    .background(bubbleBg)
                                    .border(1.5.dp, MaterialTheme.colorScheme.outline, CircleShape)
                                    .clickable(enabled = !graded) { answers[idx] = bIdx }
                                    .testTag("omr_bubble_${idx}_$letter")
                            ) {
                                Text(letter, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = bubbleFg)
                            }
                        }
                    }
                    if (graded) {
                        Text("✔ Ans: ${listOf("A", "B", "C", "D")[q.correctIndex]} — ${q.explanationEn}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                        Text("   ${q.explanationHi}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }

        item(key = "omr_actions") {
            if (!graded) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(
                        onClick = {
                            questions.indices.forEach { if (!answers.containsKey(it)) answers[it] = 4 }
                        },
                        modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp)
                    ) {
                        Text("Mark Empty as E")
                    }
                    Button(
                        onClick = {
                            graded = true
                            questions.forEachIndexed { idx, q ->
                                val p = answers[idx]
                                if (p != null && p != 4 && p != q.correctIndex) {
                                    featureStore.recordWrongAnswer(q.toWrongRecord("OMR • ${sets[setIdx].first}"))
                                }
                            }
                            onShowMessage("OMR evaluated! Wrong bubbles logged to Re-Test.")
                        },
                        modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp).testTag("omr_submit_btn")
                    ) {
                        Text("Evaluate OMR")
                    }
                }
            } else {
                var correct = 0
                var wrong = 0
                var optE = 0
                var blank = 0
                questions.forEachIndexed { idx, q ->
                    when (val p = answers[idx]) {
                        q.correctIndex -> correct++
                        4 -> optE++
                        null -> blank++
                        else -> wrong++
                    }
                }
                val net = correct * 2f - wrong * (2f / 3f)
                val dqFlag = (blank * 100) / questions.size > 10
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = if (dqFlag) MaterialTheme.colorScheme.errorContainer else MaterialTheme.colorScheme.primaryContainer
                    )
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("OMR Score: ${"%.2f".format(net)} / ${questions.size * 2}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("Correct: $correct • Wrong: $wrong • Option E: $optE • Left Blank: $blank", style = MaterialTheme.typography.bodySmall)
                        if (dqFlag) {
                            Text("⚠ Warning: >10% questions left unbubbled without Option E (would risk disqualification in RSSB/RPSC!).", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                        }
                        TextButton(onClick = { answers.clear(); graded = false }) { Text("Reset OMR Sheet") }
                    }
                }
            }
        }
    }
}

@Composable
private fun WrongAnswerRetestTab(
    featureStore: ScholarFeatureStore,
    onJumpToOmr: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    val wrongList by featureStore.wrongAnswers.collectAsStateWithLifecycle()
    val picked = remember { mutableStateMapOf<String, Int>() }
    var checked by remember { mutableStateOf(false) }

    if (wrongList.isEmpty()) {
        Column(
            modifier = Modifier.fillMaxSize().padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(Icons.Rounded.Verified, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(48.dp))
            Spacer(Modifier.height(10.dp))
            Text("Zero Wrong Answers Pending!", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text(
                "Whenever you miss a question in OMR, Speed Drills, CET Grad 2026, or Capsule Quizzes, it appears here automatically for targeted re-testing.",
                style = MaterialTheme.typography.bodySmall,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(12.dp))
            Button(onClick = onJumpToOmr, modifier = Modifier.defaultMinSize(minHeight = 48.dp)) {
                Text("Start an OMR Practice Set")
            }
        }
        return
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize().testTag("retest_list"),
        contentPadding = PaddingValues(14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item(key = "retest_header") {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Missed Questions (${wrongList.size})", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                TextButton(onClick = { featureStore.clearWrongAnswers(); picked.clear(); checked = false }) {
                    Text("Clear All")
                }
            }
        }

        items(wrongList, key = { it.id }) { rec ->
            val sel = picked[rec.id]
            Surface(
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)),
                color = MaterialTheme.colorScheme.surfaceContainerLowest
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("${rec.source} • Missed ${rec.missedCount}×", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.error, fontWeight = FontWeight.Bold)
                        IconButton(onClick = { featureStore.removeWrongAnswer(rec.id) }) {
                            Icon(Icons.Rounded.CheckCircleOutline, contentDescription = "Mark mastered")
                        }
                    }
                    Text(rec.questionEn, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold)
                    if (rec.questionHi.isNotBlank()) {
                        Text(rec.questionHi, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    rec.options.forEachIndexed { idx, opt ->
                        val bg = when {
                            checked && idx == rec.correctIndex -> MaterialTheme.colorScheme.primaryContainer
                            checked && sel == idx && idx != rec.correctIndex -> MaterialTheme.colorScheme.errorContainer
                            sel == idx -> MaterialTheme.colorScheme.secondaryContainer
                            else -> MaterialTheme.colorScheme.surfaceContainerLow
                        }
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .defaultMinSize(minHeight = 48.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(bg)
                                .clickable(enabled = !checked) { picked[rec.id] = idx }
                                .padding(horizontal = 10.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("${listOf("A", "B", "C", "D").getOrElse(idx) { "" }}. $opt", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                    if (checked && sel == rec.correctIndex) {
                        Text("✔ Mastered! Tap check icon above to remove.", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                    } else if (checked) {
                        Text("Ans: ${rec.explanationEn}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.error)
                    }
                }
            }
        }

        item(key = "retest_submit") {
            Button(
                onClick = {
                    checked = true
                    var fixed = 0
                    wrongList.forEach { rec ->
                        if (picked[rec.id] == rec.correctIndex) {
                            fixed++
                            featureStore.removeWrongAnswer(rec.id)
                        }
                    }
                    onShowMessage("Cleared $fixed mastered question(s)!")
                },
                modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp)
            ) {
                Text("Check & Auto-Clear Mastered")
            }
        }
    }
}

@Composable
private fun LightningSpeedDrillTab(
    featureStore: ScholarFeatureStore,
    onShowMessage: (String) -> Unit
) {
    val bank = SmartRevisionCatalogs.lightningDrillBank
    var durationSec by remember { mutableIntStateOf(60) }
    var running by remember { mutableStateOf(false) }
    var timeLeft by remember { mutableIntStateOf(60) }
    var idx by remember { mutableIntStateOf(0) }
    var correct by remember { mutableIntStateOf(0) }
    var wrong by remember { mutableIntStateOf(0) }
    var combo by remember { mutableIntStateOf(0) }
    var lastFeedback by remember { mutableStateOf("") }

    LaunchedEffect(running) {
        if (!running) return@LaunchedEffect
        while (running && timeLeft > 0) {
            delay(1000L)
            timeLeft--
        }
        if (timeLeft <= 0 && running) {
            running = false
            onShowMessage("Time's up! $correct right, $wrong missed.")
        }
    }

    val currentQ = bank[idx % bank.size]

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp).testTag("speed_drill_panel"),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        if (!running) {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.7f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Lightning Speed Drill", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text("Answer as many bilingual GK, Maths, Computer & Current Affairs questions as possible before time runs out!", style = MaterialTheme.typography.bodySmall)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf(30, 60).forEach { sec ->
                            FilterChip(
                                selected = durationSec == sec,
                                onClick = { durationSec = sec; timeLeft = sec },
                                label = { Text("${sec}s Round") },
                                modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                            )
                        }
                    }
                    if (correct + wrong > 0) {
                        Text("Last Round: $correct Correct • $wrong Wrong", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                    }
                    Button(
                        onClick = {
                            timeLeft = durationSec
                            correct = 0
                            wrong = 0
                            combo = 0
                            lastFeedback = ""
                            running = true
                        },
                        modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp).testTag("start_speed_drill_btn")
                    ) {
                        Icon(Icons.Rounded.Bolt, contentDescription = null)
                        Spacer(Modifier.width(6.dp))
                        Text("Start ${durationSec}s Drill")
                    }
                }
            }
        } else {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("⏱ ${timeLeft}s", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = if (timeLeft <= 10) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary)
                Text("✔ $correct  |  ✘ $wrong  |  🔥 ${combo}×", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
            }
            LinearProgressIndicator(
                progress = { timeLeft.toFloat() / durationSec.toFloat() },
                modifier = Modifier.fillMaxWidth()
            )
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(currentQ.subject, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                    Text(currentQ.questionEn, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                    Text(currentQ.questionHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    currentQ.options.forEachIndexed { oIdx, opt ->
                        Button(
                            onClick = {
                                if (oIdx == currentQ.correctIndex) {
                                    correct++
                                    combo++
                                    lastFeedback = "✔ Correct! ${currentQ.explanationEn}"
                                } else {
                                    wrong++
                                    combo = 0
                                    featureStore.recordWrongAnswer(currentQ.toWrongRecord("Speed Drill"))
                                    lastFeedback = "✘ Missed! Ans: ${currentQ.options[currentQ.correctIndex]}"
                                }
                                idx++
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                                contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                            ),
                            modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp)
                        ) {
                            Text(opt, style = MaterialTheme.typography.bodySmall, modifier = Modifier.fillMaxWidth())
                        }
                    }
                    if (lastFeedback.isNotBlank()) {
                        Text(lastFeedback, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                    }
                }
            }
            TextButton(onClick = { running = false }) { Text("Stop Round") }
        }
    }
}

private fun BilingualMcq.toWrongRecord(source: String) = WrongAnswerRecord(
    id = id,
    source = source,
    questionEn = questionEn,
    questionHi = questionHi,
    options = options,
    correctIndex = correctIndex,
    explanationEn = explanationEn,
    explanationHi = explanationHi
)
