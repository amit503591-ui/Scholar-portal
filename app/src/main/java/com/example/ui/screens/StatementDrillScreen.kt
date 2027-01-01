package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.ScholarFeatureStore
import com.example.core.WrongAnswerRecord
import com.example.data.DifficultyQuestionBank
import com.example.data.QuestionDifficulty

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatementDrillScreen(
    featureStore: ScholarFeatureStore,
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler { onBack() }
    val allItems = remember { DifficultyQuestionBank.allWithDifficulty() }
    var selectedDifficulty by remember { mutableStateOf<QuestionDifficulty?>(null) }
    var showOnlyStatement by remember { mutableStateOf(true) }
    val picks = remember { mutableStateMapOf<String, Int>() }

    val filtered = remember(allItems, selectedDifficulty, showOnlyStatement) {
        allItems.filter { g ->
            val diffOk = selectedDifficulty == null || g.difficulty == selectedDifficulty
            val stmtOk = !showOnlyStatement ||
                g.mcq.id.startsWith("stmt_") ||
                g.mcq.questionEn.contains("Statement", true) ||
                g.mcq.questionEn.contains("Assertion", true) ||
                g.mcq.questionEn.contains("Match", true)
            diffOk && stmtOk
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Statement & Difficulty Drill", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("कथन-कारण व कठिनाई अनुसार अभ्यास • ${filtered.size} Qs", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("stmt_drill_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(selected = showOnlyStatement, onClick = { showOnlyStatement = true }, label = { Text("Statement / कथन-कारण") }, modifier = Modifier.defaultMinSize(minHeight = 48.dp))
                    FilterChip(selected = !showOnlyStatement, onClick = { showOnlyStatement = false }, label = { Text("All Qs / सभी (${allItems.size})") }, modifier = Modifier.defaultMinSize(minHeight = 48.dp))
                }
            }
            item {
                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(selected = selectedDifficulty == null, onClick = { selectedDifficulty = null }, label = { Text("All Levels / सभी") }, modifier = Modifier.defaultMinSize(minHeight = 48.dp))
                    QuestionDifficulty.entries.forEach { d ->
                        FilterChip(
                            selected = selectedDifficulty == d,
                            onClick = { selectedDifficulty = d },
                            label = { Text("${d.labelEn} / ${d.labelHi}") },
                            modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                        )
                    }
                }
            }
            items(filtered, key = { it.mcq.id }) { g ->
                val q = g.mcq
                val picked = picks[q.id]
                Surface(shape = RoundedCornerShape(12.dp), color = MaterialTheme.colorScheme.surfaceContainerLowest, border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)), modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Surface(color = MaterialTheme.colorScheme.tertiaryContainer, shape = RoundedCornerShape(6.dp)) {
                                Text("${g.difficulty.labelEn} / ${g.difficulty.labelHi}", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
                            }
                            Text(q.subject, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                        }
                        Text(q.questionEn, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                        Text(q.questionHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        q.options.forEachIndexed { oIdx, opt ->
                            val bg = when {
                                picked != null && oIdx == q.correctIndex -> MaterialTheme.colorScheme.primaryContainer
                                picked == oIdx && oIdx != q.correctIndex -> MaterialTheme.colorScheme.errorContainer
                                else -> MaterialTheme.colorScheme.surfaceContainerLow
                            }
                            Surface(
                                color = bg,
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp).clickable(enabled = picked == null) {
                                    picks[q.id] = oIdx
                                    if (oIdx != q.correctIndex) {
                                        featureStore.recordWrongAnswer(WrongAnswerRecord(q.id, q.subject, q.questionEn, q.questionHi, q.options, q.correctIndex, q.explanationEn, q.explanationHi))
                                        onShowMessage("Saved to Mistakes / गलत उत्तर सहेजा गया")
                                    }
                                }
                            ) {
                                Text(opt, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(12.dp))
                            }
                        }
                        if (picked != null) {
                            Text("✓ ${q.explanationEn}\n• ${q.explanationHi}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                        }
                    }
                }
            }
        }
    }
}
