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
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.Print
import androidx.compose.material.icons.filled.Save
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
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.DocumentExporter
import com.example.data.OfflineStudyEngine
import com.example.data.model.EvaluatedQuestionItem
import com.example.data.model.MarkingPreset
import com.example.data.model.PaperOmrEvaluationResult
import com.example.ui.viewmodel.ToolsViewModel
import kotlinx.coroutines.delay
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun OmrSimulatorScreen(
    toolsVm: ToolsViewModel,
    onBack: () -> Unit
) {
    BackHandler { onBack() }
    val context = LocalContext.current

    var examTitle by remember { mutableStateOf("Practice OMR Mock") }
    var totalQuestions by remember { mutableIntStateOf(50) }
    var selectedPreset by remember { mutableStateOf(MarkingPreset.BANKING) }
    var timerMinutes by remember { mutableIntStateOf(60) }
    var remainingSeconds by remember { mutableIntStateOf(60 * 60) }
    var timerRunning by remember { mutableStateOf(false) }

    val selectedAnswers = remember { mutableStateMapOf<Int, String>() }
    val flaggedQuestions = remember { mutableStateMapOf<Int, Boolean>() }
    var answerKeyText by remember { mutableStateOf("") }
    var result by remember { mutableStateOf<PaperOmrEvaluationResult?>(null) }

    LaunchedEffect(timerRunning, remainingSeconds) {
        if (timerRunning && remainingSeconds > 0) {
            delay(1000L)
            remainingSeconds--
        } else if (remainingSeconds == 0) {
            timerRunning = false
        }
    }

    val answeredCount = selectedAnswers.size
    val flaggedCount = flaggedQuestions.count { it.value }
    val mins = remainingSeconds / 60
    val secs = remainingSeconds % 60
    val timerFormatted = String.format(Locale.US, "%02d:%02d", mins, secs)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Bubble-Sheet Simulator", style = MaterialTheme.typography.titleMedium)
                        Text(
                            "$answeredCount/$totalQuestions marked • $flaggedCount flagged • $timerFormatted",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (remainingSeconds < 300) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("omr_sim_back")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(
                        onClick = { timerRunning = !timerRunning },
                        modifier = Modifier.testTag("omr_sim_timer_toggle")
                    ) {
                        Icon(
                            if (timerRunning) Icons.Default.Pause else Icons.Default.PlayArrow,
                            contentDescription = if (timerRunning) "Pause timer" else "Start timer"
                        )
                    }
                    IconButton(
                        onClick = {
                            DocumentExporter.exportBlankOmrPdfAndShare(context, examTitle, totalQuestions)
                        },
                        modifier = Modifier.testTag("omr_sim_print_blank")
                    ) {
                        Icon(Icons.Default.Print, contentDescription = "Print blank OMR PDF")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Setup & Controls Card
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedTextField(
                            value = examTitle,
                            onValueChange = { examTitle = it },
                            label = { Text("Mock / Exam Title") },
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("omr_sim_title")
                        )

                        Text("Questions", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf(20, 50, 100, 150, 200).forEach { count ->
                                FilterChip(
                                    selected = totalQuestions == count,
                                    onClick = {
                                        totalQuestions = count
                                        selectedAnswers.keys.filter { it > count }.forEach { selectedAnswers.remove(it) }
                                        timerMinutes = (count * 1.2).toInt().coerceIn(15, 180)
                                        remainingSeconds = timerMinutes * 60
                                        timerRunning = false
                                    },
                                    label = { Text("$count Qs") },
                                    modifier = Modifier.minimumInteractiveComponentSize()
                                )
                            }
                        }

                        Text("Marking Scheme", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            MarkingPreset.entries.forEach { preset ->
                                FilterChip(
                                    selected = selectedPreset == preset,
                                    onClick = { selectedPreset = preset },
                                    label = { Text(preset.label) },
                                    modifier = Modifier.minimumInteractiveComponentSize()
                                )
                            }
                        }

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Default.Timer, contentDescription = null, modifier = Modifier.size(18.dp))
                            Text(
                                "Timer: $timerFormatted (${selectedPreset.detail})",
                                style = MaterialTheme.typography.bodySmall,
                                modifier = Modifier.weight(1f)
                            )
                            OutlinedButton(
                                onClick = {
                                    remainingSeconds = timerMinutes * 60
                                    timerRunning = false
                                }
                            ) { Text("Reset") }
                            OutlinedButton(
                                onClick = {
                                    selectedAnswers.clear()
                                    flaggedQuestions.clear()
                                    result = null
                                }
                            ) { Text("Clear") }
                        }
                    }
                }
            }

            // Answer Key + Grade Offline Card
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f)),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            "Instant Offline Grading",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        OutlinedTextField(
                            value = answerKeyText,
                            onValueChange = { answerKeyText = it },
                            label = { Text("Paste Answer Key (e.g. 1:A, 2:C, 3:B…)") },
                            minLines = 2,
                            maxLines = 4,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("omr_sim_key_input")
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = {
                                    val responses = (1..totalQuestions)
                                        .filter { selectedAnswers.containsKey(it) }
                                        .joinToString(", ") { "$it:${selectedAnswers[it]}" }
                                    val graded = OfflineStudyEngine.evaluateOmrOfflineFromText(
                                        answerKeyText = answerKeyText,
                                        studentResponsesText = responses.ifBlank { "1:X" },
                                        examTitle = examTitle,
                                        positiveMarks = selectedPreset.positiveMarks,
                                        negativeMarks = selectedPreset.negativeMarks
                                    )
                                    if (graded != null) {
                                        // Include skipped items up to totalQuestions if key had them
                                        result = graded
                                        timerRunning = false
                                        toolsVm.saveOmrReportFromSimulator(graded)
                                    } else {
                                        val fallbackItems = (1..totalQuestions).map { q ->
                                            val marked = selectedAnswers[q] ?: "BLANK"
                                            EvaluatedQuestionItem(
                                                questionNumber = q,
                                                questionText = "Question $q",
                                                markedAnswer = marked,
                                                correctAnswer = "—",
                                                status = if (marked == "BLANK") "UNATTEMPTED" else "SOLVED",
                                                explanation = "Paste an Answer Key (1:A, 2:B…) to calculate marks."
                                            )
                                        }
                                        result = PaperOmrEvaluationResult(
                                            mode = "SOLVE_PAPER",
                                            examTitle = examTitle,
                                            summary = "Recorded $answeredCount bubbles (paste answer key to score).",
                                            positivePerQuestion = selectedPreset.positiveMarks,
                                            negativePerQuestion = selectedPreset.negativeMarks,
                                            items = fallbackItems
                                        )
                                    }
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("omr_sim_grade_btn")
                            ) {
                                Icon(Icons.Default.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Grade & Save")
                            }
                            OutlinedButton(
                                onClick = {
                                    DocumentExporter.exportBlankOmrPdfAndShare(context, examTitle, totalQuestions)
                                }
                            ) {
                                Icon(Icons.Default.Print, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(4.dp))
                                Text("Blank PDF")
                            }
                        }
                    }
                }
            }

            // Score Result Summary Card
            result?.let { res ->
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                "${res.examTitle} — Result",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                "Final Score: ${String.format(Locale.US, "%.2f", res.finalScore)} / ${String.format(Locale.US, "%.2f", res.maxMarks)}  (${res.accuracyPct}% acc)",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Text(
                                "Correct: ${res.correctCount} (+${String.format(Locale.US, "%.2f", res.totalPositiveMarks)})  •  Wrong: ${res.wrongCount} (−${String.format(Locale.US, "%.2f", res.totalNegativeDeduction)})  •  Skipped: ${res.unattemptedCount}",
                                style = MaterialTheme.typography.bodySmall
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Button(
                                    onClick = { toolsVm.saveWrongItemsToMistakes(res, "SIMULATOR") },
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Icon(Icons.Default.BookmarkBorder, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text("Save Wrong Qs")
                                }
                                OutlinedButton(
                                    onClick = {
                                        DocumentExporter.exportPdfAndShare(
                                            context,
                                            res.examTitle,
                                            "Bubble Simulator Report • ${res.accuracyPct}% Accuracy",
                                            toolsVm.formatOmrResultText(res)
                                        )
                                    }
                                ) {
                                    Icon(Icons.Default.Save, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text("PDF")
                                }
                            }
                        }
                    }
                }
            }

            // Bubble Sheet Grid
            items((1..totalQuestions).toList(), key = { it }) { qNo ->
                val marked = selectedAnswers[qNo]
                val flagged = flaggedQuestions[qNo] == true
                val gradedItem = result?.items?.firstOrNull { it.questionNumber == qNo }

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = when {
                        gradedItem?.status.equals("CORRECT", true) -> Color(0xFFE5F4EA)
                        gradedItem?.status.equals("WRONG", true) -> Color(0xFFFCE8E6)
                        flagged -> MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f)
                        else -> MaterialTheme.colorScheme.surfaceContainerLowest
                    },
                    border = BorderStroke(
                        1.dp,
                        if (flagged) MaterialTheme.colorScheme.tertiary
                        else MaterialTheme.colorScheme.outlineVariant
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            String.format(Locale.US, "%3d.", qNo),
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.width(38.dp)
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("A", "B", "C", "D").forEach { opt ->
                                val isSel = marked == opt
                                val isKey = gradedItem != null && gradedItem.correctAnswer.equals(opt, true)
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .size(36.dp)
                                        .clip(CircleShape)
                                        .background(
                                            when {
                                                isSel -> MaterialTheme.colorScheme.primary
                                                isKey -> Color(0xFF1E8E3E).copy(alpha = 0.25f)
                                                else -> Color.Transparent
                                            }
                                        )
                                        .clickable {
                                            if (isSel) selectedAnswers.remove(qNo)
                                            else selectedAnswers[qNo] = opt
                                        }
                                ) {
                                    Surface(
                                        shape = CircleShape,
                                        color = Color.Transparent,
                                        border = BorderStroke(
                                            1.5.dp,
                                            if (isSel) MaterialTheme.colorScheme.primary
                                            else if (isKey) Color(0xFF1E8E3E)
                                            else MaterialTheme.colorScheme.onSurfaceVariant
                                        ),
                                        modifier = Modifier.size(30.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(
                                                opt,
                                                style = MaterialTheme.typography.labelMedium,
                                                fontWeight = FontWeight.Bold,
                                                color = if (isSel) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                                            )
                                        }
                                    }
                                }
                            }
                        }
                        Row {
                            IconButton(onClick = { flaggedQuestions[qNo] = !flagged }) {
                                Icon(
                                    Icons.Default.Flag,
                                    contentDescription = "Flag question $qNo",
                                    tint = if (flagged) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.outline
                                )
                            }
                            if (marked != null) {
                                IconButton(onClick = { selectedAnswers.remove(qNo) }) {
                                    Icon(Icons.Default.Clear, contentDescription = "Clear answer $qNo", modifier = Modifier.size(18.dp))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
