package com.example.ui.screens

import android.app.Activity
import android.content.Intent
import android.speech.RecognizerIntent
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.ScholarFeatureStore
import com.example.core.StudyHighlight
import com.example.core.TranslatorEngine

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VoiceNotesCaptureScreen(
    featureStore: ScholarFeatureStore,
    onBack: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler { onBack() }
    var langIsHindi by remember { mutableStateOf(false) }
    var title by remember { mutableStateOf("") }
    var noteText by remember { mutableStateOf("") }

    val speechLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { res ->
        if (res.resultCode == Activity.RESULT_OK) {
            val spoken = res.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)?.firstOrNull().orEmpty()
            if (spoken.isNotBlank()) {
                noteText = if (noteText.isBlank()) spoken else "$noteText $spoken"
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Voice Notes Capture", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("बोलकर नोट्स बनाएँ • EN / हिंदी", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("voice_notes_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(selected = !langIsHindi, onClick = { langIsHindi = false }, label = { Text("English (en-IN)") }, modifier = Modifier.defaultMinSize(minHeight = 48.dp))
                FilterChip(selected = langIsHindi, onClick = { langIsHindi = true }, label = { Text("हिंदी (hi-IN)") }, modifier = Modifier.defaultMinSize(minHeight = 48.dp))
            }
            OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Note Title / शीर्षक") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(
                value = noteText,
                onValueChange = { noteText = it },
                label = { Text("Transcript / बोलकर लिखा गया नोट") },
                minLines = 5,
                modifier = Modifier.fillMaxWidth()
            )
            Button(
                onClick = {
                    val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                        putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                        putExtra(RecognizerIntent.EXTRA_LANGUAGE, if (langIsHindi) "hi-IN" else "en-IN")
                        putExtra(RecognizerIntent.EXTRA_PROMPT, if (langIsHindi) "बोलिए..." else "Speak your study note...")
                    }
                    runCatching { speechLauncher.launch(intent) }
                        .onFailure { onShowMessage("Speech recognition unavailable on this device") }
                },
                modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 52.dp).testTag("voice_mic_btn")
            ) {
                Icon(Icons.Rounded.Mic, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text(if (langIsHindi) "बोलना शुरू करें (हिंदी)" else "Start Dictation / बोलकर लिखें")
            }
            OutlinedButton(
                onClick = {
                    if (noteText.isBlank()) {
                        onShowMessage("Add or dictate a note first / पहले नोट लिखें")
                    } else {
                        val tr = TranslatorEngine.translateOffline(noteText).translatedText
                        val id = "vn_${System.currentTimeMillis()}"
                        featureStore.addHighlight(
                            StudyHighlight(
                                id = id,
                                sourceTag = "Voice Note / ध्वनि नोट",
                                titleEn = title.ifBlank { "Voice Note" },
                                textEn = if (langIsHindi) tr else noteText,
                                textHi = if (langIsHindi) noteText else tr
                            )
                        )
                        onShowMessage("Saved to Highlights / नोट्स में सहेजा गया")
                        title = ""; noteText = ""
                    }
                },
                modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp)
            ) {
                Icon(Icons.Rounded.Save, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Save Bilingual Note / द्विभाषी नोट सहेजें")
            }
        }
    }
}
