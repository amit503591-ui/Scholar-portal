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

enum class VoiceLocale(val label: String, val locale: Locale) {
    ENGLISH_IN("EN (IN)", Locale("en", "IN")),
    ENGLISH_US("EN (US)", Locale.US),
    HINDI("हिंदी (HI)", Locale("hi", "IN"))
}

class StudyAudioPlayer(context: Context) {
    private var tts: TextToSpeech? = null
    private var isReady = false
    private var pendingText: String? = null
    private var pendingAutoDetect: Boolean = true

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    private val _speechRate = MutableStateFlow(1.0f)
    val speechRate: StateFlow<Float> = _speechRate.asStateFlow()

    private val _voiceLocale = MutableStateFlow(VoiceLocale.ENGLISH_IN)
    val voiceLocale: StateFlow<VoiceLocale> = _voiceLocale.asStateFlow()

    var onUtteranceComplete: ((String?) -> Unit)? = null

    private val _activeKey = MutableStateFlow<String?>(null)
    val activeKey: StateFlow<String?> = _activeKey.asStateFlow()

    init {
        runCatching {
            tts = TextToSpeech(context.applicationContext) { status ->
                if (status == TextToSpeech.SUCCESS) {
                    runCatching {
                        applyLocale(_voiceLocale.value)
                        tts?.setSpeechRate(_speechRate.value)
                        tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                            override fun onStart(utteranceId: String?) {
                                _isSpeaking.value = true
                            }

                            override fun onDone(utteranceId: String?) {
                                val completedKey = utteranceId ?: _activeKey.value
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
                            val auto = pendingAutoDetect
                            pendingText = null
                            speakInternal(_activeKey.value ?: UUID.randomUUID().toString(), text, auto)
                        }
                    }
                }
            }
        }
    }

    private fun applyLocale(choice: VoiceLocale) {
        runCatching {
            val res = tts?.setLanguage(choice.locale)
            if (res == TextToSpeech.LANG_MISSING_DATA || res == TextToSpeech.LANG_NOT_SUPPORTED) {
                tts?.language = Locale.US
            }
        }
    }

    fun setVoiceLocale(choice: VoiceLocale) {
        _voiceLocale.value = choice
        if (isReady) applyLocale(choice)
    }

    fun cycleVoiceLocale() {
        val values = VoiceLocale.entries
        val next = values[(values.indexOf(_voiceLocale.value) + 1) % values.size]
        setVoiceLocale(next)
    }

    private fun hasDevanagari(text: String): Boolean =
        text.any { it in '\u0900'..'\u097F' }

    fun toggle(key: String, text: String, autoDetectLanguage: Boolean = true) {
        val cleaned = cleanForSpeech(text)
        if (cleaned.isBlank()) return
        if (_isSpeaking.value && _activeKey.value == key) {
            stop()
            return
        }
        play(key, cleaned, autoDetectLanguage)
    }

    fun play(key: String, text: String, autoDetectLanguage: Boolean = true) {
        val cleaned = cleanForSpeech(text)
        if (cleaned.isBlank()) return
        _activeKey.value = key
        if (isReady) {
            speakInternal(key, cleaned, autoDetectLanguage)
        } else {
            pendingText = cleaned
            pendingAutoDetect = autoDetectLanguage
        }
    }

    private fun speakInternal(key: String, text: String, autoDetectLanguage: Boolean) {
        val chunked = text.take(3800)
        runCatching {
            if (autoDetectLanguage && hasDevanagari(chunked) && _voiceLocale.value != VoiceLocale.HINDI) {
                val res = tts?.setLanguage(VoiceLocale.HINDI.locale)
                if (res == TextToSpeech.LANG_MISSING_DATA || res == TextToSpeech.LANG_NOT_SUPPORTED) {
                    applyLocale(_voiceLocale.value)
                }
            } else {
                applyLocale(_voiceLocale.value)
            }
            tts?.setSpeechRate(_speechRate.value)
            tts?.speak(chunked, TextToSpeech.QUEUE_FLUSH, null, key)
            _isSpeaking.value = true
        }.onFailure {
            _isSpeaking.value = false
            _activeKey.value = null
        }
    }

    fun setSpeed(rate: Float) {
        val clamped = rate.coerceIn(0.75f, 2.0f)
        _speechRate.value = clamped
        runCatching { tts?.setSpeechRate(clamped) }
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
        runCatching { tts?.stop() }
        _isSpeaking.value = false
        _activeKey.value = null
    }

    fun release() {
        onUtteranceComplete = null
        stop()
        runCatching { tts?.shutdown() }
        tts = null
    }

    private fun cleanForSpeech(raw: String): String = raw
        .replace("→", " gives ")
        .replace("×", " times ")
        .replace("÷", " divided by ")
        .replace("−", " minus ")
        .replace("²", " squared ")
        .replace("³", " cubed ")
        .replace("√", " square root of ")
        .replace("≥", " greater than or equal to ")
        .replace("≤", " less than or equal to ")
        .replace("≠", " not equal to ")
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
