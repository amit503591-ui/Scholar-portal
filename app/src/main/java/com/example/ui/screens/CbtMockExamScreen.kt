package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.OfflinePracticeBank
import com.example.data.model.EvaluatedQuestionItem
import com.example.data.model.GeneratedQuizQuestion
import com.example.data.model.MarkingPreset
import com.example.data.model.PaperOmrEvaluationResult
import com.example.ui.viewmodel.ToolsViewModel
import kotlinx.coroutines.delay
import java.util.Locale

private data class CbtQuestion(
    val globalIndex: Int,
    val section: String,
    val mcq: GeneratedQuizQuestion
)

private enum class CbtStage { SETUP, RUNNING, RESULT }

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun CbtMockExamScreen(
    toolsVm: ToolsViewModel,
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    val sections = remember { listOf("General Awareness", "Quantitative Aptitude", "Reasoning", "Polity & History") }
    var stage by remember { mutableStateOf(CbtStage.SETUP) }
    var questionsPerSection by remember { mutableIntStateOf(5) }
    var minutesPerSection by remember { mutableIntStateOf(6) }
    var sectionLockEnabled by remember { mutableStateOf(true) }
    var preset by remember { mutableStateOf(MarkingPreset.BANKING) }

    var questions by remember { mutableStateOf<List<CbtQuestion>>(emptyList()) }
    var activeSectionIdx by remember { mutableIntStateOf(0) }
    var activeGlobalIdx by remember { mutableIntStateOf(0) }
    var remainingSec by remember { mutableIntStateOf(360) }

    val answers = remember { mutableStateMapOf<Int, Int>() }
    val reviewed = remember { mutableStateMapOf<Int, Boolean>() }
    val visited = remember { mutableStateMapOf<Int, Boolean>() }
    val timeSpentSec = remember { mutableStateMapOf<Int, Int>() }
    var finalResult by remember { mutableStateOf<PaperOmrEvaluationResult?>(null) }
    var sectionSummary by remember { mutableStateOf("") }

    fun submitExam() {
        val items = questions.map { q ->
            val markedIdx = answers[q.globalIndex]
            val letters = listOf("A", "B", "C", "D")
            val markedLetter = markedIdx?.let { letters.getOrNull(it) } ?: "BLANK"
            val correctLetter = letters.getOrElse(q.mcq.correctIndex) { "A" }
            val status = when {
                markedIdx == null -> "UNATTEMPTED"
                markedIdx == q.mcq.correctIndex -> "CORRECT"
                else -> "WRONG"
            }
            val secs = timeSpentSec[q.globalIndex] ?: 0
            EvaluatedQuestionItem(
                questionNumber = q.globalIndex + 1,
                questionText = "[${q.section}] ${q.mcq.question}",
                markedAnswer = markedLetter,
                correctAnswer = correctLetter,
                status = status,
                explanation = "${q.mcq.explanation} (Time: ${secs}s)"
            )
        }
        val secBreakdown = sections.joinToString(" | ") { sec ->
            val sQs = questions.filter { it.section == sec }
            val sTime = sQs.sumOf { timeSpentSec[it.globalIndex] ?: 0 }
            val sCorrect = sQs.count { answers[it.globalIndex] == it.mcq.correctIndex }
            "${sec.substringBefore(" ")}: $sCorrect/${sQs.size} (${sTime}s)"
        }
        val res = PaperOmrEvaluationResult(
            mode = "CHECK_OMR",
            examTitle = "CBT Mock (${questions.size} Qs)",
            summary = secBreakdown,
            positivePerQuestion = preset.positiveMarks,
            negativePerQuestion = preset.negativeMarks,
            items = items
        )
        sectionSummary = secBreakdown
        finalResult = res
        toolsVm.saveCbtResult(res, secBreakdown)
        stage = CbtStage.RESULT
    }

    LaunchedEffect(stage, remainingSec, activeGlobalIdx) {
        if (stage == CbtStage.RUNNING) {
            delay(1000L)
            timeSpentSec[activeGlobalIdx] = (timeSpentSec[activeGlobalIdx] ?: 0) + 1
            if (remainingSec > 0) {
                remainingSec--
            } else if (sectionLockEnabled && activeSectionIdx < sections.lastIndex) {
                activeSectionIdx++
                val nextFirst = questions.firstOrNull { it.section == sections[activeSectionIdx] }?.globalIndex ?: activeGlobalIdx
                activeGlobalIdx = nextFirst
                visited[nextFirst] = true
                remainingSec = minutesPerSection * 60
            } else {
                submitExam()
            }
        }
    }

    val mins = remainingSec / 60
    val secs = remainingSec % 60
    val timerLabel = String.format(Locale.US, "%02d:%02d", mins, secs)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("CBT Mock Exam", style = MaterialTheme.typography.titleMedium)
                        if (stage == CbtStage.RUNNING) {
                            Text(
                                "${sections[activeSectionIdx]} • $timerLabel",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (remainingSec < 60) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("cbt_back")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    if (stage == CbtStage.RUNNING) {
                        Button(
                            onClick = { submitExam() },
                            modifier = Modifier.padding(end = 8.dp).testTag("cbt_submit_btn")
                        ) { Text("Submit") }
                    }
                }
            )
        }
    ) { padding ->
        when (stage) {
            CbtStage.SETUP -> LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text("100% Offline Computer-Based Test", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text(
                                "Simulates SSC/Banking/NTA exams with section-locked timers, color-coded question palette, and per-question time analytics.",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text("Questions per Section (4 sections)", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                listOf(5, 10, 15, 20).forEach { n ->
                                    FilterChip(
                                        selected = questionsPerSection == n,
                                        onClick = { questionsPerSection = n },
                                        label = { Text("$n (${n * 4} total)") },
                                        modifier = Modifier.minimumInteractiveComponentSize()
                                    )
                                }
                            }
                            Text("Minutes per Section", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                listOf(4, 6, 10, 15).forEach { m ->
                                    FilterChip(
                                        selected = minutesPerSection == m,
                                        onClick = { minutesPerSection = m },
                                        label = { Text("${m}m") },
                                        modifier = Modifier.minimumInteractiveComponentSize()
                                    )
                                }
                            }
                            Text("Marking Scheme", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                MarkingPreset.entries.forEach { p ->
                                    FilterChip(
                                        selected = preset == p,
                                        onClick = { preset = p },
                                        label = { Text(p.label) },
                                        modifier = Modifier.minimumInteractiveComponentSize()
                                    )
                                }
                            }
                            FilterChip(
                                selected = sectionLockEnabled,
                                onClick = { sectionLockEnabled = !sectionLockEnabled },
                                label = { Text(if (sectionLockEnabled) "Section-Locked Timer: ON" else "Section-Locked Timer: OFF") },
                                modifier = Modifier.minimumInteractiveComponentSize()
                            )
                        }
                    }
                }
                item {
                    Button(
                        onClick = {
                            val built = mutableListOf<CbtQuestion>()
                            val bankTopics = listOf("Mixed National & State GK", "Quant & Arithmetic", "Reasoning & Number Series", "Polity & History")
                            var gIdx = 0
                            sections.forEachIndexed { idx, sec ->
                                val qs = OfflinePracticeBank.generateQuizQuestions(bankTopics[idx], questionsPerSection)
                                qs.forEach { mcq -> built.add(CbtQuestion(gIdx++, sec, mcq)) }
                            }
                            questions = built
                            answers.clear()
                            reviewed.clear()
                            visited.clear()
                            timeSpentSec.clear()
                            activeSectionIdx = 0
                            activeGlobalIdx = 0
                            visited[0] = true
                            remainingSec = if (sectionLockEnabled) minutesPerSection * 60 else minutesPerSection * 60 * sections.size
                            stage = CbtStage.RUNNING
                        },
                        modifier = Modifier.fillMaxWidth().testTag("cbt_start_btn")
                    ) {
                        Icon(Icons.Default.PlayArrow, contentDescription = null)
                        Spacer(Modifier.width(6.dp))
                        Text("Start CBT Mock Exam")
                    }
                }
            }

            CbtStage.RUNNING -> {
                val activeQ = questions.getOrNull(activeGlobalIdx)
                val secQs = questions.filter { it.section == sections[activeSectionIdx] }
                LazyColumn(
                    modifier = Modifier.fillMaxSize().padding(padding),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Section Tabs
                    item {
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            sections.forEachIndexed { idx, sec ->
                                val enabled = !sectionLockEnabled || idx == activeSectionIdx
                                FilterChip(
                                    selected = idx == activeSectionIdx,
                                    enabled = enabled,
                                    onClick = {
                                        activeSectionIdx = idx
                                        val first = questions.firstOrNull { it.section == sec }?.globalIndex ?: 0
                                        activeGlobalIdx = first
                                        visited[first] = true
                                    },
                                    label = { Text(sec.substringBefore(" ")) },
                                    modifier = Modifier.minimumInteractiveComponentSize()
                                )
                            }
                        }
                    }

                    // Active Question
                    activeQ?.let { cq ->
                        item {
                            Card(
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                                shape = RoundedCornerShape(16.dp)
                            ) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                        Text("Q${cq.globalIndex + 1} • ${cq.section}", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                            Icon(Icons.Default.Timer, contentDescription = null, modifier = Modifier.size(14.dp))
                                            Text("${timeSpentSec[cq.globalIndex] ?: 0}s", style = MaterialTheme.typography.labelSmall)
                                        }
                                    }
                                    Text(cq.mcq.question, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
                                    val opts = listOf(cq.mcq.optionA, cq.mcq.optionB, cq.mcq.optionC, cq.mcq.optionD)
                                    val letters = listOf("A", "B", "C", "D")
                                    opts.forEachIndexed { optIdx, text ->
                                        val isSel = answers[cq.globalIndex] == optIdx
                                        Surface(
                                            shape = RoundedCornerShape(12.dp),
                                            color = if (isSel) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface,
                                            border = BorderStroke(1.dp, if (isSel) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant),
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .clip(RoundedCornerShape(12.dp))
                                                .clickable { answers[cq.globalIndex] = optIdx }
                                        ) {
                                            Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                                Text(letters[optIdx], fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                                                Text(text, style = MaterialTheme.typography.bodyMedium)
                                            }
                                        }
                                    }
                                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        OutlinedButton(onClick = { reviewed[cq.globalIndex] = !(reviewed[cq.globalIndex] ?: false) }) {
                                            Icon(Icons.Default.Flag, contentDescription = null, modifier = Modifier.size(16.dp))
                                            Spacer(Modifier.width(4.dp))
                                            Text(if (reviewed[cq.globalIndex] == true) "Unmark Review" else "Mark Review")
                                        }
                                        OutlinedButton(onClick = { answers.remove(cq.globalIndex) }) {
                                            Text("Clear")
                                        }
                                        Button(onClick = {
                                            val nextInSec = secQs.firstOrNull { it.globalIndex > cq.globalIndex }
                                            if (nextInSec != null) {
                                                activeGlobalIdx = nextInSec.globalIndex
                                                visited[activeGlobalIdx] = true
                                            } else if (activeSectionIdx < sections.lastIndex) {
                                                activeSectionIdx++
                                                val firstNext = questions.firstOrNull { it.section == sections[activeSectionIdx] }?.globalIndex ?: cq.globalIndex
                                                activeGlobalIdx = firstNext
                                                visited[firstNext] = true
                                                if (sectionLockEnabled) remainingSec = minutesPerSection * 60
                                            }
                                        }) {
                                            Text("Save & Next")
                                            Spacer(Modifier.width(4.dp))
                                            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(16.dp))
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Question Palette
                    item {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("Question Palette (${sections[activeSectionIdx]})", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    secQs.forEach { q ->
                                        val isAns = answers.containsKey(q.globalIndex)
                                        val isRev = reviewed[q.globalIndex] == true
                                        val isVis = visited[q.globalIndex] == true
                                        val bg = when {
                                            isAns && isRev -> Color(0xFF1A73E8)
                                            isRev -> Color(0xFF7B1FA2)
                                            isAns -> Color(0xFF1E8E3E)
                                            isVis -> Color(0xFFD93025)
                                            else -> MaterialTheme.colorScheme.surfaceContainerHighest
                                        }
                                        val fg = if (isAns || isRev || isVis) Color.White else MaterialTheme.colorScheme.onSurface
                                        Box(
                                            contentAlignment = Alignment.Center,
                                            modifier = Modifier
                                                .minimumInteractiveComponentSize()
                                                .size(38.dp)
                                                .clip(CircleShape)
                                                .background(bg)
                                                .clickable {
                                                    activeGlobalIdx = q.globalIndex
                                                    visited[q.globalIndex] = true
                                                }
                                        ) {
                                            Text("${q.globalIndex + 1}", color = fg, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                                        }
                                    }
                                }
                                Text(
                                    "Green: Answered • Purple: Review • Blue: Ans+Review • Red: Skipped • Gray: Unvisited",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            CbtStage.RESULT -> {
                val res = finalResult
                LazyColumn(
                    modifier = Modifier.fillMaxSize().padding(padding),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    if (res != null) {
                        item {
                            Card(
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                                shape = RoundedCornerShape(16.dp)
                            ) {
                                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Icon(Icons.Default.CheckCircle, contentDescription = null)
                                        Text("CBT Exam Submitted & Saved", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                    }
                                    Text(
                                        "Net Score: ${String.format(Locale.US, "%.2f", res.finalScore)} / ${String.format(Locale.US, "%.2f", res.maxMarks)} (${res.accuracyPct}% acc)",
                                        style = MaterialTheme.typography.titleLarge,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        "Correct: ${res.correctCount} (+${String.format(Locale.US, "%.2f", res.totalPositiveMarks)}) • Wrong: ${res.wrongCount} (−${String.format(Locale.US, "%.2f", res.totalNegativeDeduction)}) • Skipped: ${res.unattemptedCount}",
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                    Text("Sections: $sectionSummary", style = MaterialTheme.typography.labelMedium)
                                    Spacer(Modifier.height(4.dp))
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Button(onClick = { toolsVm.saveWrongItemsToMistakes(res, "CBT_MOCK") }, modifier = Modifier.weight(1f)) {
                                            Text("Save Wrong Qs")
                                        }
                                        OutlinedButton(onClick = { stage = CbtStage.SETUP }, modifier = Modifier.weight(1f)) {
                                            Text("New Mock")
                                        }
                                    }
                                }
                            }
                        }
                        items(res.items, key = { it.questionNumber }) { item ->
                            Card(
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                    Text("Q${item.questionNumber} [${item.status}] • Marked: ${item.markedAnswer} | Key: ${item.correctAnswer}", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                                    Text(item.questionText, style = MaterialTheme.typography.bodyMedium)
                                    Text(item.explanation, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
