package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.DocumentExporter
import com.example.data.PastPapersCatalog
import com.example.data.PastQuestionPaper
import com.example.data.model.EvaluatedQuestionItem
import com.example.data.model.PaperOmrEvaluationResult
import com.example.ui.viewmodel.ToolsViewModel
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun PastPapersScreen(
    toolsVm: ToolsViewModel,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var scopeFilter by remember { mutableStateOf("All") }
    var activePaper by remember { mutableStateOf<PastQuestionPaper?>(null) }
    var showSolutions by remember { mutableStateOf(false) }
    val pickedAnswers = remember { mutableStateMapOf<Int, Int>() }

    BackHandler {
        if (activePaper != null) {
            activePaper = null
            pickedAnswers.clear()
            showSolutions = false
        } else onBack()
    }

    val filtered = remember(scopeFilter) {
        PastPapersCatalog.papers.filter { scopeFilter == "All" || it.scope == scopeFilter }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(activePaper?.examName ?: "Old Question Papers & Keys") },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            if (activePaper != null) {
                                activePaper = null
                                pickedAnswers.clear()
                                showSolutions = false
                            } else onBack()
                        },
                        modifier = Modifier.testTag("pyq_back")
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    activePaper?.let { paper ->
                        IconButton(onClick = { showSolutions = !showSolutions }) {
                            Icon(
                                if (showSolutions) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                                contentDescription = "Toggle answer key"
                            )
                        }
                        IconButton(onClick = {
                            val letters = listOf("A", "B", "C", "D")
                            val body = buildString {
                                paper.questions.forEach { q ->
                                    appendLine("Q${q.number}. ${q.question}")
                                    q.options.forEachIndexed { idx, opt -> appendLine("   ${letters[idx]}) $opt") }
                                    if (showSolutions) {
                                        appendLine("   Answer: ${letters[q.correctIndex]} — ${q.explanation}")
                                    }
                                    appendLine()
                                }
                            }
                            DocumentExporter.exportPdfAndShare(
                                context,
                                "${paper.examName} (${paper.year})",
                                "Marking: +${paper.positiveMarks} / −${paper.negativeMarks}",
                                body
                            )
                        }) {
                            Icon(Icons.Default.PictureAsPdf, contentDescription = "Export paper PDF")
                        }
                    }
                }
            )
        }
    ) { padding ->
        val paper = activePaper
        if (paper == null) {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        PastPapersCatalog.scopes.forEach { sc ->
                            FilterChip(
                                selected = scopeFilter == sc,
                                onClick = { scopeFilter = sc },
                                label = { Text(sc) },
                                modifier = Modifier.minimumInteractiveComponentSize()
                            )
                        }
                    }
                }
                items(filtered, key = { it.id }) { p ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth().clickable {
                            activePaper = p
                            pickedAnswers.clear()
                            showSolutions = false
                        }
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text("${p.scope} • ${p.year} • ${p.subject}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                            Text(p.examName, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text("${p.questions.size} Questions with Answer Key & Explanations (+${p.positiveMarks}/−${p.negativeMarks})", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        } else {
            val letters = listOf("A", "B", "C", "D")
            val gradedCorrect = paper.questions.count { pickedAnswers[it.number] == it.correctIndex }
            val gradedWrong = paper.questions.count { pickedAnswers.containsKey(it.number) && pickedAnswers[it.number] != it.correctIndex }
            val netScore = gradedCorrect * paper.positiveMarks - gradedWrong * paper.negativeMarks
            val maxScore = paper.questions.size * paper.positiveMarks

            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("Year: ${paper.year} • +${paper.positiveMarks} / −${paper.negativeMarks}", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                            if (pickedAnswers.isNotEmpty() || showSolutions) {
                                Text(
                                    "Score so far: ${String.format(Locale.US, "%.2f", netScore)} / ${String.format(Locale.US, "%.2f", maxScore)} (Correct $gradedCorrect • Wrong $gradedWrong)",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Button(onClick = { showSolutions = !showSolutions }) {
                                    Icon(Icons.Default.CheckCircle, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text(if (showSolutions) "Hide Answers" else "Show Answer Key")
                                }
                                OutlinedButton(onClick = {
                                    val items = paper.questions.map { q ->
                                        val picked = pickedAnswers[q.number]
                                        val status = when {
                                            picked == null -> "UNATTEMPTED"
                                            picked == q.correctIndex -> "CORRECT"
                                            else -> "WRONG"
                                        }
                                        EvaluatedQuestionItem(
                                            questionNumber = q.number,
                                            questionText = q.question,
                                            markedAnswer = picked?.let { letters[it] } ?: "BLANK",
                                            correctAnswer = letters[q.correctIndex],
                                            status = status,
                                            explanation = q.explanation
                                        )
                                    }
                                    val result = PaperOmrEvaluationResult(
                                        mode = "CHECK_OMR",
                                        examTitle = paper.examName,
                                        summary = "${paper.year} PYQ Archive",
                                        positivePerQuestion = paper.positiveMarks,
                                        negativePerQuestion = paper.negativeMarks,
                                        items = items
                                    )
                                    toolsVm.saveOmrReportFromSimulator(result)
                                    toolsVm.saveWrongItemsToMistakes(result, "PYQ")
                                }) { Text("Save Score & Mistakes") }
                            }
                        }
                    }
                }

                items(paper.questions, key = { it.number }) { q ->
                    val picked = pickedAnswers[q.number]
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("Q${q.number}. ${q.question}", style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
                            q.options.forEachIndexed { idx, opt ->
                                val isSel = picked == idx
                                val isKey = showSolutions && idx == q.correctIndex
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = when {
                                        isKey -> MaterialTheme.colorScheme.primaryContainer
                                        isSel -> MaterialTheme.colorScheme.secondaryContainer
                                        else -> MaterialTheme.colorScheme.surface
                                    },
                                    border = BorderStroke(1.dp, if (isSel || isKey) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(10.dp))
                                        .clickable { pickedAnswers[q.number] = idx }
                                ) {
                                    Row(modifier = Modifier.padding(10.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Text("${letters[idx]})", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                                        Text(opt, style = MaterialTheme.typography.bodyMedium)
                                    }
                                }
                            }
                            if (showSolutions || picked != null) {
                                Text(
                                    "Answer: ${letters[q.correctIndex]} — ${q.explanation}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
