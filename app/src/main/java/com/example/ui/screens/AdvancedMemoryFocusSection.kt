package com.example.ui.screens

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import android.os.Build
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.BackupDiffPreview
import com.example.core.CetOfflineHubStore
import com.example.core.ReminderScheduler
import com.example.core.StudyAudioPlayer
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.util.Locale
import kotlin.random.Random

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AdvancedMemoryFocusSection(
    hubStore: CetOfflineHubStore,
    audioPlayer: StudyAudioPlayer,
    onOpenAiHelper: () -> Unit,
    onShowMessage: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val queue by hubStore.queue.collectAsStateWithLifecycle()

    var mode by remember { mutableStateOf("FSRS") } // FSRS, Voice, Focus, Share

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier.fillMaxSize().widthIn(max = 780.dp),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("ADVANCED MEMORY, VOICE, FOCUS & SHARE", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        Text("FSRS Curve • Voice Quiz • Ambient Focus • .sdesk", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("FSRS", "Voice", "Focus", "Share & Lock").forEach { tab ->
                                FilterChip(
                                    selected = mode == tab,
                                    onClick = { mode = tab },
                                    label = { Text(tab) },
                                    modifier = Modifier.testTag("mem_tab_${tab.lowercase(Locale.US).replace(" ", "_").replace("&", "")}")
                                )
                            }
                            OutlinedButton(onClick = onOpenAiHelper, modifier = Modifier.testTag("open_ai_power_helper_btn")) {
                                Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("AI Doubt / Essay")
                            }
                        }
                    }
                }
            }

            item {
                when (mode) {
                    "FSRS" -> FsrsAndNotifCard(queue, hubStore, onShowMessage)
                    "Voice" -> VoiceQuizCard(queue, audioPlayer, hubStore, onShowMessage)
                    "Focus" -> AmbientFocusCard(hubStore, onShowMessage)
                    else -> EncryptedBackupAndShareCard(hubStore, onShowMessage)
                }
            }
            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
}

@Composable
private fun FsrsAndNotifCard(
    queue: List<com.example.core.Sm2QueueItem>,
    hubStore: CetOfflineHubStore,
    onShowMessage: (String) -> Unit
) {
    val context = LocalContext.current
    val notifLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        if (granted) {
            val sample = queue.firstOrNull()
            ReminderScheduler.postFlashcardNotification(
                context = context,
                cardId = sample?.id ?: "demo_card",
                question = sample?.titleEn ?: "What are Dr. Ranganathan's Five Laws of Library Science?",
                answer = sample?.answerEn ?: "Books for use • Every reader his/her book • Every book its reader • Save time • Growing organism."
            )
            onShowMessage("Flashcard sent to notification shade!")
        } else {
            onShowMessage("Notification permission denied.")
        }
    }

    val barColor = MaterialTheme.colorScheme.primary
    val now = remember { System.currentTimeMillis() }
    val forecastDays = remember(queue) {
        (0 until 14).map { d ->
            val dayStart = now + d * 86_400_000L
            val dayEnd = dayStart + 86_400_000L
            queue.count { it.nextDueMillis in (if (d == 0) 0L else dayStart)..dayEnd }
        }
    }
    val avgRetention = remember(queue) {
        if (queue.isEmpty()) 100 else queue.map { it.retentionPct(now) }.average().toInt()
    }
    val maxBar = (forecastDays.maxOrNull() ?: 1).coerceAtLeast(1)

    Surface(
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("FSRS FORGETTING-CURVE SCHEDULER", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Text("Tracked Cards: ${queue.size} • Estimated Avg Retention: $avgRetention%", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            Text("14-Day Review Workload Forecast (Peak: $maxBar card(s)/day):", style = MaterialTheme.typography.bodySmall)
            Canvas(modifier = Modifier.fillMaxWidth().height(90.dp)) {
                val gap = 6f
                val barW = ((size.width - gap * (forecastDays.size - 1)) / forecastDays.size).coerceAtLeast(4f)
                forecastDays.forEachIndexed { idx, count ->
                    val frac = count.toFloat() / maxBar.toFloat()
                    val h = (frac * (size.height - 12f)).coerceAtLeast(if (count > 0) 10f else 3f)
                    drawRoundRect(
                        color = if (idx == 0) barColor else barColor.copy(alpha = 0.55f),
                        topLeft = Offset(idx * (barW + gap), size.height - h),
                        size = Size(barW, h),
                        cornerRadius = CornerRadius(6f, 6f)
                    )
                }
            }
            Text("Day 1 → Day 14 due distribution (updates adaptively via Stability & Difficulty).", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)

            queue.take(5).forEach { card ->
                Surface(color = MaterialTheme.colorScheme.surface, shape = RoundedCornerShape(10.dp), modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("${card.sourceTag} • Ret: ${card.retentionPct(now)}% • Stability: ${String.format(Locale.US, "%.1fd", card.stabilityDays)} • Lapses: ${card.lapses}", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
                        Text(card.titleEn.take(90), style = MaterialTheme.typography.bodySmall)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(onClick = { hubStore.reviewItem(card.id, false) }) { Text("Forgot") }
                            Button(onClick = { hubStore.reviewItem(card.id, true) }) { Text("Got It") }
                        }
                    }
                }
            }

            Button(
                onClick = {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                        ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
                    ) {
                        notifLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                    } else {
                        val sample = queue.firstOrNull()
                        ReminderScheduler.postFlashcardNotification(
                            context = context,
                            cardId = sample?.id ?: "demo_card",
                            question = sample?.titleEn ?: "What are Dr. Ranganathan's Five Laws of Library Science?",
                            answer = sample?.answerEn ?: "Books for use • Every reader his/her book • Every book its reader • Save time • Growing organism."
                        )
                        onShowMessage("Actionable flashcard posted to notifications!")
                    }
                },
                modifier = Modifier.fillMaxWidth().testTag("send_notif_flashcard_btn")
            ) {
                Icon(Icons.Rounded.NotificationsActive, contentDescription = null)
                Spacer(modifier = Modifier.width(6.dp))
                Text("Send Actionable Notification Flashcard")
            }
        }
    }
}

@Composable
private fun VoiceQuizCard(
    queue: List<com.example.core.Sm2QueueItem>,
    audioPlayer: StudyAudioPlayer,
    hubStore: CetOfflineHubStore,
    onShowMessage: (String) -> Unit
) {
    val context = LocalContext.current
    val fallbackPrompts = remember {
        listOf(
            "What is the capital of Rajasthan?" to "Jaipur Pink City",
            "Who proposed the Five Laws of Library Science?" to "Ranganathan",
            "Which protocol gives dynamic IP addresses?" to "DHCP",
            "Which article guarantees Right to Constitutional Remedies?" to "Article 32"
        )
    }
    var cardIdx by remember { mutableIntStateOf(0) }
    val activeQ = queue.getOrNull(cardIdx % queue.size.coerceAtLeast(1))
    val qText = activeQ?.titleEn ?: fallbackPrompts[cardIdx % fallbackPrompts.size].first
    val aText = activeQ?.answerEn ?: fallbackPrompts[cardIdx % fallbackPrompts.size].second

    var isListening by remember { mutableStateOf(false) }
    var spokenText by remember { mutableStateOf("") }
    var verdict by remember { mutableStateOf("") }

    val recognizer = remember(context) {
        runCatching {
            if (SpeechRecognizer.isRecognitionAvailable(context)) SpeechRecognizer.createSpeechRecognizer(context) else null
        }.getOrNull()
    }
    DisposableEffect(recognizer) {
        onDispose { runCatching { recognizer?.destroy() } }
    }

    fun startListening() {
        val sr = recognizer ?: run {
            onShowMessage("Speech recognition unavailable on this device.")
            return
        }
        sr.setRecognitionListener(object : RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) { isListening = true }
            override fun onBeginningOfSpeech() {}
            override fun onRmsChanged(rmsdB: Float) {}
            override fun onBufferReceived(buffer: ByteArray?) {}
            override fun onEndOfSpeech() { isListening = false }
            override fun onError(error: Int) {
                isListening = false
                verdict = "Could not hear clearly (code $error). Try again."
            }
            override fun onResults(results: Bundle?) {
                isListening = false
                val heard = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)?.firstOrNull().orEmpty()
                spokenText = heard
                val keyWords = aText.lowercase(Locale.US).split(Regex("\\W+")).filter { it.length >= 3 }
                val heardLower = heard.lowercase(Locale.US)
                val hits = keyWords.count { it in heardLower }
                val pass = hits >= 1 || heardLower.contains(aText.lowercase(Locale.US).take(6))
                verdict = if (pass) "MATCHED! Answer: $aText" else "Missed keywords. Expected: $aText"
                activeQ?.let { hubStore.reviewItem(it.id, pass) }
            }
            override fun onPartialResults(partialResults: Bundle?) {}
            override fun onEvent(eventType: Int, params: Bundle?) {}
        })
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, "en-IN")
        }
        runCatching {
            sr.startListening(intent)
        }.onFailure {
            isListening = false
            onShowMessage("Speech recognition could not start: ${it.localizedMessage ?: "unavailable"}")
        }
    }

    val micPermLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { ok ->
        if (ok) startListening() else onShowMessage("Microphone permission required for Voice Quiz.")
    }

    Surface(
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("HANDS-FREE ORAL VOICE QUIZ", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Text(qText, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = { audioPlayer.play("voice_q_$cardIdx", qText) }) {
                    Icon(Icons.Rounded.VolumeUp, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Read Q")
                }
                Button(
                    onClick = {
                        if (ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
                            micPermLauncher.launch(Manifest.permission.RECORD_AUDIO)
                        } else {
                            startListening()
                        }
                    },
                    modifier = Modifier.testTag("voice_quiz_speak_btn")
                ) {
                    Icon(Icons.Rounded.Mic, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(if (isListening) "Listening…" else "Speak Answer")
                }
            }
            if (spokenText.isNotBlank()) Text("You said: \"$spokenText\"", style = MaterialTheme.typography.bodySmall)
            if (verdict.isNotBlank()) Text(verdict, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            OutlinedButton(onClick = {
                cardIdx++
                spokenText = ""
                verdict = ""
            }) { Text("Next Question") }
        }
    }
}

@Composable
private fun AmbientFocusCard(hubStore: CetOfflineHubStore, onShowMessage: (String) -> Unit) {
    val scope = rememberCoroutineScope()
    var minutes by remember { mutableIntStateOf(25) }
    var remainingSec by remember { mutableIntStateOf(25 * 60) }
    var running by remember { mutableStateOf(false) }
    var ambientMode by remember { mutableStateOf("Off") } // Off, Brown Noise, Soft Rain
    var audioJob by remember { mutableStateOf<Job?>(null) }

    fun stopAmbient() {
        audioJob?.cancel()
        audioJob = null
    }

    fun startAmbient(kind: String) {
        stopAmbient()
        if (kind == "Off") return
        audioJob = scope.launch(Dispatchers.IO) {
            val sr = 16000
            val bufSize = AudioTrack.getMinBufferSize(sr, AudioFormat.CHANNEL_OUT_MONO, AudioFormat.ENCODING_PCM_16BIT).coerceAtLeast(2048)
            val track = runCatching {
                AudioTrack.Builder()
                    .setAudioAttributes(AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_MEDIA).setContentType(AudioAttributes.CONTENT_TYPE_MUSIC).build())
                    .setAudioFormat(AudioFormat.Builder().setEncoding(AudioFormat.ENCODING_PCM_16BIT).setSampleRate(sr).setChannelMask(AudioFormat.CHANNEL_OUT_MONO).build())
                    .setBufferSizeInBytes(bufSize)
                    .build()
            }.getOrNull() ?: return@launch
            try {
                track.play()
                val buf = ShortArray(1024)
                var last = 0f
                val alpha = if (kind == "Brown Noise") 0.04f else 0.25f
                val gain = if (kind == "Brown Noise") 3500f else 1800f
                while (isActive) {
                    for (i in buf.indices) {
                        val white = Random.nextFloat() * 2f - 1f
                        last = (last + alpha * (white - last)).coerceIn(-1f, 1f)
                        buf[i] = (last * gain).toInt().coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
                    }
                    track.write(buf, 0, buf.size)
                }
            } finally {
                runCatching { track.stop(); track.release() }
            }
        }
    }

    DisposableEffect(Unit) { onDispose { stopAmbient() } }

    LaunchedEffect(running) {
        while (running && remainingSec > 0) {
            delay(1000L)
            remainingSec--
        }
        if (running && remainingSec <= 0) {
            running = false
            stopAmbient()
            ambientMode = "Off"
            hubStore.recordQaSolved(5)
            onShowMessage("Focus session completed! Logged +5 pts to heatmap.")
        }
    }

    Surface(
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("DEEP-FOCUS POMODORO & SYNTHESIZED AMBIENT AUDIO", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Text(
                String.format(Locale.US, "%02d:%02d", remainingSec / 60, remainingSec % 60),
                style = MaterialTheme.typography.displaySmall,
                fontWeight = FontWeight.Bold
            )
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                listOf(15, 25, 45, 60).forEach { m ->
                    FilterChip(
                        selected = minutes == m && !running,
                        onClick = { minutes = m; remainingSec = m * 60; running = false },
                        label = { Text("${m}m") }
                    )
                }
            }
            Text("Offline Synthesized Soundscape (zero MP3 bloat):", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                listOf("Off", "Brown Noise", "Soft Rain").forEach { s ->
                    FilterChip(
                        selected = ambientMode == s,
                        onClick = { ambientMode = s; startAmbient(s) },
                        label = { Text(s) }
                    )
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { running = !running }, modifier = Modifier.testTag("pomodoro_toggle_btn")) {
                    Icon(if (running) Icons.Rounded.Stop else Icons.Rounded.PlayArrow, contentDescription = null)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(if (running) "Pause" else "Start Focus")
                }
                OutlinedButton(onClick = { running = false; remainingSec = minutes * 60; stopAmbient(); ambientMode = "Off" }) {
                    Icon(Icons.Rounded.Timer, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Reset")
                }
            }
        }
    }
}

@Composable
private fun EncryptedBackupAndShareCard(hubStore: CetOfflineHubStore, onShowMessage: (String) -> Unit) {
    val context = LocalContext.current
    var passcode by remember { mutableStateOf("") }
    var deckTitle by remember { mutableStateOf("My ScholarDesk Deck") }
    var pendingRestoreRaw by remember { mutableStateOf<String?>(null) }
    var diffPreview by remember { mutableStateOf<BackupDiffPreview?>(null) }

    val saveEncLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/json")) { uri ->
        if (uri != null) {
            runCatching {
                val data = hubStore.exportEncryptedBackup(passcode)
                context.contentResolver.openOutputStream(uri)?.use { it.write(data.toByteArray(Charsets.UTF_8)) }
            }.onSuccess {
                onShowMessage(if (passcode.isNotBlank()) "Passcode-encrypted backup saved!" else "Backup saved!")
            }.onFailure { onShowMessage("Export failed: ${it.localizedMessage}") }
        }
    }

    val openRestoreLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            runCatching {
                val raw = context.contentResolver.openInputStream(uri)?.use { it.bufferedReader(Charsets.UTF_8).readText() }
                    ?: error("Cannot read file")
                raw
            }.onSuccess { raw ->
                pendingRestoreRaw = raw
                hubStore.previewBackupDiff(raw, passcode)
                    .onSuccess { diffPreview = it }
                    .onFailure { onShowMessage(it.localizedMessage ?: "Enter passcode to unlock backup.") }
            }.onFailure { onShowMessage("Read failed: ${it.localizedMessage}") }
        }
    }

    val exportDeckLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/json")) { uri ->
        if (uri != null) {
            runCatching {
                val data = hubStore.exportStudyDeckSdesk(deckTitle)
                context.contentResolver.openOutputStream(uri)?.use { it.write(data.toByteArray(Charsets.UTF_8)) }
            }.onSuccess { onShowMessage("Shared .sdesk deck exported!") }
                .onFailure { onShowMessage("Deck export failed: ${it.localizedMessage}") }
        }
    }

    val importDeckLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            runCatching {
                val raw = context.contentResolver.openInputStream(uri)?.use { it.bufferedReader(Charsets.UTF_8).readText() }
                    ?: error("Cannot read deck")
                hubStore.importStudyDeckSdesk(raw).getOrThrow()
            }.onSuccess { onShowMessage(it) }
                .onFailure { onShowMessage("Deck import failed: ${it.localizedMessage}") }
        }
    }

    Surface(
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("ENCRYPTED BACKUPS & OFFLINE .SDESK DECK SHARING", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Text("100% Zero-Sign-In: Lock personal backups with a passcode and inspect a side-by-side diff before restoring.", style = MaterialTheme.typography.bodySmall)
            OutlinedTextField(
                value = passcode,
                onValueChange = { passcode = it },
                label = { Text("Backup Passcode (optional)") },
                leadingIcon = { Icon(Icons.Rounded.Lock, contentDescription = null) },
                visualTransformation = PasswordVisualTransformation(),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { saveEncLauncher.launch("ScholarDesk_Locked.json") }, modifier = Modifier.weight(1f)) {
                    Text("Export Backup")
                }
                OutlinedButton(onClick = { openRestoreLauncher.launch(arrayOf("application/json", "*/*")) }, modifier = Modifier.weight(1f)) {
                    Text("Preview & Restore")
                }
            }

            OutlinedTextField(
                value = deckTitle,
                onValueChange = { deckTitle = it },
                label = { Text("Classmate Share Deck Title") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { exportDeckLauncher.launch("${deckTitle.replace(" ", "_")}.sdesk") }, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Rounded.Share, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Export .sdesk")
                }
                OutlinedButton(onClick = { importDeckLauncher.launch(arrayOf("application/json", "*/*")) }, modifier = Modifier.weight(1f)) {
                    Text("Import .sdesk")
                }
            }
        }
    }

    diffPreview?.let { diff ->
        AlertDialog(
            onDismissRequest = { diffPreview = null; pendingRestoreRaw = null },
            title = { Text("Restore Diff Preview (v${diff.version})") },
            text = {
                Text(
                    "Cards: ${diff.queueCountCurrent} → ${diff.queueCountIncoming}\n" +
                        "Tricky Notes: ${diff.notesCountCurrent} → ${diff.notesCountIncoming}\n" +
                        "Mock History: ${diff.mockCountCurrent} → ${diff.mockCountIncoming}\n" +
                        "Heatmap Days in Backup: ${diff.daysTrackedIncoming}\n\n" +
                        "Replace current local hub progress with this snapshot?"
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    val raw = pendingRestoreRaw
                    if (raw != null) {
                        hubStore.importBackupJson(raw, passcode)
                            .onSuccess { onShowMessage(it) }
                            .onFailure { onShowMessage("Restore failed: ${it.localizedMessage}") }
                    }
                    diffPreview = null; pendingRestoreRaw = null
                }) { Text("Confirm Restore") }
            },
            dismissButton = {
                TextButton(onClick = { diffPreview = null; pendingRestoreRaw = null }) { Text("Cancel") }
            }
        )
    }
}
