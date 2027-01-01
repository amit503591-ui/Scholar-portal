package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.ScholarPlusStore
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeakTopicRadarScreen(
    plusStore: ScholarPlusStore,
    onOpenCetSyllabus: () -> Unit,
    onOpenPracticeArcade: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler { onBack() }
    val stats by plusStore.sectionStats.collectAsStateWithLifecycle()
    val weakest = remember(stats) { stats.minByOrNull { it.accuracyPct } }
    val primaryColor = MaterialTheme.colorScheme.primary
    val gridColor = MaterialTheme.colorScheme.outlineVariant

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Weak-Topic Radar Chart", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("7-Section Accuracy Analytics", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("radar_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding).testTag("radar_list"),
            contentPadding = PaddingValues(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item(key = "radar_chart_card") {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(14.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text("CET 7-Section Strength Profile", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Canvas(
                            modifier = Modifier
                                .size(250.dp)
                                .testTag("weak_topic_radar_canvas")
                        ) {
                            val cx = size.width / 2f
                            val cy = size.height / 2f
                            val maxR = size.minDimension * 0.42f
                            val n = stats.size.coerceAtLeast(3)

                            // Draw concentric heptagon grid rings
                            listOf(0.25f, 0.5f, 0.75f, 1f).forEach { frac ->
                                val ring = Path()
                                for (i in 0 until n) {
                                    val ang = (2.0 * PI * i / n) - PI / 2.0
                                    val px = cx + (maxR * frac * cos(ang)).toFloat()
                                    val py = cy + (maxR * frac * sin(ang)).toFloat()
                                    if (i == 0) ring.moveTo(px, py) else ring.lineTo(px, py)
                                }
                                ring.close()
                                drawPath(ring, color = gridColor, style = Stroke(width = 2f))
                            }

                            // Axes
                            for (i in 0 until n) {
                                val ang = (2.0 * PI * i / n) - PI / 2.0
                                val ex = cx + (maxR * cos(ang)).toFloat()
                                val ey = cy + (maxR * sin(ang)).toFloat()
                                drawLine(gridColor, Offset(cx, cy), Offset(ex, ey), strokeWidth = 2f)
                            }

                            // Accuracy polygon
                            val dataPath = Path()
                            stats.forEachIndexed { i, rec ->
                                val frac = (rec.accuracyPct / 100f).coerceIn(0.1f, 1f)
                                val ang = (2.0 * PI * i / n) - PI / 2.0
                                val px = cx + (maxR * frac * cos(ang)).toFloat()
                                val py = cy + (maxR * frac * sin(ang)).toFloat()
                                if (i == 0) dataPath.moveTo(px, py) else dataPath.lineTo(px, py)
                            }
                            dataPath.close()
                            drawPath(dataPath, color = primaryColor.copy(alpha = 0.25f))
                            drawPath(dataPath, color = primaryColor, style = Stroke(width = 5f))

                            // Vertices
                            stats.forEachIndexed { i, rec ->
                                val frac = (rec.accuracyPct / 100f).coerceIn(0.1f, 1f)
                                val ang = (2.0 * PI * i / n) - PI / 2.0
                                val px = cx + (maxR * frac * cos(ang)).toFloat()
                                val py = cy + (maxR * frac * sin(ang)).toFloat()
                                drawCircle(color = primaryColor, radius = 8f, center = Offset(px, py))
                            }
                        }
                        Text(
                            "Updated automatically after every 150-Q Mock & practice drill.",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            weakest?.let { w ->
                item(key = "weakest_alert") {
                    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.72f))) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text("Priority Focus Area: ${w.label} (${w.accuracyPct}%)", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text("Spend 20 minutes revising ${w.label} notes before your next full mock.", style = MaterialTheme.typography.bodySmall)
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Button(onClick = onOpenCetSyllabus, modifier = Modifier.defaultMinSize(minHeight = 48.dp)) { Text("Revise Notes") }
                                OutlinedButton(onClick = onOpenPracticeArcade, modifier = Modifier.defaultMinSize(minHeight = 48.dp)) { Text("Speed Drill") }
                            }
                        }
                    }
                }
            }

            items(stats, key = { it.sectionKey }) { rec ->
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(rec.label, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text(
                                "${rec.accuracyPct}% (${rec.correct}/${rec.total})",
                                style = MaterialTheme.typography.labelLarge,
                                color = if (rec.accuracyPct < 60) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        LinearProgressIndicator(
                            progress = { rec.accuracyPct / 100f },
                            modifier = Modifier.fillMaxWidth(),
                            color = if (rec.accuracyPct < 60) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }
}
