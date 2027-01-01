package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.ScholarFeatureStore
import com.example.core.WrongAnswerRecord
import com.example.data.DifficultyQuestionBank
import com.example.data.GradedBilingualMcq
import com.example.data.QuestionDifficulty
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomMockBuilderScreen(
    featureStore: ScholarFeatureStore,
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler { onBack() }
    val bank = remember { DifficultyQuestionBank.allWithDifficulty() }
    val subjects = remember(bank) { listOf("All") + bank.map { it.mcq.subject }.distinct().take(12) }

    var selectedDifficulty by remember { mutableStateOf<QuestionDifficulty?>(null) }
    var selectedSubject by remember { mutableStateOf("All") }
    var targetCount by remember { mutableIntStateOf(25) }
    var optionE by remember { mutableStateOf(true) }
    var negativeMarking by remember { mutableStateOf(true) }

    var activeQuiz by remember { mutableStateOf<List<GradedBilingualMcq>?>(null) }
    var answers by remember { mutableStateOf<Map<Int, Int>>(emptyMap()) }
    var submitted by remember { mutableStateOf(false) }
    var secondsLeft by remember { mutableIntStateOf(0) }

    LaunchedEffect(activeQuiz, submitted) {
        if (activeQuiz != null && !submitted) {
            while (secondsLeft > 0) {
                delay(1000L)
                secondsLeft--
            }
            if (secondsLeft == 0 && activeQuiz != null) submitted = true
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Custom Mock Builder", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("कस्टम मॉक टेस्ट • ${bank.size} Bilingual Qs", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { if (activeQuiz != null) activeQuiz = null else onBack() }, modifier = Modifier.testTag("custom_mock_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        val quiz = activeQuiz
        if (quiz == null) {
            val previewPool = remember(bank, selectedDifficulty, selectedSubject) {
                bank.filter { item ->
                    val diffOk = selectedDifficulty == null || item.difficulty == selectedDifficulty
                    val subOk = selectedSubject == "All" || item.mcq.subject.equals(selectedSubject, true)
                    diffOk && subOk
                }
            }
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding).testTag("custom_mock_setup_list"),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Text("1. Difficulty Level / कठिनाई स्तर", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(6.dp))
                    Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilterChip(selected = selectedDifficulty == null, onClick = { selectedDifficulty = null }, label = { Text("All / सभी") }, modifier = Modifier.defaultMinSize(minHeight = 48.dp))
                        QuestionDifficulty.entries.forEach { d ->
                            FilterChip(
                                selected = selectedDifficulty == d,
                                onClick = { selectedDifficulty = d },
                                label = { Text("${d.labelEn} / ${d.labelHi}") },
                                modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("mock_diff_${d.name.lowercase()}")
                            )
                        }
                    }
                }
                item {
                    Text("2. Subject / विषय चुनें", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(6.dp))
                    Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        subjects.forEach { s ->
                            FilterChip(selected = selectedSubject == s, onClick = { selectedSubject = s }, label = { Text(s) }, modifier = Modifier.defaultMinSize(minHeight = 48.dp))
                        }
                    }
                }
                item {
                    Text("3. Question Count / प्रश्न संख्या", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(6.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf(15, 25, 50, 100).forEach { cnt ->
                            FilterChip(selected = targetCount == cnt, onClick = { targetCount = cnt }, label = { Text("$cnt Qs") }, modifier = Modifier.defaultMinSize(minHeight = 48.dp))
                        }
                    }
                }
                item {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                        Text("RSSB Option E (Not Attempted / अनुत्तरित)", style = MaterialTheme.typography.bodyMedium)
                        Switch(checked = optionE, onCheckedChange = { optionE = it })
                    }
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                        Text("1/3 Negative Marking / नकारात्मक अंकन", style = MaterialTheme.typography.bodyMedium)
                        Switch(checked = negativeMarking, onCheckedChange = { negativeMarking = it })
                    }
                }
                item {
                    Surface(shape = RoundedCornerShape(12.dp), color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f), modifier = Modifier.fillMaxWidth()) {
                        Text(
                            "Matching Bilingual Pool: ${previewPool.size} Qs available / ${previewPool.size} द्विभाषी प्रश्न उपलब्ध",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
                item {
                    Button(
                        onClick = {
                            val chosen = previewPool.shuffled().take(targetCount.coerceAtMost(previewPool.size))
                            if (chosen.isEmpty()) {
                                onShowMessage("No matching questions found")
                            } else {
                                activeQuiz = chosen
                                answers = emptyMap()
                                submitted = false
                                secondsLeft = chosen.size * 60
                            }
                        },
                        modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 52.dp).testTag("start_custom_mock_btn")
                    ) {
                        Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                        Spacer(Modifier.width(6.dp))
                        Text("Start Bilingual Mock / मॉक शुरू करें")
                    }
                }
            }
        } else {
            val mins = secondsLeft / 60
            val secs = secondsLeft % 60
            val correctCount = quiz.indices.count { answers[it] == quiz[it].mcq.correctIndex }
            val wrongCount = quiz.indices.count { answers[it] != null && answers[it] != 4 && answers[it] != quiz[it].mcq.correctIndex }
            val netScore = (correctCount * 2f) - if (negativeMarking) (wrongCount * (2f / 3f)) else 0f

            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                item {
                    Surface(shape = RoundedCornerShape(12.dp), color = MaterialTheme.colorScheme.secondaryContainer, modifier = Modifier.fillMaxWidth()) {
                        Row(modifier = Modifier.padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Text(if (submitted) "Score: %.2f / ${quiz.size * 2}".format(netScore) else "Time Left / समय: %02d:%02d".format(mins, secs), fontWeight = FontWeight.Bold)
                            Text("Ans: ${answers.size}/${quiz.size}", style = MaterialTheme.typography.labelMedium)
                        }
                    }
                }
                itemsIndexed(quiz, key = { idx, g -> "${g.mcq.id}_$idx" }) { idx, item ->
                    val q = item.mcq
                    val picked = answers[idx]
                    val opts = if (optionE) q.options + "E. Not Attempted / अनुत्तरित" else q.options
                    Surface(shape = RoundedCornerShape(12.dp), color = MaterialTheme.colorScheme.surfaceContainerLowest, border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)), modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                AssistChip(onClick = {}, label = { Text("${item.difficulty.labelEn} / ${item.difficulty.labelHi}", style = MaterialTheme.typography.labelSmall) })
                                AssistChip(onClick = {}, label = { Text(q.subject, style = MaterialTheme.typography.labelSmall) })
                            }
                            Text("Q${idx + 1}. ${q.questionEn}", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                            Text(q.questionHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            opts.forEachIndexed { oIdx, label ->
                                val isSelected = picked == oIdx
                                val bg = when {
                                    submitted && oIdx == q.correctIndex -> MaterialTheme.colorScheme.primaryContainer
                                    submitted && isSelected && oIdx != q.correctIndex -> MaterialTheme.colorScheme.errorContainer
                                    isSelected -> MaterialTheme.colorScheme.secondaryContainer
                                    else -> MaterialTheme.colorScheme.surfaceContainerLow
                                }
                                Surface(
                                    color = bg,
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp).clickable(enabled = !submitted) {
                                        answers = answers + (idx to oIdx)
                                    }
                                ) {
                                    Text(label, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(12.dp))
                                }
                            }
                            if (submitted) {
                                Text("✓ ${q.explanationEn}\n• ${q.explanationHi}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                            }
                        }
                    }
                }
                item {
                    if (!submitted) {
                        Button(
                            onClick = {
                                submitted = true
                                quiz.forEachIndexed { idx, g ->
                                    val pick = answers[idx]
                                    if (pick != null && pick != 4 && pick != g.mcq.correctIndex) {
                                        featureStore.recordWrongAnswer(
                                            WrongAnswerRecord(g.mcq.id, "Custom Mock (${g.difficulty.labelEn})", g.mcq.questionEn, g.mcq.questionHi, g.mcq.options, g.mcq.correctIndex, g.mcq.explanationEn, g.mcq.explanationHi)
                                        )
                                    }
                                }
                                onShowMessage("Mock graded! Wrong answers saved to notebook.")
                            },
                            modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 52.dp)
                        ) { Text("Submit & Grade / परिणाम देखें") }
                    } else {
                        OutlinedButton(onClick = { activeQuiz = null }, modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp)) {
                            Text("Build Another Mock / नया मॉक बनाएँ")
                        }
                    }
                }
            }
        }
    }
}
