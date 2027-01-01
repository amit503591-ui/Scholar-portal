package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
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
import androidx.compose.ui.unit.dp
import com.example.core.ScholarFeatureStore
import com.example.core.ScholarPlusStore
import com.example.core.WrongAnswerRecord
import com.example.data.BilingualMcq
import com.example.data.BilingualVocabCatalog
import com.example.data.RajasthanDistrictsCatalog
import com.example.data.RajasthanGkMasterCatalog
import com.example.data.RssbCetGrad2026Catalog
import com.example.data.SmartRevisionCatalogs
import kotlinx.coroutines.delay
import java.util.Locale

data class CetMockQuestion(
    val number: Int,
    val sectionKey: String,
    val sectionLabel: String,
    val mcq: BilingualMcq
)

object Cet150MockGenerator {
    fun build150Questions(): List<CetMockQuestion> {
        val list = mutableListOf<CetMockQuestion>()
        var idx = 1

        fun add(key: String, label: String, q: BilingualMcq) {
            if (list.size < 150) {
                list += CetMockQuestion(idx++, key, label, q)
            }
        }

        // Core real bilingual MCQs first
        RssbCetGrad2026Catalog.practiceMcqs.forEach { add("polity_economy", "CET 2026 Core", it) }
        RajasthanGkMasterCatalog.practiceMcqs.forEach { add("history_culture", "Rajasthan GK", it) }
        BilingualVocabCatalog.quizMcqs.forEach { add("hindi_english", "Vocab & Language", it) }
        SmartRevisionCatalogs.aug2026Quiz.forEach { add("computer_ca", "Current Affairs", it) }
        SmartRevisionCatalogs.nov2026Quiz.forEach { add("computer_ca", "Current Affairs", it) }
        SmartRevisionCatalogs.lightningDrillBank.forEach { add("scitech_health", "Rapid GK & Sci", it) }
        com.example.data.AdvanceContentHub.mcqsForExam("CET").forEach { graded ->
            val key = when (graded.mcq.subject) {
                "Rajasthan GK" -> "history_culture"
                "Polity & Economy" -> "polity_economy"
                "General Science" -> "scitech_health"
                "Computer GK" -> "computer_ca"
                "Hindi & English" -> "hindi_english"
                else -> "geography"
            }
            add(key, "Advance • ${graded.mcq.subject}", graded.mcq)
        }

        // District factual MCQs (unique 41 districts!)
        val dists = RajasthanDistrictsCatalog.districts
        for (i in dists.indices) {
            if (list.size >= 150) break
            val d = dists[i]
            val d1 = dists[(i + 5) % dists.size].nameEn
            val d2 = dists[(i + 11) % dists.size].nameEn
            val d3 = dists[(i + 17) % dists.size].nameEn
            val rawOpts = listOf(d.nameEn, d1, d2, d3).shuffled(kotlin.random.Random(2026 + i))
            val ansIdx = rawOpts.indexOf(d.nameEn)
            add(
                "geography",
                "Rajasthan Geography",
                BilingualMcq(
                    id = "mock_dist_${d.id}",
                    subject = "Rajasthan Geography",
                    questionEn = "Which Rajasthan district is associated with '${d.fortOrHeritage.substringBefore(",")}' and ${d.mineralOrGi.substringBefore(",")}?",
                    questionHi = "'${d.fortOrHeritage.substringBefore(",")}' एवं '${d.mineralOrGi.substringBefore(",")}' राजस्थान के किस जिले से संबंधित हैं?",
                    options = rawOpts,
                    correctIndex = ansIdx,
                    explanationEn = "${d.nameEn} (${d.nameHi}) — ${d.region} region. ${d.famousFor}.",
                    explanationHi = "${d.nameHi} (${d.region} क्षेत्र) — ${d.famousFor}।"
                )
            )
        }

        // Fill remaining up to exactly 150 with deterministic bilingual Math & Reasoning MCQs
        var k = 1
        while (list.size < 150) {
            val a = 12 + (k * 7) % 35
            val pct = listOf(10, 15, 20, 25, 30)[k % 5]
            val ans = (a * 10 * pct) / 100
            val opts = listOf("${ans - 5}", "$ans", "${ans + 5}", "${ans + 12}")
            add(
                "reasoning_maths",
                "Reasoning & Maths",
                BilingualMcq(
                    id = "mock_math_$k",
                    subject = "Reasoning & Maths",
                    questionEn = "What is $pct% of ${a * 10}?",
                    questionHi = "${a * 10} का $pct% कितना होगा?",
                    options = opts,
                    correctIndex = 1,
                    explanationEn = "($pct × ${a * 10}) / 100 = $ans.",
                    explanationHi = "($pct × ${a * 10}) ÷ 100 = $ans।"
                )
            )
            k++
        }
        return list
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FullCetMockScreen(
    featureStore: ScholarFeatureStore,
    plusStore: ScholarPlusStore,
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler { onBack() }
    val questions = remember { Cet150MockGenerator.build150Questions() }
    val answers = remember { mutableStateMapOf<Int, Int>() } // qIndex -> 0..4 (4 == Option E / Skip)
    var currentIndex by remember { mutableIntStateOf(0) }
    var remainingSeconds by remember { mutableIntStateOf(180 * 60) } // 3 hours
    var submitted by remember { mutableStateOf(false) }
    var showPalette by remember { mutableStateOf(false) }

    LaunchedEffect(submitted) {
        while (!submitted && remainingSeconds > 0) {
            delay(1000L)
            remainingSeconds--
        }
        if (remainingSeconds == 0 && !submitted) {
            submitted = true
        }
    }

    val mins = remainingSeconds / 60
    val secs = remainingSeconds % 60
    val timerText = String.format(Locale.US, "%02d:%02d:%02d", mins / 60, mins % 60, secs)

    val gradeMock: () -> Unit = {
        submitted = true
        questions.forEachIndexed { i, q ->
            val pick = answers[i]
            if (pick != null && pick in 0..3) {
                val ok = pick == q.mcq.correctIndex
                plusStore.recordSectionResult(q.sectionKey, ok)
                if (!ok) {
                    featureStore.recordWrongAnswer(
                        WrongAnswerRecord(
                            id = q.mcq.id,
                            source = "CET 150-Q Mock",
                            questionEn = q.mcq.questionEn,
                            questionHi = q.mcq.questionHi,
                            options = q.mcq.options,
                            correctIndex = q.mcq.correctIndex,
                            explanationEn = q.mcq.explanationEn,
                            explanationHi = q.mcq.explanationHi
                        )
                    )
                }
            }
        }
        onShowMessage("150-Q Mock graded • Missed items saved to Re-Test")
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("CET 150-Q Full Mock", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("300 Marks • 1/3 Neg • $timerText", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("mock150_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    if (!submitted) {
                        IconButton(onClick = { showPalette = true }, modifier = Modifier.testTag("mock150_palette_btn")) {
                            Icon(Icons.Rounded.GridView, contentDescription = "Question palette")
                        }
                    }
                }
            )
        }
    ) { padding ->
        if (submitted) {
            val correct = questions.indices.count { answers[it] == questions[it].mcq.correctIndex }
            val wrong = questions.indices.count { val p = answers[it]; p != null && p in 0..3 && p != questions[it].mcq.correctIndex }
            val blanks = questions.indices.count { answers[it] == null }
            val dq = blanks > 15 // >10% blank without Option E
            val score = (correct * 2.0) - (wrong * (2.0 / 3.0))
            val pct = (score / 300.0 * 100.0).coerceIn(0.0, 100.0)
            val estPercentile = (pct * 0.92 + 8.0).coerceIn(5.0, 99.8)

            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding).testTag("mock150_result_list"),
                contentPadding = PaddingValues(14.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Card(colors = CardDefaults.cardColors(containerColor = if (dq) MaterialTheme.colorScheme.errorContainer else MaterialTheme.colorScheme.primaryContainer)) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(if (dq) "DISQUALIFIED (>10% Blank Rule)" else "Mock Exam Complete!", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                            Text(String.format(Locale.US, "Net Score: %.2f / 300  •  Est. Percentile: %.1f%%", score, estPercentile), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text("Correct: $correct (+${correct * 2})  |  Wrong: $wrong  |  Blank: $blanks  |  Option E (Skipped): ${questions.indices.count { answers[it] == 4 }}", style = MaterialTheme.typography.bodySmall)
                            if (dq) {
                                Text("You left $blanks bubbles completely blank (>15). Always darken Option E if skipping!", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error, fontWeight = FontWeight.Bold)
                            }
                            Button(
                                onClick = {
                                    answers.clear(); currentIndex = 0; remainingSeconds = 180 * 60; submitted = false
                                },
                                modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                            ) {
                                Text("Retake 150-Q Mock")
                            }
                        }
                    }
                }
                item {
                    Text("Section-Wise Breakdown", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                }
                val grouped = questions.groupBy { it.sectionLabel }
                grouped.forEach { (sec, items) ->
                    item(key = "res_$sec") {
                        val secOk = items.count { answers[it.number - 1] == it.mcq.correctIndex }
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLowest,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Row(modifier = Modifier.fillMaxWidth().padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(sec, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text("$secOk / ${items.size}", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        } else {
            val q = questions[currentIndex]
            val selected = answers[currentIndex]
            val attemptedCount = answers.size

            Column(
                modifier = Modifier.fillMaxSize().padding(padding).padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                LinearProgressIndicator(progress = { attemptedCount / 150f }, modifier = Modifier.fillMaxWidth())
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Q ${q.number} / 150  •  ${q.sectionLabel}", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    Text("Marked: $attemptedCount", style = MaterialTheme.typography.labelSmall)
                }

                LazyColumn(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        Text(q.mcq.questionEn, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(4.dp))
                        Text(q.mcq.questionHi, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    q.mcq.options.forEachIndexed { idx, opt ->
                        item(key = "opt_${q.number}_$idx") {
                            val isSel = selected == idx
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = if (isSel) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceContainerLowest,
                                border = BorderStroke(if (isSel) 2.dp else 1.dp, if (isSel) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).clickable { answers[currentIndex] = idx }
                            ) {
                                Text(
                                    "${('A' + idx)}.  $opt",
                                    modifier = Modifier.padding(14.dp),
                                    fontWeight = if (isSel) FontWeight.Bold else FontWeight.Normal
                                )
                            }
                        }
                    }
                    item(key = "opt_e_${q.number}") {
                        val isSel = selected == 4
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (isSel) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surfaceContainerLow,
                            border = BorderStroke(if (isSel) 2.dp else 1.dp, if (isSel) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.outlineVariant),
                            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).clickable { answers[currentIndex] = 4 }
                        ) {
                            Text(
                                "E.  Question Not Attempted (Safe Skip • अनुत्तरित)",
                                modifier = Modifier.padding(14.dp),
                                fontWeight = if (isSel) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    }
                }

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(
                        onClick = { if (currentIndex > 0) currentIndex-- },
                        enabled = currentIndex > 0,
                        modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp)
                    ) { Text("Prev") }
                    Button(
                        onClick = {
                            if (currentIndex < 149) currentIndex++ else gradeMock()
                        },
                        modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp).testTag("mock150_next_btn")
                    ) { Text(if (currentIndex < 149) "Next" else "Submit") }
                    FilledTonalButton(
                        onClick = gradeMock,
                        modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("mock150_submit_btn")
                    ) { Text("Finish") }
                }
            }
        }
    }

    if (showPalette) {
        AlertDialog(
            onDismissRequest = { showPalette = false },
            title = { Text("Jump to Question (1–150)") },
            text = {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(6),
                    modifier = Modifier.height(320.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    items(150) { idx ->
                        val ans = answers[idx]
                        val bg = when {
                            idx == currentIndex -> MaterialTheme.colorScheme.primary
                            ans == 4 -> MaterialTheme.colorScheme.secondaryContainer
                            ans != null -> MaterialTheme.colorScheme.primaryContainer
                            else -> MaterialTheme.colorScheme.surfaceContainerLow
                        }
                        Box(
                            modifier = Modifier
                                .height(40.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(bg)
                                .clickable { currentIndex = idx; showPalette = false },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                "${idx + 1}",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (idx == currentIndex) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            },
            confirmButton = { TextButton(onClick = { showPalette = false }) { Text("Close") } }
        )
    }
}
