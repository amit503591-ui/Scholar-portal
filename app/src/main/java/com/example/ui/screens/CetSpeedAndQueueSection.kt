package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.TrendingUp
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.CetOfflineHubStore
import com.example.data.CetCompleteSyllabusCatalog
import kotlinx.coroutines.delay
import kotlin.math.abs
import kotlin.random.Random

private data class SpeedQuestion(val prompt: String, val options: List<String>, val correctIndex: Int, val tag: String)

private fun nextSpeedQuestion(seed: Int): SpeedQuestion {
    val r = Random(seed * 997 + 13)
    return when (seed % 6) {
        0 -> { // Multiplication Tables
            val a = r.nextInt(12, 26)
            val b = r.nextInt(4, 15)
            val ans = a * b
            val opts = listOf(ans, ans + a, ans - b, ans + 10).distinct().shuffled(r).let {
                if (it.size == 4) it else listOf(ans, ans + 2, ans + 4, ans - 2).shuffled(r)
            }
            SpeedQuestion("$a × $b = ?", opts.map(Int::toString), opts.indexOf(ans), "Tables")
        }
        1 -> { // Squares & Cubes
            val n = r.nextInt(13, 35)
            val ans = n * n
            val opts = listOf(ans, ans + 2 * n - 1, ans - 2 * n + 1, ans + 10).distinct().shuffled(r)
            SpeedQuestion("$n² = ?", opts.map(Int::toString), opts.indexOf(ans), "Squares")
        }
        2 -> { // % <-> Fraction
            val pairs = listOf("1/8" to "12.5%", "1/6" to "16.67%", "1/7" to "14.28%", "3/8" to "37.5%", "5/8" to "62.5%", "1/9" to "11.11%", "1/11" to "9.09%", "1/12" to "8.33%")
            val p = pairs[r.nextInt(pairs.size)]
            val wrong = pairs.filter { it.first != p.first }.shuffled(r).take(3).map { it.second }
            val opts = (wrong + p.second).shuffled(r)
            SpeedQuestion("Fraction ${p.first} = ?", opts, opts.indexOf(p.second), "%↔Frac")
        }
        3 -> { // Clock Angle
            val h = r.nextInt(1, 12)
            val m = listOf(0, 10, 20, 30, 40, 50)[r.nextInt(6)]
            val raw = abs(30 * h - 5.5 * m)
            val ang = minOf(raw, 360.0 - raw)
            val fmt = if (ang % 1.0 == 0.0) "${ang.toInt()}°" else "${ang}°"
            val opts = listOf(fmt, "${(ang + 15).toInt()}°", "${abs(ang - 15).toInt()}°", "${(ang + 30).toInt()}°").distinct().take(4).shuffled(r)
            val safeOpts = if (opts.contains(fmt)) opts else listOf(fmt, "90°", "120°", "45°")
            SpeedQuestion("Clock angle at $h:${m.toString().padStart(2, '0')}?", safeOpts, safeOpts.indexOf(fmt), "Clock")
        }
        4 -> { // Binary <-> Decimal
            val d = r.nextInt(10, 63)
            val bin = d.toString(2)
            val opts = listOf(bin, (d + 1).toString(2), (d - 1).toString(2), (d xor 2).toString(2)).distinct().let {
                if (it.size == 4) it else listOf(bin, (d + 2).toString(2), (d + 3).toString(2), (d - 2).toString(2))
            }.shuffled(r)
            SpeedQuestion("Decimal $d in Binary?", opts, opts.indexOf(bin), "Binary")
        }
        else -> { // Ohm's Law V = I * R
            val i = r.nextInt(2, 12)
            val res = r.nextInt(3, 18)
            val v = i * res
            val opts = listOf("${v}V", "${v + i}V", "${v - res}V", "${v + 10}V").distinct().take(4).shuffled(r)
            val safe = if (opts.contains("${v}V")) opts else listOf("${v}V", "${v + 5}V", "${v + 10}V", "${(v - 5).coerceAtLeast(1)}V")
            SpeedQuestion("Ohm's Law: I=${i}A, R=${res}Ω → V = ?", safe, safe.indexOf("${v}V"), "Physics")
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CetSpeedAndQueueSection(
    hubStore: CetOfflineHubStore,
    bookmarkedIds: Set<String>,
    onShowMessage: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val queue by hubStore.queue.collectAsStateWithLifecycle()
    val goals by hubStore.goals.collectAsStateWithLifecycle()

    val syllabusTotal = CetCompleteSyllabusCatalog.modules.size.coerceAtLeast(1)
    val syllabusDone = CetCompleteSyllabusCatalog.modules.count { it.id in bookmarkedIds }
    val syllabusPct = (syllabusDone * 100) / syllabusTotal

    // Readiness estimate combining syllabus completion & last mock score
    val readinessPct = ((syllabusPct * 0.45) + (goals.lastMockScorePct * 0.55)).toInt().coerceIn(0, 100)
    val cutoffHint = when {
        readinessPct >= 70 -> "Strong safe zone (~210+/300 CET est.)"
        readinessPct >= 52 -> "Competitive zone — tighten weak topics (~165–205/300)"
        else -> "Building phase — aim for daily goal + 100Q mocks"
    }

    // 60-Second Speed Drill state
    var drillRunning by remember { mutableStateOf(false) }
    var timeLeft by remember { mutableIntStateOf(60) }
    var drillScore by remember { mutableIntStateOf(0) }
    var drillStep by remember { mutableIntStateOf(1) }
    var currentQ by remember { mutableStateOf(nextSpeedQuestion(1)) }
    val revealedCards = remember { mutableStateOf(setOf<String>()) }

    LaunchedEffect(drillRunning) {
        if (drillRunning) {
            while (timeLeft > 0 && drillRunning) {
                delay(1000L)
                timeLeft--
            }
            if (timeLeft <= 0 && drillRunning) {
                drillRunning = false
                hubStore.recordSpeedBest(drillScore)
                onShowMessage("Time's up! Speed Score: $drillScore")
            }
        }
    }

    val dueNow = remember(queue) {
        val now = System.currentTimeMillis()
        queue.filter { it.nextDueMillis <= now }
    }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier.fillMaxSize().widthIn(max = 780.dp),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Daily Study Goals & Readiness Predictor
            item {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Rounded.TrendingUp, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text("DAILY GOALS & READINESS PREDICTOR", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        }
                        Text("Readiness Estimate: $readinessPct%  •  $cutoffHint", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                        Text("Today: ${goals.todayQaDone} / ${goals.dailyQaGoal} Q&As  •  Syllabus: $syllabusDone/$syllabusTotal ($syllabusPct%)", style = MaterialTheme.typography.bodySmall)
                        LinearProgressIndicator(
                            progress = { (goals.todayQaDone.toFloat() / goals.dailyQaGoal.coerceAtLeast(1)).coerceIn(0f, 1f) },
                            modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp))
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("Daily Goal: ${goals.dailyQaGoal}", style = MaterialTheme.typography.labelMedium, modifier = Modifier.width(105.dp))
                            Slider(
                                value = goals.dailyQaGoal.toFloat(),
                                onValueChange = { hubStore.setDailyGoal((it / 10f).toInt() * 10) },
                                valueRange = 10f..300f,
                                modifier = Modifier.weight(1f)
                            )
                        }
                        if (goals.lastMockSummary.isNotBlank()) {
                            Text("Last Mock: ${goals.lastMockSummary}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onPrimaryContainer)
                        }
                    }
                }
            }

            // 60-Second Lightning Speed Drills
            item {
                Surface(
                    color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f),
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.35f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Icon(Icons.Rounded.Bolt, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary)
                                Text("60-Sec Speed Drill", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            }
                            Text("Best: ${goals.bestSpeedScore}", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.tertiary)
                        }
                        Text("Tables, Squares, %↔Fraction, Clock Angles, Binary/Hex & Ohm's Law.", style = MaterialTheme.typography.bodySmall)
                        if (!drillRunning) {
                            Button(
                                onClick = {
                                    drillScore = 0
                                    timeLeft = 60
                                    drillStep++
                                    currentQ = nextSpeedQuestion(drillStep)
                                    drillRunning = true
                                },
                                modifier = Modifier.fillMaxWidth().testTag("speed_drill_start_btn")
                            ) {
                                Icon(Icons.Rounded.Timer, contentDescription = null)
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Start 60-Second Blitz")
                            }
                        } else {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("⏱ ${timeLeft}s left", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text("Score: $drillScore  •  ${currentQ.tag}", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                            }
                            Text(currentQ.prompt, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                currentQ.options.forEachIndexed { idx, opt ->
                                    Button(
                                        onClick = {
                                            if (idx == currentQ.correctIndex) drillScore++
                                            drillStep++
                                            currentQ = nextSpeedQuestion(drillStep)
                                        },
                                        modifier = Modifier.widthIn(min = 120.dp)
                                    ) { Text(opt) }
                                }
                            }
                            OutlinedButton(onClick = {
                                drillRunning = false
                                hubStore.recordSpeedBest(drillScore)
                            }) { Text("Stop Drill") }
                        }
                    }
                }
            }

            // SM-2 Spaced-Repetition Daily Revision Queue
            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("SM-2 Revision Queue (${dueNow.size} due / ${queue.size} total)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                }
                Text("Mistakes from 6,000+ Q&A, RSSB Exams, and 150Q Mock auto-queue here (Day 1 → 3 → 7 → 21).", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }

            if (queue.isEmpty()) {
                item {
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            "Queue is clean! Attempt any question in 6,000+ Q&A, RSSB Exams, or 150Q Mock — wrong answers automatically appear here for spaced repetition.",
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                }
            } else {
                items(queue, key = { it.id }) { item ->
                    val isDue = item.nextDueMillis <= System.currentTimeMillis()
                    val isRevealed = item.id in revealedCards.value
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, if (isDue) MaterialTheme.colorScheme.primary.copy(alpha = 0.45f) else MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    "${item.sourceTag} • Interval: ${item.intervalDays}d • ${if (isDue) "DUE NOW" else "Scheduled"}",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isDue) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                IconButton(onClick = { hubStore.removeFromQueue(item.id) }) {
                                    Icon(Icons.Rounded.Delete, contentDescription = "Remove from queue", modifier = Modifier.size(18.dp))
                                }
                            }
                            Text(item.titleEn, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                            if (item.titleHi.isNotBlank() && item.titleHi != item.titleEn) {
                                Text(item.titleHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                            }
                            if (isRevealed) {
                                Surface(color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f), shape = RoundedCornerShape(10.dp), modifier = Modifier.fillMaxWidth()) {
                                    Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                        Text(item.answerEn, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                                        if (item.answerHi.isNotBlank() && item.answerHi != item.answerEn) {
                                            Text(item.answerHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                                        }
                                    }
                                }
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    OutlinedButton(onClick = {
                                        hubStore.reviewItem(item.id, remembered = false)
                                        revealedCards.value = revealedCards.value - item.id
                                    }, modifier = Modifier.weight(1f)) {
                                        Icon(Icons.Rounded.Replay, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("Forgot (1d)")
                                    }
                                    Button(onClick = {
                                        hubStore.reviewItem(item.id, remembered = true)
                                        revealedCards.value = revealedCards.value - item.id
                                    }, modifier = Modifier.weight(1f)) {
                                        Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("Got It!")
                                    }
                                }
                            } else {
                                OutlinedButton(onClick = { revealedCards.value = revealedCards.value + item.id }) {
                                    Text("Reveal Answer")
                                }
                            }
                        }
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
}
