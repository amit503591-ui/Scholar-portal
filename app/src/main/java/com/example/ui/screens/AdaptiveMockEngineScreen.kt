package com.example.ui.screens

import android.content.Intent
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.ScholarFeatureStore
import com.example.core.ScholarPlusStore
import com.example.core.WrongAnswerRecord
import com.example.data.DifficultyQuestionBank
import com.example.data.GradedBilingualMcq

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdaptiveMockEngineScreen(
    featureStore: ScholarFeatureStore,
    plusStore: ScholarPlusStore,
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val sectionStats by plusStore.sectionStats.collectAsStateWithLifecycle()
    val bank = remember { DifficultyQuestionBank.allWithDifficulty() }

    val weakestLabel = remember(sectionStats) {
        sectionStats.minByOrNull { it.accuracyPct }?.label ?: "General"
    }

    var quiz by remember { mutableStateOf<List<GradedBilingualMcq>>(emptyList()) }
    var currentIdx by remember { mutableIntStateOf(0) }
    var answers by remember { mutableStateOf<Map<Int, Int>>(emptyMap()) }
    var timeSpentSec by remember { mutableStateOf<Map<Int, Long>>(emptyMap()) }
    var questionStartMs by remember { mutableLongStateOf(System.currentTimeMillis()) }
    var finished by remember { mutableStateOf(false) }

    val buildAdaptiveQuiz: () -> Unit = {
        val wrongIds = featureStore.wrongAnswers.value.map { it.id }.toSet()
        val prioritized = bank.filter { it.mcq.id in wrongIds } + bank.shuffled()
        quiz = prioritized.distinctBy { it.mcq.id }.take(12)
        currentIdx = 0
        answers = emptyMap()
        timeSpentSec = emptyMap()
        questionStartMs = System.currentTimeMillis()
        finished = false
    }

    LaunchedEffect(Unit) {
        if (quiz.isEmpty()) buildAdaptiveQuiz()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Adaptive Weakness Mock", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("अनुकूल मॉक टेस्ट • Focus: $weakestLabel", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("adaptive_mock_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    if (finished) {
                        IconButton(onClick = {
                            val correct = quiz.indices.count { answers[it] == quiz[it].mcq.correctIndex }
                            val code = "SD-${System.currentTimeMillis().toString().takeLast(5)}"
                            val msg = "ScholarDesk Bilingual Challenge [$code]\nScore: $correct/${quiz.size}\nBeat my score on Adaptive Weakness Mock!"
                            runCatching {
                                context.startActivity(Intent.createChooser(Intent(Intent.ACTION_SEND).apply {
                                    type = "text/plain"; putExtra(Intent.EXTRA_TEXT, msg)
                                }, "Share Challenge"))
                            }
                        }) { Icon(Icons.Rounded.Share, contentDescription = "Share Challenge") }
                    }
                }
            )
        }
    ) { padding ->
        if (finished && quiz.isNotEmpty()) {
            val correct = quiz.indices.count { answers[it] == quiz[it].mcq.correctIndex }
            val maxTime = (timeSpentSec.values.maxOrNull() ?: 1L).coerceAtLeast(1L)
            LazyColumn(modifier = Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                item {
                    Surface(shape = RoundedCornerShape(14.dp), color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f), modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text("Result / परिणाम: $correct / ${quiz.size}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text("Time-per-Question Heatmap / प्रति प्रश्न समय हीटमैप", style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }
                itemsIndexed(quiz) { idx, item ->
                    val ok = answers[idx] == item.mcq.correctIndex
                    val sec = timeSpentSec[idx] ?: 0L
                    Surface(shape = RoundedCornerShape(10.dp), color = MaterialTheme.colorScheme.surfaceContainerLowest, border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant), modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("Q${idx + 1} (${item.difficulty.labelEn}) • ${if (ok) "✓ Right" else "✗ Wrong"}", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = if (ok) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error)
                                Text("${sec}s", style = MaterialTheme.typography.labelSmall)
                            }
                            LinearProgressIndicator(progress = { (sec.toFloat() / maxTime.toFloat()).coerceIn(0.08f, 1f) }, color = if (ok) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error, modifier = Modifier.fillMaxWidth().height(6.dp))
                            Text(item.mcq.questionEn, style = MaterialTheme.typography.bodySmall, maxLines = 2)
                        }
                    }
                }
                item {
                    Button(onClick = buildAdaptiveQuiz, modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp)) {
                        Text("New Adaptive Round / नया अभ्यास शुरू करें")
                    }
                }
            }
        } else {
            val current = quiz.getOrNull(currentIdx)
            if (current != null) {
                val q = current.mcq
                Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        AssistChip(onClick = {}, label = { Text("Q ${currentIdx + 1}/${quiz.size} • ${current.difficulty.labelEn}/${current.difficulty.labelHi}") })
                        Text(q.subject, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                    }
                    Text(q.questionEn, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(q.questionHi, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    q.options.forEachIndexed { oIdx, opt ->
                        val picked = answers[currentIdx] == oIdx
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = if (picked) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surfaceContainerLow,
                            modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 50.dp).clickable {
                                val elapsed = ((System.currentTimeMillis() - questionStartMs) / 1000L).coerceAtLeast(1L)
                                timeSpentSec = timeSpentSec + (currentIdx to elapsed)
                                answers = answers + (currentIdx to oIdx)
                            }
                        ) {
                            Text(opt, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(14.dp))
                        }
                    }
                    Spacer(Modifier.weight(1f))
                    Button(
                        onClick = {
                            val elapsed = ((System.currentTimeMillis() - questionStartMs) / 1000L).coerceAtLeast(1L)
                            if (currentIdx !in timeSpentSec) timeSpentSec = timeSpentSec + (currentIdx to elapsed)
                            if (answers[currentIdx] != q.correctIndex) {
                                featureStore.recordWrongAnswer(WrongAnswerRecord(q.id, q.subject, q.questionEn, q.questionHi, q.options, q.correctIndex, q.explanationEn, q.explanationHi))
                            }
                            if (currentIdx + 1 >= quiz.size) {
                                finished = true
                                onShowMessage("Heatmap ready! / हीटमैप तैयार!")
                            } else {
                                currentIdx++
                                questionStartMs = System.currentTimeMillis()
                            }
                        },
                        modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 52.dp).testTag("adaptive_next_btn")
                    ) {
                        Text(if (currentIdx + 1 >= quiz.size) "Finish & View Heatmap / परिणाम देखें" else "Next Question / अगला प्रश्न")
                    }
                }
            }
        }
    }
}
