package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.data.ScholarDeepContentCatalog

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EliminationCoachScreen(onBack: () -> Unit) {
    BackHandler { onBack() }
    val items = ScholarDeepContentCatalog.eliminationCoachItems
    val eliminated = remember { mutableStateMapOf<String, Set<Int>>() }
    val revealed = remember { mutableStateMapOf<String, Boolean>() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Elimination Trap Coach", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("विकल्प उन्मूलन प्रशिक्षक • Bilingual", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("elim_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(14.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item {
                Text(
                    "Tap any option to strike out traps first, then reveal why each distractor is wrong. / पहले गलत विकल्प हटाने हेतु टैप करें, फिर व्याख्या देखें।",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            items(items, key = { it.id }) { q ->
                val struck = eliminated[q.id].orEmpty()
                val show = revealed[q.id] == true
                Surface(shape = RoundedCornerShape(14.dp), color = MaterialTheme.colorScheme.surfaceContainerLowest, border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)), modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        AssistChip(onClick = {}, label = { Text(q.subjectEn) })
                        Text(q.questionEn, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                        Text(q.questionHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        q.options.forEachIndexed { oIdx, opt ->
                            val isStruck = oIdx in struck
                            val bg = when {
                                show && oIdx == q.correctIndex -> MaterialTheme.colorScheme.primaryContainer
                                isStruck -> MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.45f)
                                else -> MaterialTheme.colorScheme.surfaceContainerLow
                            }
                            Surface(color = bg, shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp).clickable {
                                if (!show) {
                                    eliminated[q.id] = if (isStruck) struck - oIdx else struck + oIdx
                                }
                            }) {
                                Column(modifier = Modifier.padding(10.dp)) {
                                    Text(
                                        opt,
                                        style = MaterialTheme.typography.bodySmall,
                                        fontWeight = if (show && oIdx == q.correctIndex) FontWeight.Bold else FontWeight.Normal,
                                        textDecoration = if (isStruck && !(show && oIdx == q.correctIndex)) TextDecoration.LineThrough else TextDecoration.None
                                    )
                                    if (show) {
                                        Text("${q.trapReasonsEn[oIdx]}\n${q.trapReasonsHi[oIdx]}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }
                            }
                        }
                        TextButton(onClick = { revealed[q.id] = !show }, modifier = Modifier.defaultMinSize(minHeight = 48.dp)) {
                            Text(if (show) "Hide Explanations / छिपाएँ" else "Reveal Traps & Answer / व्याख्या देखें")
                        }
                        if (show) {
                            Text("💡 ${q.takeawayEn}\n• ${q.takeawayHi}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}
