package com.example.ui.screens

import android.Manifest
import android.app.DatePickerDialog
import android.os.Build
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.NotificationsOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.local.ExamEventEntity
import com.example.data.model.EXAM_EVENT_TYPES
import com.example.ui.viewmodel.ToolsViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ExamCalendarScreen(
    viewModel: ToolsViewModel,
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val events by viewModel.examEvents.collectAsStateWithLifecycle()

    var editingEvent by remember { mutableStateOf<ExamEventEntity?>(null) }
    var showDialog by remember { mutableStateOf(false) }
    var prefillDateIso by remember { mutableStateOf<String?>(null) }
    var selectedDateKey by remember { mutableStateOf<String?>(null) }

    var shownMonthOffset by remember { mutableIntStateOf(0) }
    val monthCal = remember(shownMonthOffset) {
        Calendar.getInstance().apply {
            set(Calendar.DAY_OF_MONTH, 1)
            add(Calendar.MONTH, shownMonthOffset)
        }
    }
    val dayFmt = remember { SimpleDateFormat("yyyy-MM-dd", Locale.US) }
    val displayFmt = remember { SimpleDateFormat("MMM d, yyyy", Locale.getDefault()) }
    val monthTitleFmt = remember { SimpleDateFormat("MMMM yyyy", Locale.getDefault()) }

    val eventsByDay = remember(events) {
        events.groupBy { dayFmt.format(Date(it.eventDateMillis)) }
    }
    val visibleEvents = remember(events, selectedDateKey) {
        if (selectedDateKey == null) events
        else eventsByDay[selectedDateKey].orEmpty()
    }

    val notifPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (!granted) {
            onShowMessage("Notification permission denied — events stay saved inside Exam Calendar.")
        }
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(modifier = Modifier.fillMaxSize().widthIn(max = 760.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("calendar_back_btn")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                    Column {
                        Text("Exam & Form Calendar", style = MaterialTheme.typography.titleLarge)
                        Text(
                            "Auto-alerts 1 day before each date",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Button(
                    onClick = {
                        editingEvent = null
                        prefillDateIso = selectedDateKey ?: dayFmt.format(Date(System.currentTimeMillis() + 7 * 86_400_000L))
                        showDialog = true
                    },
                    modifier = Modifier.padding(end = 12.dp).testTag("add_exam_event_button")
                ) {
                    Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Add")
                }
            }

            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Interactive Monthly Calendar Grid
                item {
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        shape = RoundedCornerShape(18.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                IconButton(onClick = { shownMonthOffset-- }) {
                                    Icon(Icons.AutoMirrored.Rounded.KeyboardArrowLeft, contentDescription = "Previous month")
                                }
                                Text(
                                    monthTitleFmt.format(monthCal.time),
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                IconButton(onClick = { shownMonthOffset++ }) {
                                    Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, contentDescription = "Next month")
                                }
                            }

                            val dayHeaders = listOf("Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat")
                            Row(modifier = Modifier.fillMaxWidth()) {
                                dayHeaders.forEach { h ->
                                    Text(
                                        h,
                                        textAlign = TextAlign.Center,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }

                            val firstDow = monthCal.get(Calendar.DAY_OF_WEEK) - 1
                            val daysInMonth = monthCal.getActualMaximum(Calendar.DAY_OF_MONTH)
                            val totalCells = firstDow + daysInMonth
                            val rows = (totalCells + 6) / 7
                            val todayKey = dayFmt.format(Date())

                            for (r in 0 until rows) {
                                Row(modifier = Modifier.fillMaxWidth()) {
                                    for (c in 0..6) {
                                        val cell = r * 7 + c
                                        val dayNum = cell - firstDow + 1
                                        if (dayNum in 1..daysInMonth) {
                                            val dc = (monthCal.clone() as Calendar).apply { set(Calendar.DAY_OF_MONTH, dayNum) }
                                            val key = dayFmt.format(dc.time)
                                            val hasEvent = !eventsByDay[key].isNullOrEmpty()
                                            val isSelected = selectedDateKey == key
                                            val isToday = todayKey == key
                                            Column(
                                                horizontalAlignment = Alignment.CenterHorizontally,
                                                verticalArrangement = Arrangement.Center,
                                                modifier = Modifier
                                                    .weight(1f)
                                                    .aspectRatio(1f)
                                                    .padding(2.dp)
                                                    .clip(CircleShape)
                                                    .background(
                                                        when {
                                                            isSelected -> MaterialTheme.colorScheme.primary
                                                            isToday -> MaterialTheme.colorScheme.primaryContainer
                                                            else -> Color.Transparent
                                                        }
                                                    )
                                                    .clickable {
                                                        selectedDateKey = if (isSelected) null else key
                                                    }
                                            ) {
                                                Text(
                                                    "$dayNum",
                                                    style = MaterialTheme.typography.labelMedium,
                                                    fontWeight = if (hasEvent || isToday) FontWeight.Bold else FontWeight.Normal,
                                                    color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                                                )
                                                if (hasEvent) {
                                                    Box(
                                                        modifier = Modifier
                                                            .size(5.dp)
                                                            .clip(CircleShape)
                                                            .background(
                                                                if (isSelected) MaterialTheme.colorScheme.onPrimary
                                                                else MaterialTheme.colorScheme.tertiary
                                                            )
                                                    )
                                                }
                                            }
                                        } else {
                                            Spacer(modifier = Modifier.weight(1f))
                                        }
                                    }
                                }
                            }

                            if (selectedDateKey != null) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        "Filtered: $selectedDateKey",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    TextButton(onClick = { selectedDateKey = null }) { Text("Show All") }
                                }
                            }
                        }
                    }
                }

                if (visibleEvents.isEmpty()) {
                    item {
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            shape = RoundedCornerShape(18.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(Icons.Rounded.CalendarMonth, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(36.dp))
                                Text(
                                    if (selectedDateKey == null) "No upcoming exam dates yet" else "No events on $selectedDateKey",
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Text(
                                    "Add form deadlines, admit cards, and exam dates. ScholarDesk schedules an automatic notification 1 day before each date.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                } else {
                    items(visibleEvents, key = { it.id }) { event ->
                        val daysLeft = ((event.eventDateMillis - System.currentTimeMillis()) / 86_400_000L).toInt()
                        val badgeText = when {
                            daysLeft < 0 -> "Past"
                            daysLeft == 0 -> "Today"
                            daysLeft == 1 -> "Tomorrow"
                            else -> "In $daysLeft days"
                        }
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceContainerLowest,
                            shape = RoundedCornerShape(18.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Surface(
                                            color = if (daysLeft in 0..7) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.primaryContainer,
                                            shape = RoundedCornerShape(6.dp)
                                        ) {
                                            Text(
                                                event.eventType,
                                                style = MaterialTheme.typography.labelSmall,
                                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                            )
                                        }
                                        Text(badgeText, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                                        if (event.reminderEnabled) {
                                            Text("• 1d alert ON", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.tertiary)
                                        }
                                    }
                                    Text(event.examName, style = MaterialTheme.typography.titleMedium)
                                    Text(displayFmt.format(Date(event.eventDateMillis)), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    if (event.notes.isNotBlank()) {
                                        Text(event.notes, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }
                                IconButton(
                                    onClick = {
                                        editingEvent = event
                                        prefillDateIso = dayFmt.format(Date(event.eventDateMillis))
                                        showDialog = true
                                    }
                                ) {
                                    Icon(Icons.Rounded.Edit, contentDescription = "Edit event")
                                }
                                IconButton(
                                    onClick = {
                                        if (!event.reminderEnabled && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                            notifPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                                        }
                                        viewModel.updateExamEvent(
                                            context = context,
                                            eventId = event.id,
                                            jobId = event.jobId,
                                            examName = event.examName,
                                            eventType = event.eventType,
                                            eventDateMillis = event.eventDateMillis,
                                            notes = event.notes,
                                            enableReminder = !event.reminderEnabled
                                        )
                                    }
                                ) {
                                    Icon(
                                        if (event.reminderEnabled) Icons.Rounded.NotificationsActive else Icons.Rounded.NotificationsOff,
                                        contentDescription = "Toggle 1-day-before reminder",
                                        tint = if (event.reminderEnabled) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.outline
                                    )
                                }
                                IconButton(onClick = { viewModel.deleteExamEvent(context, event.id) }) {
                                    Icon(Icons.Rounded.DeleteOutline, contentDescription = "Delete event")
                                }
                            }
                        }
                    }
                }
                item { Spacer(modifier = Modifier.height(20.dp)) }
            }
        }
    }

    if (showDialog) {
        val current = editingEvent
        var examName by remember(current) { mutableStateOf(current?.examName.orEmpty()) }
        var eventType by remember(current) { mutableStateOf(current?.eventType ?: "Exam Date") }
        var dateInput by remember(current, prefillDateIso) {
            mutableStateOf(
                prefillDateIso ?: dayFmt.format(Date(System.currentTimeMillis() + 7 * 86_400_000L))
            )
        }
        var notes by remember(current) { mutableStateOf(current?.notes.orEmpty()) }
        var remind by remember(current) { mutableStateOf(current?.reminderEnabled ?: true) }

        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text(if (current == null) "Add Exam / Form Date" else "Edit Exam / Form Date") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = examName,
                        onValueChange = { examName = it },
                        label = { Text("Exam Name (e.g. SSC CGL Tier I)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        EXAM_EVENT_TYPES.forEach { t ->
                            FilterChip(
                                selected = eventType == t,
                                onClick = { eventType = t },
                                label = { Text(t, style = MaterialTheme.typography.labelSmall) }
                            )
                        }
                    }
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = dateInput,
                            onValueChange = { dateInput = it },
                            label = { Text("Date (YYYY-MM-DD)") },
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                        OutlinedButton(onClick = {
                            val cal = Calendar.getInstance()
                            runCatching { dayFmt.parse(dateInput.trim())?.let { cal.time = it } }
                            DatePickerDialog(
                                context,
                                { _, y, m, d ->
                                    dateInput = String.format(Locale.US, "%04d-%02d-%02d", y, m + 1, d)
                                },
                                cal.get(Calendar.YEAR),
                                cal.get(Calendar.MONTH),
                                cal.get(Calendar.DAY_OF_MONTH)
                            ).show()
                        }) { Text("Pick") }
                    }
                    OutlinedTextField(
                        value = notes,
                        onValueChange = { notes = it },
                        label = { Text("Notes / Official Portal (optional)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Notify 1 day before (9:00 AM)", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold)
                            Text("Works offline with local alarm", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Switch(
                            checked = remind,
                            onCheckedChange = { checked ->
                                remind = checked
                                if (checked && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                    notifPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                                }
                            }
                        )
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val parsedCal = Calendar.getInstance()
                        val parsed = runCatching { dayFmt.parse(dateInput.trim()) }.getOrNull()
                        if (parsed != null) {
                            parsedCal.time = parsed
                            parsedCal.set(Calendar.HOUR_OF_DAY, 9)
                            parsedCal.set(Calendar.MINUTE, 0)
                            parsedCal.set(Calendar.SECOND, 0)
                        } else {
                            parsedCal.add(Calendar.DAY_OF_YEAR, 7)
                        }
                        if (remind && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                            notifPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                        }
                        if (current == null) {
                            viewModel.addExamEvent(context, "", examName, eventType, parsedCal.timeInMillis, notes, remind)
                        } else {
                            viewModel.updateExamEvent(context, current.id, current.jobId, examName, eventType, parsedCal.timeInMillis, notes, remind)
                        }
                        showDialog = false
                    },
                    enabled = examName.isNotBlank()
                ) { Text(if (current == null) "Save" else "Update") }
            },
            dismissButton = { TextButton(onClick = { showDialog = false }) { Text("Cancel") } }
        )
    }
}
