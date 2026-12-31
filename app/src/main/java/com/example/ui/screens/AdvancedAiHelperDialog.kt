package com.example.ui.screens

import android.graphics.Bitmap
import android.graphics.ImageDecoder
import android.net.Uri
import android.os.Build
import android.provider.MediaStore
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Image
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout

private const val AI_HELPER_TAG = "AdvancedAiHelper"

@Composable
fun AdvancedAiHelperDialog(onDismiss: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var mode by remember { mutableStateOf("Doubt") } // Doubt, Letter/Precis
    var promptText by remember { mutableStateOf("") }
    var attachedBitmap by remember { mutableStateOf<Bitmap?>(null) }
    var isLoading by remember { mutableStateOf(false) }
    var responseText by remember { mutableStateOf("") }
    var errorText by remember { mutableStateOf("") }

    val primaryModel = remember {
        Firebase.ai.generativeModel(
            modelName = "gemini-4-hydrogen",
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig { thinkingLevel = ThinkingLevel.LOW }
            }
        )
    }
    val fallbackModel = remember {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.5-flash-lite",
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig { thinkingLevel = ThinkingLevel.MINIMAL }
            }
        )
    }

    val photoPicker = rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri: Uri? ->
        if (uri != null) {
            scope.launch {
                val bmp = withContext(Dispatchers.IO) {
                    runCatching {
                        val raw = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                            ImageDecoder.decodeBitmap(ImageDecoder.createSource(context.contentResolver, uri)) { dec, _, _ ->
                                dec.allocator = ImageDecoder.ALLOCATOR_SOFTWARE
                            }
                        } else {
                            @Suppress("DEPRECATION")
                            MediaStore.Images.Media.getBitmap(context.contentResolver, uri)
                        }
                        val maxDim = 1024
                        if (raw.width > maxDim || raw.height > maxDim) {
                            val ratio = maxDim.toFloat() / maxOf(raw.width, raw.height)
                            Bitmap.createScaledBitmap(raw, (raw.width * ratio).toInt(), (raw.height * ratio).toInt(), true)
                        } else raw
                    }.getOrNull()
                }
                attachedBitmap = bmp
            }
        }
    }

    fun isTransient(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) return true
        if (e is ServerException) {
            val m = e.message.orEmpty().lowercase()
            if ("app check" in m || Regex("\\b(400|401|403)\\b").containsMatchIn(m)) return false
            return Regex("\\b(429|503|504)\\b").containsMatchIn(m) ||
                listOf("unavailable", "overloaded", "quota", "rate limit", "resource_exhausted").any { it in m }
        }
        return false
    }

    suspend fun runStreamWithFailover(inputText: String, bmp: Bitmap?, onChunk: (String) -> Unit): String {
        val sys = if (mode == "Doubt") {
            "Solve this student's exam doubt step-by-step in clear English and short Hindi takeaway. Include a memory trick if helpful."
        } else {
            "Grade this Hindi/English letter, essay, or precis out of 25 marks (Format, Language, Clarity, Relevance) and provide specific corrections and a crisp improved version."
        }
        suspend fun streamOn(model: GenerativeModel): String {
            val sb = StringBuilder()
            val payload = content {
                text("$sys\n\n$inputText")
                if (bmp != null) image(bmp)
            }
            model.generateContentStream(payload).collect { chunk ->
                val d = chunk.text
                if (!d.isNullOrEmpty()) {
                    sb.append(d)
                    onChunk(sb.toString())
                }
            }
            return sb.toString()
        }
        try {
            return withTimeout(25_000L) { streamOn(primaryModel) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(AI_HELPER_TAG, "Primary timed out; failing over", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransient(e)) throw e
            Log.w(AI_HELPER_TAG, "Primary transient failure; failing over", e)
        }
        return withTimeout(35_000L) { streamOn(fallbackModel) }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Text("AI Doubt & Essay Coach", fontWeight = FontWeight.Bold)
            }
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text("Optional online helper (no sign-in needed). Rest of ScholarDesk works 100% offline.", style = MaterialTheme.typography.labelSmall)
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    FilterChip(selected = mode == "Doubt", onClick = { mode = "Doubt" }, label = { Text("Doubt / Photo") })
                    FilterChip(selected = mode == "Letter", onClick = { mode = "Letter" }, label = { Text("Letter / Precis") })
                }
                OutlinedTextField(
                    value = promptText,
                    onValueChange = { promptText = it },
                    label = { Text(if (mode == "Doubt") "Type question or doubt…" else "Paste your letter / essay / precis…") },
                    minLines = 3,
                    modifier = Modifier.fillMaxWidth().testTag("ai_helper_input")
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    OutlinedButton(
                        onClick = { photoPicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)) }
                    ) {
                        Icon(Icons.Rounded.Image, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(if (attachedBitmap != null) "Photo Attached ✓" else "Attach Photo")
                    }
                    Button(
                        onClick = {
                            if (promptText.isBlank() && attachedBitmap == null) return@Button
                            scope.launch {
                                isLoading = true
                                errorText = ""
                                responseText = ""
                                try {
                                    val finalText = runStreamWithFailover(promptText, attachedBitmap) { partial ->
                                        responseText = partial
                                    }
                                    if (finalText.isBlank()) errorText = "Model returned an empty response."
                                } catch (e: TimeoutCancellationException) {
                                    errorText = "Request timed out. Check connection and retry."
                                } catch (e: CancellationException) {
                                    throw e
                                } catch (e: Exception) {
                                    Log.e(AI_HELPER_TAG, "AI helper failed", e)
                                    errorText = e.localizedMessage ?: "AI request failed."
                                } finally {
                                    isLoading = false
                                }
                            }
                        },
                        enabled = !isLoading,
                        modifier = Modifier.testTag("ai_helper_submit")
                    ) { Text(if (isLoading) "Solving…" else "Ask AI") }
                }
                if (isLoading && responseText.isBlank()) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                        Text("Thinking…", style = MaterialTheme.typography.bodySmall)
                    }
                }
                if (errorText.isNotBlank()) {
                    Text(errorText, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error)
                }
                if (responseText.isNotBlank()) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(responseText, style = MaterialTheme.typography.bodySmall)
                }
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("Close") } }
    )
}
