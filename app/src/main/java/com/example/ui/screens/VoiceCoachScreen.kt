package com.example.ui.screens

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.rememberStudyAudioPlayer
import com.example.data.model.INTERVIEW_TRACKS
import com.example.data.model.InterviewFeedbackResult
import com.example.ui.viewmodel.ToolStatus
import com.example.ui.viewmodel.ToolsViewModel

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun VoiceCoachScreen(
    toolsViewModel: ToolsViewModel,
    isOnline: Boolean,
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    val context = LocalContext.current
    val audioPlayer = rememberStudyAudioPlayer()
    val status by toolsViewModel.status.collectAsStateWithLifecycle()
    val activeQuestion by toolsViewModel.activeInterviewQuestion.collectAsStateWithLifecycle()
    val feedback by toolsViewModel.interviewFeedback.collectAsStateWithLifecycle()
    val sessions by toolsViewModel.interviewSessions.collectAsStateWithLifecycle()

    var selectedTrack by remember { mutableStateOf(INTERVIEW_TRACKS.first()) }
    var topicInput by remember { mutableStateOf("") }
    var answerDraft by remember { mutableStateOf("") }
    var isListening by remember { mutableStateOf(false) }
    var micNotice by remember { mutableStateOf<String?>(null) }

    val recognizerAvailable = remember(context) { SpeechRecognizer.isRecognitionAvailable(context) }
    val recognizer = remember(context, recognizerAvailable) {
        if (recognizerAvailable) SpeechRecognizer.createSpeechRecognizer(context) else null
    }

    DisposableEffect(recognizer) {
        recognizer?.setRecognitionListener(object : RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) { isListening = true; micNotice = "Listening… speak clearly." }
            override fun onBeginningOfSpeech() {}
            override fun onRmsChanged(rmsdB: Float) {}
            override fun onBufferReceived(buffer: ByteArray?) {}
            override fun onEndOfSpeech() { isListening = false }
            override fun onError(error: Int) {
                isListening = false
                micNotice = "Could not capture speech. Try again or type your answer."
            }
            override fun onResults(results: Bundle?) {
                isListening = false
                val spoken = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)?.firstOrNull()
                if (!spoken.isNullOrBlank()) {
                    answerDraft = if (answerDraft.isBlank()) spoken else "$answerDraft $spoken"
                    micNotice = null
                }
            }
            override fun onPartialResults(partialResults: Bundle?) {}
            override fun onEvent(eventType: Int, params: Bundle?) {}
        })
        onDispose {
            runCatching { recognizer?.destroy() }
        }
    }

    fun startSpeechCapture() {
        val sr = recognizer ?: run {
            micNotice = "Voice input unavailable on this device. Please type your response."
            return
        }
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, false)
        }
        runCatching {
            sr.startListening(intent)
        }.onFailure {
            isListening = false
            micNotice = "Speech service busy. Please type your response."
        }
    }

    val micPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) startSpeechCapture()
        else micNotice = "Microphone permission declined. You can type your answer below."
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
                    onClick = {
                        audioPlayer.stop()
                        onBack()
                    },
                    modifier = Modifier.testTag("voice_coach_back_button")
                ) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                }
                Column {
                    Text("Interview & Viva Coach", style = MaterialTheme.typography.titleLarge)
                    Text(
                        "Voice practice with rubric scores and saved history",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                INTERVIEW_TRACKS.forEach { track ->
                    FilterChip(
                        selected = track == selectedTrack,
                        onClick = { selectedTrack = track },
                        label = { Text(track) }
                    )
                }
            }

            OutlinedTextField(
                value = topicInput,
                onValueChange = { topicInput = it },
                label = { Text("Role, Subject, or Focus Topic") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("voice_topic_input")
            )

            Button(
                onClick = { toolsViewModel.generateInterviewQuestion(selectedTrack, topicInput, isOnline) },
                enabled = status !is ToolStatus.Loading,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("get_interview_question_button")
            ) {
                if (status is ToolStatus.Loading && activeQuestion.isBlank()) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(18.dp),
                        color = MaterialTheme.colorScheme.onPrimary,
                        strokeWidth = 2.dp
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text((status as ToolStatus.Loading).label)
                } else {
                    Icon(Icons.Rounded.RecordVoiceOver, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Get Panel Question")
                }
            }

            if (activeQuestion.isNotBlank()) {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                    shape = RoundedCornerShape(18.dp),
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
                            Text("Panel Question", style = MaterialTheme.typography.labelLarge)
                            IconButton(onClick = { audioPlayer.toggle("panel_q", activeQuestion) }) {
                                Icon(Icons.Rounded.VolumeUp, contentDescription = "Read question aloud")
                            }
                        }
                        Text(activeQuestion, style = MaterialTheme.typography.titleMedium)
                    }
                }

                OutlinedTextField(
                    value = answerDraft,
                    onValueChange = { answerDraft = it },
                    label = { Text("Your Spoken or Typed Answer") },
                    minLines = 4,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("voice_answer_input")
                )

                micNotice?.let { notice ->
                    Text(notice, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary)
                }

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    OutlinedButton(
                        onClick = {
                            if (isListening) {
                                runCatching { recognizer?.stopListening() }
                                isListening = false
                            } else {
                                val granted = ContextCompat.checkSelfPermission(
                                    context,
                                    Manifest.permission.RECORD_AUDIO
                                ) == PackageManager.PERMISSION_GRANTED
                                if (granted) startSpeechCapture()
                                else micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                            }
                        },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("voice_mic_button")
                    ) {
                        Icon(
                            if (isListening) Icons.Rounded.Stop else Icons.Rounded.Mic,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(if (isListening) "Stop Mic" else "Speak Answer")
                    }

                    Button(
                        onClick = {
                            toolsViewModel.evaluateInterviewAnswer(selectedTrack, activeQuestion, answerDraft, isOnline)
                        },
                        enabled = status !is ToolStatus.Loading && answerDraft.isNotBlank(),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("evaluate_interview_button")
                    ) {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Score Answer")
                    }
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

            feedback?.let { fb ->
                InterviewFeedbackCard(fb)
            }

            if (sessions.isNotEmpty()) {
                Text("Saved Practice History", style = MaterialTheme.typography.titleMedium)
                sessions.forEach { session ->
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top
                        ) {
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    "${session.track} • ${session.overallScore}/100",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(session.question, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                                Text(session.answerText, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 2)
                            }
                            IconButton(onClick = { toolsViewModel.deleteInterviewSession(session.id) }) {
                                Icon(Icons.Rounded.DeleteOutline, contentDescription = "Delete session")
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
private fun InterviewFeedbackCard(fb: InterviewFeedbackResult) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Panel Evaluation", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Text("${fb.overallScore}/100", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
            }
            Text(fb.summary, style = MaterialTheme.typography.bodyMedium)
            RubricMeter("Clarity", fb.clarityScore)
            RubricMeter("Structure", fb.structureScore)
            RubricMeter("Depth", fb.depthScore)
            RubricMeter("Confidence", fb.confidenceScore)

            if (fb.strengths.isNotEmpty()) {
                Text("Strengths", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.tertiary)
                fb.strengths.forEach { pt ->
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary, modifier = Modifier.size(16.dp))
                        Text(pt, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
            if (fb.improvements.isNotEmpty()) {
                Text("Next Improvements", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.secondary)
                fb.improvements.forEach { pt ->
                    Text("• $pt", style = MaterialTheme.typography.bodySmall)
                }
            }
            if (fb.sampleStrongAnswer.isNotBlank()) {
                Surface(
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("Sample 45-Second Answer", style = MaterialTheme.typography.labelLarge)
                        Text(fb.sampleStrongAnswer, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}

@Composable
private fun RubricMeter(label: String, score: Int) {
    val safe = score.coerceIn(0, 100)
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, style = MaterialTheme.typography.labelMedium)
            Text("$safe%", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        LinearProgressIndicator(
            progress = { safe / 100f },
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp)),
            color = when {
                safe >= 80 -> MaterialTheme.colorScheme.tertiary
                safe >= 60 -> MaterialTheme.colorScheme.primary
                else -> MaterialTheme.colorScheme.secondary
            },
            trackColor = MaterialTheme.colorScheme.surfaceContainerHigh
        )
    }
}
