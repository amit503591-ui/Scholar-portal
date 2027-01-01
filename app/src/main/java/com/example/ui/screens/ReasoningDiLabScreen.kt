package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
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
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.ScholarPolicyAndEnvCatalog

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReasoningDiLabScreen(onBack: () -> Unit) {
    BackHandler { onBack() }
    val sets = ScholarPolicyAndEnvCatalog.diSets
    val picks = remember { mutableStateMapOf<String, Int>() }
    val barColor = MaterialTheme.colorScheme.primary
    val altColor = MaterialTheme.colorScheme.tertiary

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Reasoning & DI Chart Lab", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("डेटा व्याख्या व बार चार्ट अभ्यास • Bilingual", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("di_lab_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(14.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            items(sets, key = { it.id }) { set ->
                val maxVal = (set.bars.maxOfOrNull { it.second } ?: 1f).coerceAtLeast(1f)
                Surface(shape = RoundedCornerShape(14.dp), color = MaterialTheme.colorScheme.surfaceContainerLowest, border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant), modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(set.titleEn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text(set.titleHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Canvas(modifier = Modifier.fillMaxWidth().height(120.dp)) {
                            val slotW = size.width / set.bars.size
                            set.bars.forEachIndexed { i, (_, v) ->
                                val barH = (v / maxVal) * (size.height - 16f)
                                drawRoundRect(
                                    color = if (i % 2 == 0) barColor else altColor,
                                    topLeft = Offset(i * slotW + slotW * 0.2f, size.height - barH),
                                    size = Size(slotW * 0.6f, barH),
                                    cornerRadius = CornerRadius(10f, 10f)
                                )
                            }
                        }
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                            set.bars.forEach { (lbl, v) ->
                                Text("$lbl\n$v ${set.unit}", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.SemiBold)
                            }
                        }
                        HorizontalDivider()
                        set.questions.forEach { q ->
                            val picked = picks[q.id]
                            Text(q.questionEn, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold)
                            Text(q.questionHi, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            q.options.forEachIndexed { oIdx, opt ->
                                val bg = when {
                                    picked != null && oIdx == q.correctIndex -> MaterialTheme.colorScheme.primaryContainer
                                    picked == oIdx && oIdx != q.correctIndex -> MaterialTheme.colorScheme.errorContainer
                                    else -> MaterialTheme.colorScheme.surfaceContainerLow
                                }
                                Surface(color = bg, shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp).clickable(enabled = picked == null) { picks[q.id] = oIdx }) {
                                    Text(opt, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(10.dp))
                                }
                            }
                            if (picked != null) {
                                Text("✓ ${q.explanationEn} | ${q.explanationHi}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                            }
                        }
                    }
                }
            }
        }
    }
}
