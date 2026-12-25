package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.FastForward
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.ExamFactsCatalog
import com.example.ui.viewmodel.ToolsViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.concurrent.TimeUnit

private data class PlannedTask(
    val id: String,
    val dayOffset: Int,
    val phase: String, // "Learn", "D+1 Revise", "D+3 Drill"
    val topic: String,
    val module: String
)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun RevisionPlannerScreen(
    toolsVm: ToolsViewModel,
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    val examEvents by toolsVm.examEvents.collectAsStateWithLifecycle()
    val syllabusItems by toolsVm.syllabusItems.collectAsStateWithLifecycle()
    var shiftOffsetDays by remember { mutableIntStateOf(0) }
    var daysWindow by remember { mutableIntStateOf(14) }
    val checkedTaskIds = remember { mutableStateMapOf<String, Boolean>() }

    val nextExam = remember(examEvents) {
        examEvents.firstOrNull { it.eventDateMillis >= System.currentTimeMillis() - 86_400_000L }
    }
    val daysToExam = remember(nextExam) {
        nextExam?.let {
            TimeUnit.MILLISECONDS.toDays(it.eventDateMillis - System.currentTimeMillis()).toInt().coerceAtLeast(1)
        }
    }

    val pendingTopics = remember(syllabusItems) {
        val fromSyllabus = syllabusItems.filter { !it.isCompleted }.map { it.topicName to it.moduleName }
        if (fromSyllabus.isNotEmpty()) fromSyllabus
        else ExamFactsCatalog.allTopics.take(12).map { it.topic to it.subject }
    }

    val tasks = remember(pendingTopics, daysWindow, shiftOffsetDays) {
        val maxSpan = daysWindow.coerceIn(7, 30)
        val out = mutableListOf<PlannedTask>()
        pendingTopics.take(12).forEachIndexed { idx, (topic, mod) ->
            val learnDay = (idx % maxSpan) + shiftOffsetDays
            out.add(PlannedTask("learn_$idx", learnDay, "Learn", topic, mod))
            if (learnDay + 1 < maxSpan + shiftOffsetDays) {
                out.add(PlannedTask("rev1_$idx", learnDay + 1, "D+1 Revise", topic, mod))
            }
            if (learnDay + 3 < maxSpan + shiftOffsetDays) {
                out.add(PlannedTask("rev3_$idx", learnDay + 3, "D+3 Drill", topic, mod))
            }
        }
        out.sortedWith(compareBy({ it.dayOffset }, { it.phase }))
    }

    val grouped = remember(tasks) { tasks.groupBy { it.dayOffset } }
    val dateFmt = remember { SimpleDateFormat("EEE, dd MMM", Locale.US) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Smart Revision Planner") },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("planner_back")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Default.CalendarMonth, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text(
                                nextExam?.let { "${it.examName} (${daysToExam}d left)" } ?: "Default 14-Day Spaced Plan",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Text(
                            if (syllabusItems.any { !it.isCompleted }) "Built from ${syllabusItems.count { !it.isCompleted }} pending syllabus topics using Learn → D+1 Revise → D+3 Drill."
                            else "Showing curated high-yield exam topics. Add your own in Syllabus Tracker to personalize automatically.",
                            style = MaterialTheme.typography.bodySmall
                        )
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf(7, 14, 21, 30).forEach { w ->
                                FilterChip(
                                    selected = daysWindow == w,
                                    onClick = { daysWindow = w },
                                    label = { Text("${w}d plan") },
                                    modifier = Modifier.minimumInteractiveComponentSize()
                                )
                            }
                        }
                        Button(
                            onClick = { shiftOffsetDays += 1 },
                            modifier = Modifier.testTag("planner_shift_missed")
                        ) {
                            Icon(Icons.Default.FastForward, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Shift Missed Forward (+1 Day)")
                        }
                    }
                }
            }

            items(grouped.keys.toList(), key = { it }) { dayOffset ->
                val dayCal = Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, dayOffset) }
                val dayLabel = if (dayOffset == 0) "Today — ${dateFmt.format(dayCal.time)}" else dateFmt.format(dayCal.time)
                val dayTasks = grouped[dayOffset].orEmpty()

                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(dayLabel, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        dayTasks.forEach { t ->
                            val done = checkedTaskIds[t.id] == true
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Checkbox(
                                    checked = done,
                                    onCheckedChange = { checkedTaskIds[t.id] = it }
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text("[${t.phase}] ${t.topic}", style = MaterialTheme.typography.bodyMedium, fontWeight = if (done) FontWeight.Normal else FontWeight.Medium)
                                    Text(t.module, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
