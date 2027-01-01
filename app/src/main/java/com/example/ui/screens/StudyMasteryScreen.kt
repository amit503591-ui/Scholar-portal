package com.example.ui.screens

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.ScholarFeatureStore
import com.example.data.RssbCetGrad2026Catalog
import com.example.data.SmartRevisionCatalogs
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.withContext
import kotlin.random.Random

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudyMasteryScreen(
    featureStore: ScholarFeatureStore,
    onOpenCetGrad2026: () -> Unit,
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler { onBack() }
    var activeTab by remember { mutableIntStateOf(0) } // 0 = Pomodoro, 1 = Heatmap, 2 = Target Planner, 3 = PGDCA/BLIS Labs

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Focus, Mastery & Labs", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("Pomodoro • Heatmap • Targets • Practicals", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("study_mastery_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            PrimaryTabRow(selectedTabIndex = activeTab) {
                Tab(selected = activeTab == 0, onClick = { activeTab = 0 }, text = { Text("Focus") }, modifier = Modifier.testTag("mastery_tab_pomodoro"))
                Tab(selected = activeTab == 1, onClick = { activeTab = 1 }, text = { Text("Heatmap") }, modifier = Modifier.testTag("mastery_tab_heatmap"))
                Tab(selected = activeTab == 2, onClick = { activeTab = 2 }, text = { Text("Targets") }, modifier = Modifier.testTag("mastery_tab_targets"))
                Tab(selected = activeTab == 3, onClick = { activeTab = 3 }, text = { Text("Labs") }, modifier = Modifier.testTag("mastery_tab_labs"))
            }
            when (activeTab) {
                0 -> PomodoroAmbientTab(featureStore, onShowMessage)
                1 -> SyllabusHeatmapTab(featureStore, onOpenCetGrad2026)
                2 -> TargetScorePlannerTab(featureStore)
                3 -> PracticalLabsTab(onShowMessage)
            }
        }
    }
}

@Composable
private fun PomodoroAmbientTab(
    featureStore: ScholarFeatureStore,
    onShowMessage: (String) -> Unit
) {
    val minutesToday by featureStore.focusMinutesToday.collectAsStateWithLifecycle()
    val sessionsToday by featureStore.focusSessionsToday.collectAsStateWithLifecycle()

    var presetMin by remember { mutableIntStateOf(25) }
    var remainingSec by remember { mutableIntStateOf(25 * 60) }
    var running by remember { mutableStateOf(false) }
    var soundEnabled by remember { mutableStateOf(false) }

    LaunchedEffect(running) {
        if (!running) return@LaunchedEffect
        while (running && remainingSec > 0) {
            delay(1000L)
            remainingSec--
        }
        if (remainingSec <= 0 && running) {
            running = false
            soundEnabled = false
            featureStore.logFocusSession(presetMin)
            onShowMessage("Focus session complete! +$presetMin mins logged.")
            remainingSec = presetMin * 60
        }
    }

    // Safe offline synthesized gentle brown-noise ambient loop (zero MP3 bloat, safely guarded on JVM/Robolectric)
    LaunchedEffect(soundEnabled, running) {
        if (!soundEnabled || !running) return@LaunchedEffect
        withContext(Dispatchers.IO) {
            var track: AudioTrack? = null
            try {
                val rate = 16000
                val minBuf = AudioTrack.getMinBufferSize(rate, AudioFormat.CHANNEL_OUT_MONO, AudioFormat.ENCODING_PCM_16BIT).coerceAtLeast(1024)
                track = AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_MEDIA)
                            .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                            .build()
                    )
                    .setAudioFormat(
                        AudioFormat.Builder()
                            .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                            .setSampleRate(rate)
                            .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                            .build()
                    )
                    .setBufferSizeInBytes(minBuf)
                    .setTransferMode(AudioTrack.MODE_STREAM)
                    .build()
                track.play()
                val buf = ShortArray(minBuf / 2)
                var lastOut = 0f
                while (isActive && soundEnabled && running) {
                    for (i in buf.indices) {
                        val white = Random.nextFloat() * 2f - 1f
                        lastOut = (lastOut + 0.02f * white) / 1.02f
                        buf[i] = (lastOut * 1400f).toInt().coerceIn(-32000, 32000).toShort()
                    }
                    track.write(buf, 0, buf.size)
                }
            } catch (_: Throwable) {
                // Gracefully no-op on devices/emulators without audio sink
            } finally {
                runCatching { track?.stop() }
                runCatching { track?.release() }
            }
        }
    }

    val mins = remainingSec / 60
    val secs = remainingSec % 60

    Column(
        modifier = Modifier.fillMaxSize().padding(18.dp).testTag("pomodoro_panel"),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Card(modifier = Modifier.weight(1f), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f))) {
                Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("$minutesToday min", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Text("Focused Today", style = MaterialTheme.typography.labelSmall)
                }
            }
            Card(modifier = Modifier.weight(1f), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f))) {
                Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("$sessionsToday", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Text("Sessions Logged", style = MaterialTheme.typography.labelSmall)
                }
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf(25 to "25 / 5", 50 to "50 / 10").forEach { (m, lbl) ->
                FilterChip(
                    selected = presetMin == m,
                    onClick = {
                        presetMin = m
                        running = false
                        remainingSec = m * 60
                    },
                    label = { Text(lbl) },
                    modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                )
            }
        }

        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)),
            modifier = Modifier.size(210.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        "${mins.toString().padStart(2, '0')}:${secs.toString().padStart(2, '0')}",
                        style = MaterialTheme.typography.displayMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        if (running) "Stay Focused / ध्यान केंद्रित रखें" else "Ready to Focus",
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = { running = !running },
                modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp).testTag("pomodoro_toggle_btn")
            ) {
                Icon(if (running) Icons.Rounded.Pause else Icons.Rounded.PlayArrow, contentDescription = null)
                Spacer(Modifier.width(6.dp))
                Text(if (running) "Pause" else "Start Focus")
            }
            OutlinedButton(
                onClick = { running = false; remainingSec = presetMin * 60 },
                modifier = Modifier.defaultMinSize(minHeight = 48.dp)
            ) {
                Text("Reset")
            }
        }

        Surface(
            shape = RoundedCornerShape(14.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLowest,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Offline Rain / Brown Noise", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                    Text("Synthesized on-device • Zero storage bloat", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Switch(checked = soundEnabled, onCheckedChange = { soundEnabled = it })
            }
        }
    }
}

@Composable
private fun SyllabusHeatmapTab(
    featureStore: ScholarFeatureStore,
    onOpenCetGrad2026: () -> Unit
) {
    val completed by featureStore.completedCetUnits.collectAsStateWithLifecycle()
    val units = RssbCetGrad2026Catalog.units
    val cetUnitIds = remember { units.map { it.id }.toSet() }
    val completedCount = completed.count { it in cetUnitIds }
    val pct = (completedCount * 100) / units.size

    LazyColumn(
        modifier = Modifier.fillMaxSize().testTag("syllabus_heatmap_list"),
        contentPadding = PaddingValues(14.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item(key = "hm_summary") {
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f))) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("RSSB CET Graduation 2026 — Mastery Heatmap", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Text("$completedCount of ${units.size} units completed ($pct%)", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                    LinearProgressIndicator(progress = { pct / 100f }, modifier = Modifier.fillMaxWidth())
                    Text("Tap any tile below to toggle mastery, or open the full syllabus notes.", style = MaterialTheme.typography.bodySmall)
                    OutlinedButton(onClick = onOpenCetGrad2026, modifier = Modifier.defaultMinSize(minHeight = 48.dp)) {
                        Text("Open Full Syllabus Reader")
                    }
                }
            }
        }

        items(units.chunked(2), key = { "hm_pair_${it.first().id}" }) { pair ->
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                pair.forEach { u ->
                    val done = u.id in completed
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (done) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceContainerLow,
                        border = BorderStroke(1.dp, if (done) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier
                            .weight(1f)
                            .defaultMinSize(minHeight = 76.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { featureStore.toggleCetUnitCompleted(u.id) }
                            .testTag("heatmap_tile_${u.id}")
                    ) {
                        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(
                                    "UNIT ${u.unitNo}",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = if (done) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    if (done) "100%" else "0%",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = if (done) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Text(
                                u.titleEn,
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.SemiBold,
                                color = if (done) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
                                maxLines = 2
                            )
                        }
                    }
                }
                if (pair.size == 1) Spacer(Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun TargetScorePlannerTab(featureStore: ScholarFeatureStore) {
    val targets by featureStore.targetMarks.collectAsStateWithLifecycle()
    val sections = remember {
        listOf(
            Triple("history_culture", "History, Art & Culture (IND+RJ)", 60),
            Triple("geography", "Geography (IND+RJ)", 44),
            Triple("polity_economy", "Polity & Economy (incl. VB-G RAM G)", 48),
            Triple("scitech_health", "Sci-Tech & Public Health (CPR)", 36),
            Triple("reasoning_maths", "Reasoning & Mathematics", 48),
            Triple("computer_ca", "Computer, AI, CA & Act 2022", 34),
            Triple("hindi_english", "General Hindi & English", 30)
        )
    }
    val totalPlanned = sections.sumOf { (key, _, _) -> targets[key] ?: 0 }

    LazyColumn(
        modifier = Modifier.fillMaxSize().testTag("target_planner_list"),
        contentPadding = PaddingValues(14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item(key = "target_summary") {
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.72f))) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("300-Mark Target Score Planner", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(
                        "Planned Total: $totalPlanned / 300 (${(totalPlanned * 100) / 300}%)",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        "At 80% accuracy under 1/3 negative marking (+2 / −0.67), you need ~${(totalPlanned / 1.466f).toInt()} smart attempts.",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }

        items(sections, key = { it.first }) { (key, label, maxMarks) ->
            val current = (targets[key] ?: (maxMarks / 2)).coerceIn(0, maxMarks)
            Surface(
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
                color = MaterialTheme.colorScheme.surfaceContainerLowest
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(label, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                        Text("$current / $maxMarks", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                    }
                    Slider(
                        value = current.toFloat(),
                        onValueChange = { featureStore.saveTargetMark(key, it.toInt()) },
                        valueRange = 0f..maxMarks.toFloat()
                    )
                }
            }
        }
    }
}

@Composable
private fun PracticalLabsTab(onShowMessage: (String) -> Unit) {
    var mode by remember { mutableIntStateOf(0) } // 0 = PGDCA Code Walkthroughs, 1 = BLIS DDC/CC Drills
    val drillAnswers = remember { mutableStateMapOf<String, String>() }
    val revealedDrills = remember { mutableStateMapOf<String, Boolean>() }

    LazyColumn(
        modifier = Modifier.fillMaxSize().testTag("practical_labs_list"),
        contentPadding = PaddingValues(14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item(key = "lab_switcher") {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = mode == 0,
                    onClick = { mode = 0 },
                    label = { Text("PGDCA Code Lab") },
                    modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("lab_mode_pgdca")
                )
                FilterChip(
                    selected = mode == 1,
                    onClick = { mode = 1 },
                    label = { Text("BLIS DDC / CC Drills") },
                    modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("lab_mode_blis")
                )
            }
        }

        if (mode == 0) {
            items(SmartRevisionCatalogs.pgdcaCodeWalkthroughs, key = { it.id }) { card ->
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    color = MaterialTheme.colorScheme.surfaceContainerLowest
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = RoundedCornerShape(6.dp)) {
                            Text(card.language, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp))
                        }
                        Text(card.titleEn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text(card.titleHi, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                        Surface(color = MaterialTheme.colorScheme.surfaceContainerHighest, shape = RoundedCornerShape(10.dp), modifier = Modifier.fillMaxWidth()) {
                            Text(
                                card.code,
                                style = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Monospace),
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                        Text("Output:\n${card.expectedOutput}", style = MaterialTheme.typography.labelSmall.copy(fontFamily = FontFamily.Monospace), color = MaterialTheme.colorScheme.primary)
                        Text("• ${card.keyPointsEn}", style = MaterialTheme.typography.bodySmall)
                        Text("• ${card.vivaHintHi}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        } else {
            items(SmartRevisionCatalogs.blisCallNumberDrills, key = { it.id }) { drill ->
                val userInput = drillAnswers[drill.id] ?: ""
                val showAns = revealedDrills[drill.id] == true
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    color = MaterialTheme.colorScheme.surfaceContainerLowest
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Surface(color = MaterialTheme.colorScheme.tertiaryContainer, shape = RoundedCornerShape(6.dp)) {
                            Text(drill.scheme, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp))
                        }
                        Text(drill.titleEn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text(drill.titleHi, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                        Text(drill.prompt, style = MaterialTheme.typography.bodySmall)
                        OutlinedTextField(
                            value = userInput,
                            onValueChange = { drillAnswers[drill.id] = it },
                            placeholder = { Text("Type class number (e.g. 954)") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = {
                                    revealedDrills[drill.id] = true
                                    val match = userInput.trim().equals(drill.answer, ignoreCase = true)
                                    onShowMessage(if (match) "Exact match! Well done." else "Answer: ${drill.answer}")
                                },
                                modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                            ) { Text("Check") }
                            OutlinedButton(
                                onClick = { revealedDrills[drill.id] = !showAns },
                                modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                            ) { Text(if (showAns) "Hide Steps" else "Show Steps") }
                        }
                        if (showAns) {
                            drill.steps.forEach { s -> Text("→ $s", style = MaterialTheme.typography.labelSmall) }
                            Text("Answer: ${drill.answer}", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                            Text(drill.noteHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }
    }
}
