package com.example.core

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale
import java.util.UUID

class StudyAudioPlayer(context: Context) {
    private var tts: TextToSpeech? = null
    private var isReady = false
    private var pendingText: String? = null

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    private val _speechRate = MutableStateFlow(1.0f)
    val speechRate: StateFlow<Float> = _speechRate.asStateFlow()

    var onUtteranceComplete: ((String?) -> Unit)? = null

    private val _activeKey = MutableStateFlow<String?>(null)
    val activeKey: StateFlow<String?> = _activeKey.asStateFlow()

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                tts?.language = Locale.US
                tts?.setSpeechRate(_speechRate.value)
                tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {
                        _isSpeaking.value = true
                    }

                    override fun onDone(utteranceId: String?) {
                        val completedKey = _activeKey.value
                        _isSpeaking.value = false
                        _activeKey.value = null
                        onUtteranceComplete?.invoke(completedKey)
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        _isSpeaking.value = false
                        _activeKey.value = null
                    }

                    override fun onError(utteranceId: String?, errorCode: Int) {
                        _isSpeaking.value = false
                        _activeKey.value = null
                    }
                })
                isReady = true
                pendingText?.let { text ->
                    pendingText = null
                    speakInternal(text)
                }
            }
        }
    }

    fun toggle(key: String, text: String) {
        val cleaned = cleanForSpeech(text)
        if (cleaned.isBlank()) return
        if (_isSpeaking.value && _activeKey.value == key) {
            stop()
            return
        }
        play(key, cleaned)
    }

    fun play(key: String, text: String) {
        val cleaned = cleanForSpeech(text)
        if (cleaned.isBlank()) return
        _activeKey.value = key
        if (isReady) {
            speakInternal(cleaned)
        } else {
            pendingText = cleaned
        }
    }

    private fun speakInternal(text: String) {
        val chunked = text.take(3800)
        tts?.setSpeechRate(_speechRate.value)
        tts?.speak(chunked, TextToSpeech.QUEUE_FLUSH, null, UUID.randomUUID().toString())
        _isSpeaking.value = true
    }

    fun setSpeed(rate: Float) {
        val clamped = rate.coerceIn(0.75f, 2.0f)
        _speechRate.value = clamped
        tts?.setSpeechRate(clamped)
    }

    fun cycleSpeed() {
        val next = when {
            _speechRate.value < 0.9f -> 1.0f
            _speechRate.value < 1.15f -> 1.25f
            _speechRate.value < 1.4f -> 1.5f
            _speechRate.value < 1.8f -> 2.0f
            else -> 0.75f
        }
        setSpeed(next)
    }

    fun stop() {
        pendingText = null
        tts?.stop()
        _isSpeaking.value = false
        _activeKey.value = null
    }

    fun release() {
        stop()
        tts?.shutdown()
        tts = null
    }

    private fun cleanForSpeech(raw: String): String = raw
        .replace(Regex("[#*`_>]+"), " ")
        .replace(Regex("\\s+"), " ")
        .trim()
}

@Composable
fun rememberStudyAudioPlayer(): StudyAudioPlayer {
    val context = LocalContext.current
    val player = remember(context.applicationContext) { StudyAudioPlayer(context.applicationContext) }
    DisposableEffect(player) {
        onDispose { player.release() }
    }
    return player
}
