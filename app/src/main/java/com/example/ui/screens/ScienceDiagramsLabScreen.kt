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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.ScholarDeepContentCatalog

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScienceDiagramsLabScreen(onBack: () -> Unit) {
    BackHandler { onBack() }
    var tab by remember { mutableIntStateOf(0) }
    val picks = remember { mutableStateMapOf<String, Int>() }
    val pCol = MaterialTheme.colorScheme.primary
    val sCol = MaterialTheme.colorScheme.secondary
    val tCol = MaterialTheme.colorScheme.tertiary

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Science Visuals & CS Lab", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("विज्ञान चित्र कार्ड व कंप्यूटर लैब • Bilingual", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("sci_diag_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            PrimaryTabRow(selectedTabIndex = tab) {
                Tab(selected = tab == 0, onClick = { tab = 0 }, text = { Text("Diagrams / चित्र (4)") })
                Tab(selected = tab == 1, onClick = { tab = 1 }, text = { Text("SQL / Py / Excel (4)") })
            }
            if (tab == 0) {
                LazyColumn(contentPadding = PaddingValues(14.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(ScholarDeepContentCatalog.scienceDiagrams, key = { it.id }) { card ->
                        Surface(shape = RoundedCornerShape(14.dp), color = MaterialTheme.colorScheme.surfaceContainerLowest, border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant), modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("${card.titleEn} / ${card.titleHi}", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Canvas(modifier = Modifier.fillMaxWidth().height(110.dp)) {
                                    when (card.kind) {
                                        "EYE_MYOPIA" -> {
                                            drawCircle(pCol, radius = 42f, center = Offset(size.width * 0.55f, size.height * 0.5f), style = Stroke(5f))
                                            drawLine(tCol, Offset(20f, 35f), Offset(size.width * 0.5f, size.height * 0.5f), 4f)
                                            drawLine(tCol, Offset(20f, 75f), Offset(size.width * 0.5f, size.height * 0.5f), 4f)
                                            drawCircle(sCol, radius = 8f, center = Offset(size.width * 0.50f, size.height * 0.5f))
                                        }
                                        "HEART_FLOW" -> {
                                            val cx = size.width * 0.5f
                                            drawRect(pCol.copy(alpha = 0.25f), Offset(cx - 90f, 16f), Size(84f, 40f))
                                            drawRect(pCol.copy(alpha = 0.45f), Offset(cx - 90f, 60f), Size(84f, 40f))
                                            drawRect(tCol.copy(alpha = 0.25f), Offset(cx + 6f, 16f), Size(84f, 40f))
                                            drawRect(tCol.copy(alpha = 0.5f), Offset(cx + 6f, 60f), Size(84f, 40f))
                                        }
                                        "OHMS_CIRCUIT" -> {
                                            drawRect(pCol, Offset(size.width * 0.2f, 20f), Size(size.width * 0.6f, 70f), style = Stroke(5f))
                                            drawCircle(tCol, radius = 16f, center = Offset(size.width * 0.5f, 20f))
                                            drawRect(sCol, Offset(size.width * 0.42f, 82f), Size(size.width * 0.16f, 16f))
                                        }
                                        else -> {
                                            drawRect(tCol, Offset(size.width * 0.2f, 14f), Size(size.width * 0.6f, 82f), style = Stroke(6f))
                                            drawCircle(pCol, radius = 20f, center = Offset(size.width * 0.5f, size.height * 0.5f))
                                            drawCircle(sCol, radius = 10f, center = Offset(size.width * 0.34f, 44f))
                                            drawCircle(sCol, radius = 8f, center = Offset(size.width * 0.66f, 66f))
                                        }
                                    }
                                }
                                Text("Labels: ${card.labelsEn.joinToString(" • ")}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                Text("लेबल: ${card.labelsHi.joinToString(" • ")}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text("Exam Key: ${card.examPointsEn}\nमुख्य तथ्य: ${card.examPointsHi}", style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }
            } else {
                LazyColumn(contentPadding = PaddingValues(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(ScholarDeepContentCatalog.computerPracticalMcqs, key = { it.id }) { q ->
                        val picked = picks[q.id]
                        Surface(shape = RoundedCornerShape(12.dp), color = MaterialTheme.colorScheme.surfaceContainerLowest, border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant), modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                AssistChip(onClick = {}, label = { Text(q.subject) })
                                Text(q.questionEn, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                                Text(q.questionHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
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
                                    Text("✓ ${q.explanationEn}\n• ${q.explanationHi}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
