package com.example.ui.screens

import android.Manifest
import android.os.Build
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.ReminderScheduler
import com.example.core.ScholarPlusStore

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RevisionRemindersScreen(
    plusStore: ScholarPlusStore,
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val settings by plusStore.reminders.collectAsStateWithLifecycle()

    val notifPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (!granted) {
            onShowMessage("Notification permission denied. Enable in Android Settings to receive alerts.")
        }
    }

    val ensurePermissionAndSchedule: (Boolean, Boolean, Boolean) -> Unit = { morning, evening, quiet ->
        if ((morning || evening) && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            notifPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
        val next = settings.copy(morningEnabled = morning, eveningEnabled = evening, quietHoursEnabled = quiet)
        plusStore.saveReminders(next)
        ReminderScheduler.scheduleDailyRoutine(context, next.morningEnabled, next.eveningEnabled, next.morningHour, next.eveningHour)
        onShowMessage("Daily revision reminders updated")
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Revision Reminders", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("Morning Digest • Evening Wrong-Answer Recap", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("reminders_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(14.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f))
            ) {
                Row(modifier = Modifier.fillMaxWidth().padding(14.dp), horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.NotificationsActive, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Column {
                        Text("Gentle Offline Notifications", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text("Uses battery-friendly daily scheduling with quiet hours protection.", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }

            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLowest,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Morning Brief (7:00 AM)", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text("Daily News + 5 Bilingual Vocab words", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Switch(
                            checked = settings.morningEnabled,
                            onCheckedChange = { ensurePermissionAndSchedule(it, settings.eveningEnabled, settings.quietHoursEnabled) },
                            modifier = Modifier.testTag("reminder_morning_switch")
                        )
                    }
                    HorizontalDivider()
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Evening Recap (9:00 PM)", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text("Wrong-Answer Re-Test + streak check", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Switch(
                            checked = settings.eveningEnabled,
                            onCheckedChange = { ensurePermissionAndSchedule(settings.morningEnabled, it, settings.quietHoursEnabled) },
                            modifier = Modifier.testTag("reminder_evening_switch")
                        )
                    }
                    HorizontalDivider()
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Quiet Hours (10 PM – 6 AM)", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text("Suppress study alerts overnight", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Switch(
                            checked = settings.quietHoursEnabled,
                            onCheckedChange = { ensurePermissionAndSchedule(settings.morningEnabled, settings.eveningEnabled, it) }
                        )
                    }
                }
            }
        }
    }
}
