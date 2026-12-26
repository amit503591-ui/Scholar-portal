package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ExitToApp
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.GroupAdd
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import android.content.Intent
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.local.FlashcardEntity
import com.example.data.local.QuizAttemptEntity
import com.example.data.local.StudyActivityEntity
import com.example.data.model.SubjectAccuracyStat
import com.example.data.model.computeStreakDays
import com.example.ui.viewmodel.ToolStatus
import com.example.ui.viewmodel.ToolsViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

@Composable
fun AnalyticsScreen(
    studyActivity: List<StudyActivityEntity>,
    quizAttempts: List<QuizAttemptEntity>,
    allCards: List<FlashcardEntity>,
    onDrillTopic: (String) -> Unit,
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    val streakDays = remember(studyActivity) {
        computeStreakDays(studyActivity.map { it.dateKey })
    }
    val now = System.currentTimeMillis()
    val dueCards = remember(allCards) { allCards.count { it.dueAtMillis <= now } }
    val masteredCards = remember(allCards) { allCards.count { it.isMastered } }
    val totalReviews = remember(studyActivity) { studyActivity.sumOf { it.reviewCount } }

    val subjectStats = remember(quizAttempts) {
        quizAttempts.groupBy { it.subject.ifBlank { "General" } }.map { (subj, list) ->
            val totalCorrect = list.sumOf { it.correctCount }
            val totalAttempted = list.sumOf { it.correctCount + it.wrongCount }
            val acc = if (totalAttempted > 0) (totalCorrect * 100) / totalAttempted else 0
            val avgNet = if (list.isNotEmpty()) list.map { it.netScore }.average().toFloat() else 0f
            SubjectAccuracyStat(subj, list.size, acc, avgNet)
        }.sortedBy { it.accuracyPct }
    }

    val last14Days = remember(studyActivity) {
        val map = studyActivity.associateBy { it.dateKey }
        val fmt = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        val dayLabel = SimpleDateFormat("d", Locale.US)
        (13 downTo 0).map { offset ->
            val cal = Calendar.getInstance()
            cal.add(Calendar.DAY_OF_YEAR, -offset)
            val key = fmt.format(cal.time)
            val entry = map[key]
            val load = (entry?.reviewCount ?: 0) + (entry?.quizCount ?: 0) * 3 + (entry?.essayCount ?: 0) * 3
            Triple(dayLabel.format(cal.time), key, load)
        }
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.testTag("analytics_back_button")
                ) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                }
                Column {
                    Text("Streak & Weak Topics", style = MaterialTheme.typography.titleLarge)
                    Text(
                        "Daily momentum and accuracy heatmap",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Hero streak card
            Surface(
                color = MaterialTheme.colorScheme.primaryContainer,
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            "$streakDays Day Streak",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "$totalReviews card & topic reviews logged",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                        )
                    }
                    val weeklyReviews = last14Days.takeLast(7).sumOf { it.third }
                    val shareCtx = androidx.compose.ui.platform.LocalContext.current
                    Column(horizontalAlignment = Alignment.End, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Surface(
                            color = MaterialTheme.colorScheme.secondary,
                            shape = CircleShape,
                            modifier = Modifier.size(48.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    Icons.Rounded.LocalFireDepartment,
                                    contentDescription = "Study streak",
                                    tint = MaterialTheme.colorScheme.onSecondary,
                                    modifier = Modifier.size(26.dp)
                                )
                            }
                        }
                        androidx.compose.material3.OutlinedButton(
                            onClick = {
                                val summary = "ScholarDesk Weekly Digest\n" +
                                    "• Streak: $streakDays days\n" +
                                    "• 7-day study load: $weeklyReviews points\n" +
                                    "• Mastered cards: $masteredCards (${dueCards} due)\n" +
                                    "• Mock attempts: ${quizAttempts.size}"
                                val intent = android.content.Intent(android.content.Intent.ACTION_SEND).apply {
                                    type = "text/plain"
                                    putExtra(android.content.Intent.EXTRA_TEXT, summary)
                                }
                                shareCtx.startActivity(android.content.Intent.createChooser(intent, "Share Weekly Digest"))
                            }
                        ) { Text("Share Digest") }
                    }
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                AnalyticsMiniStat("Due Now", "$dueCards", "SM-2 cards", Modifier.weight(1f))
                AnalyticsMiniStat("Mastered", "$masteredCards", "of ${allCards.size}", Modifier.weight(1f))
                AnalyticsMiniStat("Mock Tests", "${quizAttempts.size}", "recorded", Modifier.weight(1f))
            }

            // 14-day activity dots
            Surface(
                color = MaterialTheme.colorScheme.surfaceContainerLowest,
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Last 14 Days Activity", style = MaterialTheme.typography.titleMedium)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        last14Days.forEach { (label, _, load) ->
                            val color = when {
                                load >= 8 -> MaterialTheme.colorScheme.primary
                                load >= 3 -> MaterialTheme.colorScheme.primary.copy(alpha = 0.55f)
                                load > 0 -> MaterialTheme.colorScheme.primaryContainer
                                else -> MaterialTheme.colorScheme.surfaceContainerHigh
                            }
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(18.dp)
                                        .clip(RoundedCornerShape(5.dp))
                                        .background(color)
                                )
                                Text(
                                    label,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            // Weak-Topic Heatmap
            Text("Weak-Topic Accuracy Heatmap", style = MaterialTheme.typography.titleMedium)
            if (subjectStats.isEmpty()) {
                Surface(
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        "Complete a practice quiz or timed mock test to unlock subject-wise accuracy and weak-topic drills.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(18.dp)
                    )
                }
            } else {
                subjectStats.forEach { stat ->
                    val badgeBg = when {
                        stat.accuracyPct >= 80 -> MaterialTheme.colorScheme.tertiaryContainer
                        stat.accuracyPct >= 60 -> MaterialTheme.colorScheme.primaryContainer
                        else -> MaterialTheme.colorScheme.errorContainer
                    }
                    val badgeFg = when {
                        stat.accuracyPct >= 80 -> MaterialTheme.colorScheme.onTertiaryContainer
                        stat.accuracyPct >= 60 -> MaterialTheme.colorScheme.onPrimaryContainer
                        else -> MaterialTheme.colorScheme.onErrorContainer
                    }
                    val tier = when {
                        stat.accuracyPct >= 80 -> "Strong"
                        stat.accuracyPct >= 60 -> "Improving"
                        else -> "Focus First"
                    }
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerLowest,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(stat.subject, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                                    Text(
                                        "${stat.attempts} attempt(s) • Avg Net ${"%.2f".format(stat.avgNetScore)}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Surface(color = badgeBg, shape = CircleShape) {
                                    Text(
                                        "$tier • ${stat.accuracyPct}%",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = badgeFg,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                            }
                            LinearProgressIndicator(
                                progress = { stat.accuracyPct.coerceIn(0, 100) / 100f },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(7.dp)
                                    .clip(CircleShape),
                                color = badgeFg,
                                trackColor = MaterialTheme.colorScheme.surfaceContainerHigh
                            )
                            TextButton(
                                onClick = { onDrillTopic("Help me strengthen weak concepts in ${stat.subject} with key points and 3 practice questions.") }
                            ) {
                                Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Drill ${stat.subject} with AI Tutor")
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun AnalyticsMiniStat(label: String, value: String, sub: String, modifier: Modifier = Modifier) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = modifier
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(value, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text(sub, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun StudyGroupsScreen(
    isSignedIn: Boolean,
    toolsViewModel: ToolsViewModel,
    onOpenSignIn: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    val groups by toolsViewModel.myStudyGroups.collectAsStateWithLifecycle()
    val selectedGroupId by toolsViewModel.selectedGroupId.collectAsStateWithLifecycle()
    val sharedDecks by toolsViewModel.sharedDecks.collectAsStateWithLifecycle()
    val localDecks by toolsViewModel.decksForSharing.collectAsStateWithLifecycle()
    val allCards by toolsViewModel.allCardsForSharing.collectAsStateWithLifecycle()
    val status by toolsViewModel.status.collectAsStateWithLifecycle()

    val context = LocalContext.current
    var showCreateDialog by remember { mutableStateOf(false) }
    var showJoinDialog by remember { mutableStateOf(false) }
    var showSharePicker by remember { mutableStateOf(false) }
    var showOfflineSharePicker by remember { mutableStateOf(false) }
    var showImportCodeDialog by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.testTag("groups_back_button")
                ) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                }
                Column {
                    Text("Study Groups & Shared Decks", style = MaterialTheme.typography.titleLarge)
                    Text(
                        "Offline share codes work free with no API key or sign-in",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Surface(
                color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f),
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Rounded.Share, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary)
                        Text("Zero-Cloud Deck Sharing", style = MaterialTheme.typography.titleMedium)
                    }
                    Text(
                        "Share flashcard decks directly via WhatsApp, Telegram, SMS, or Email using offline share codes. No Firebase, server, API key, or login required.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                        Button(
                            onClick = { showOfflineSharePicker = true },
                            enabled = localDecks.isNotEmpty(),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("offline_share_deck_button")
                        ) {
                            Icon(Icons.Rounded.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Share Deck")
                        }
                        OutlinedButton(
                            onClick = { showImportCodeDialog = true },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("offline_import_deck_button")
                        ) {
                            Icon(Icons.Rounded.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Import Code")
                        }
                    }
                }
            }

            if (!isSignedIn) {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                    shape = RoundedCornerShape(22.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(22.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(
                            Icons.Rounded.CloudDone,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(40.dp)
                        )
                        Text("Optional Google Sign-In", style = MaterialTheme.typography.titleLarge)
                        Text(
                            "Sign-in is never required for offline study or AI tools. Sign in only when you want to create or join shared Study Groups and sync bookmarks across devices.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Button(
                            onClick = onOpenSignIn,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("groups_sign_in_button")
                        ) {
                            Text("Sign in with Google")
                        }
                    }
                }
            } else {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    Button(
                        onClick = { showCreateDialog = true },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("create_group_button")
                    ) {
                        Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Create Group")
                    }
                    OutlinedButton(
                        onClick = { showJoinDialog = true },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("join_group_button")
                    ) {
                        Icon(Icons.Rounded.GroupAdd, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Join Code")
                    }
                }

                if (status is ToolStatus.Error) {
                    Surface(
                        color = MaterialTheme.colorScheme.errorContainer,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            (status as ToolStatus.Error).message,
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                }

                if (groups.isEmpty()) {
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(22.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Rounded.Groups, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(36.dp))
                            Text("No Study Groups Yet", style = MaterialTheme.typography.titleMedium)
                            Text(
                                "Create a group to get a shareable code, or enter a classmate's code to join.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                } else {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        groups.forEach { grp ->
                            FilterChip(
                                selected = grp.joinCode == selectedGroupId,
                                onClick = { toolsViewModel.selectGroup(grp.joinCode) },
                                label = { Text("${grp.name} (${grp.joinCode})") }
                            )
                        }
                    }

                    val activeGroup = groups.firstOrNull { it.joinCode == selectedGroupId } ?: groups.first()
                    if (selectedGroupId == null) {
                        toolsViewModel.selectGroup(activeGroup.joinCode)
                    }

                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerLowest,
                        shape = RoundedCornerShape(18.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(activeGroup.name, style = MaterialTheme.typography.titleMedium)
                                    Text(
                                        "Join Code: ${activeGroup.joinCode} • ${activeGroup.memberIds.size} member(s)",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                IconButton(onClick = { toolsViewModel.leaveStudyGroup(activeGroup.joinCode) }) {
                                    Icon(Icons.AutoMirrored.Rounded.ExitToApp, contentDescription = "Leave group")
                                }
                            }
                            OutlinedButton(
                                onClick = { showSharePicker = true },
                                enabled = localDecks.isNotEmpty(),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth().height(48.dp)
                            ) {
                                Icon(Icons.Rounded.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Share One of My Flashcard Decks")
                            }
                        }
                    }

                    Text("Shared Decks in ${activeGroup.name}", style = MaterialTheme.typography.titleMedium)
                    if (sharedDecks.isEmpty()) {
                        Text(
                            "No decks shared here yet. Tap above to share your first deck with the group.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    } else {
                        sharedDecks.forEach { deck ->
                            Surface(
                                color = MaterialTheme.colorScheme.surfaceContainerLow,
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                        Text(deck.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                                        Text(
                                            "${deck.subject} • ${deck.cards.size} cards • by ${deck.authorName.ifBlank { "Member" }}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    Row {
                                        IconButton(onClick = { toolsViewModel.importSharedDeckOffline(deck) }) {
                                            Icon(Icons.Rounded.Download, contentDescription = "Import offline", tint = MaterialTheme.colorScheme.primary)
                                        }
                                        IconButton(onClick = { toolsViewModel.deleteSharedDeck(activeGroup.joinCode, deck.id) }) {
                                            Icon(Icons.Rounded.DeleteOutline, contentDescription = "Remove shared deck")
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }

    if (showCreateDialog) {
        var name by remember { mutableStateOf("") }
        var code by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { showCreateDialog = false },
            title = { Text("Create Study Group") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Group Name") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = code, onValueChange = { code = it.uppercase() }, label = { Text("Invite Code (e.g., UPSC2027)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                }
            },
            confirmButton = {
                Button(
                    onClick = { toolsViewModel.createStudyGroup(name, code); showCreateDialog = false },
                    enabled = name.isNotBlank() && code.trim().length >= 3
                ) { Text("Create") }
            },
            dismissButton = { TextButton(onClick = { showCreateDialog = false }) { Text("Cancel") } }
        )
    }

    if (showJoinDialog) {
        var code by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { showJoinDialog = false },
            title = { Text("Join Study Group") },
            text = {
                OutlinedTextField(value = code, onValueChange = { code = it.uppercase() }, label = { Text("Enter Join Code") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            },
            confirmButton = {
                Button(
                    onClick = { toolsViewModel.joinStudyGroup(code); showJoinDialog = false },
                    enabled = code.trim().length >= 3
                ) { Text("Join") }
            },
            dismissButton = { TextButton(onClick = { showJoinDialog = false }) { Text("Cancel") } }
        )
    }

    if (showSharePicker) {
        AlertDialog(
            onDismissRequest = { showSharePicker = false },
            title = { Text("Pick a Deck to Share") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    localDecks.forEach { deck ->
                        val count = allCards.count { it.deckId == deck.id }
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .clickable {
                                    toolsViewModel.shareDeckToSelectedGroup(
                                        deck,
                                        allCards.filter { it.deckId == deck.id }
                                    )
                                    showSharePicker = false
                                }
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(deck.title, style = MaterialTheme.typography.titleSmall)
                                Text("${deck.subject} • $count cards", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            },
            confirmButton = {},
            dismissButton = { TextButton(onClick = { showSharePicker = false }) { Text("Close") } }
        )
    }

    if (showOfflineSharePicker) {
        AlertDialog(
            onDismissRequest = { showOfflineSharePicker = false },
            title = { Text("Share Deck via Code") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    localDecks.forEach { deck ->
                        val cards = allCards.filter { it.deckId == deck.id }
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .clickable {
                                    val code = toolsViewModel.buildOfflineDeckShareCode(deck, cards)
                                    val sendIntent = Intent(Intent.ACTION_SEND).apply {
                                        type = "text/plain"
                                        putExtra(Intent.EXTRA_SUBJECT, "ScholarDesk Deck: ${deck.title}")
                                        putExtra(
                                            Intent.EXTRA_TEXT,
                                            "Import '${deck.title}' (${cards.size} cards) in ScholarDesk → Study Groups → Import Code:\n\n$code"
                                        )
                                    }
                                    context.startActivity(Intent.createChooser(sendIntent, "Share Flashcard Deck"))
                                    showOfflineSharePicker = false
                                }
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(deck.title, style = MaterialTheme.typography.titleSmall)
                                Text(
                                    "${deck.subject} • ${cards.size} cards • Zero cloud required",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            },
            confirmButton = {},
            dismissButton = { TextButton(onClick = { showOfflineSharePicker = false }) { Text("Close") } }
        )
    }

    if (showImportCodeDialog) {
        var rawCode by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { showImportCodeDialog = false },
            title = { Text("Import Offline Deck Code") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        "Paste a SCHOLARDESK_DECK:... code or exported deck JSON from a classmate.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    OutlinedTextField(
                        value = rawCode,
                        onValueChange = { rawCode = it },
                        label = { Text("Share code or JSON") },
                        minLines = 3,
                        maxLines = 6,
                        modifier = Modifier.fillMaxWidth().testTag("offline_import_code_input")
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        toolsViewModel.importOfflineDeckShareCode(rawCode)
                        showImportCodeDialog = false
                    },
                    enabled = rawCode.isNotBlank(),
                    modifier = Modifier.testTag("offline_import_confirm_button")
                ) { Text("Import") }
            },
            dismissButton = { TextButton(onClick = { showImportCodeDialog = false }) { Text("Cancel") } }
        )
    }
}
