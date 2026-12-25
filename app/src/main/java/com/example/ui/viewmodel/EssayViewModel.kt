package com.example.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.OfflineStudyEngine
import com.example.data.ai.GeminiStudyService
import com.example.data.local.EssayEntity
import com.example.data.local.ScholarRepository
import com.example.data.model.CitationStyle
import com.example.data.model.EssayFeedback
import com.example.data.model.EssayType
import com.example.data.model.PolishTone
import com.example.data.model.countWords
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import org.json.JSONArray
import org.json.JSONObject

private const val TAG = "EssayViewModel"

sealed interface EssayAiState {
    data object Idle : EssayAiState
    data class Working(val label: String) : EssayAiState
    data class StreamOutput(val title: String, val text: String, val kind: OutputKind) : EssayAiState
    data class FeedbackReady(val feedback: EssayFeedback) : EssayAiState
    data class Error(val message: String) : EssayAiState
}

enum class OutputKind { OUTLINE, POLISH, CITATION }

class EssayViewModel(
    private val repository: ScholarRepository,
    private val aiService: GeminiStudyService
) : ViewModel() {

    val essays: StateFlow<List<EssayEntity>> = repository.essays
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _activeEssay = MutableStateFlow<EssayEntity?>(null)
    val activeEssay: StateFlow<EssayEntity?> = _activeEssay.asStateFlow()

    private val _aiState = MutableStateFlow<EssayAiState>(EssayAiState.Idle)
    val aiState: StateFlow<EssayAiState> = _aiState.asStateFlow()

    private val _snackbarMessage = MutableStateFlow<String?>(null)
    val snackbarMessage: StateFlow<String?> = _snackbarMessage.asStateFlow()

    fun openEssay(essay: EssayEntity) {
        _activeEssay.value = essay
        _aiState.value = EssayAiState.Idle
    }

    fun createAndOpenEssay(
        title: String,
        type: EssayType,
        prompt: String,
        targetWords: Int
    ) {
        viewModelScope.launch {
            val entity = EssayEntity(
                title = title.trim().ifBlank { "Untitled Essay" },
                essayType = type.label,
                prompt = prompt.trim(),
                targetWords = targetWords.coerceIn(100, 10000)
            )
            val id = repository.saveEssay(entity)
            _activeEssay.value = entity.copy(id = id)
            _aiState.value = EssayAiState.Idle
        }
    }

    fun closeEditor() {
        _activeEssay.value = null
        _aiState.value = EssayAiState.Idle
    }

    fun saveEssay(essay: EssayEntity, showFeedback: Boolean = false) {
        viewModelScope.launch {
            val id = repository.saveEssay(essay)
            _activeEssay.value = essay.copy(id = id, updatedAt = System.currentTimeMillis())
            if (showFeedback) {
                _snackbarMessage.value = "Essay saved offline"
            }
        }
    }

    fun deleteEssay(essayId: Long) {
        viewModelScope.launch {
            repository.deleteEssay(essayId)
            if (_activeEssay.value?.id == essayId) {
                _activeEssay.value = null
            }
        }
    }

    fun clearAiState() {
        _aiState.value = EssayAiState.Idle
    }

    fun consumeSnackbar() {
        _snackbarMessage.value = null
    }

    fun loadSavedFeedback(essay: EssayEntity): EssayFeedback? {
        if (essay.lastFeedbackJson.isBlank()) return null
        return runCatching { parseFeedbackJson(essay.lastFeedbackJson) }.getOrNull()
    }

    fun generateOutline(essay: EssayEntity, isOnline: Boolean) {
        if (!isOnline) {
            val type = EssayType.entries.find { it.label == essay.essayType } ?: EssayType.ARGUMENTATIVE
            val outline = OfflineStudyEngine.buildOfflineOutline(
                title = essay.title,
                type = type,
                prompt = essay.prompt,
                thesis = essay.thesis,
                targetWords = essay.targetWords
            )
            saveEssay(essay.copy(outline = outline))
            _aiState.value = EssayAiState.StreamOutput("Offline Smart Outline", outline, OutputKind.OUTLINE)
            return
        }
        val type = EssayType.entries.find { it.label == essay.essayType } ?: EssayType.ARGUMENTATIVE
        viewModelScope.launch {
            _aiState.value = EssayAiState.Working("Structuring essay outline…")
            try {
                val output = aiService.streamEssayOutline(
                    title = essay.title,
                    essayType = type,
                    promptText = essay.prompt,
                    thesis = essay.thesis,
                    targetWords = essay.targetWords
                ) { partial ->
                    _aiState.value = EssayAiState.StreamOutput("AI Outline", partial, OutputKind.OUTLINE)
                }
                if (output.isNotBlank()) {
                    val updated = essay.copy(outline = output)
                    saveEssay(updated)
                    _aiState.value = EssayAiState.StreamOutput("AI Outline", output, OutputKind.OUTLINE)
                } else {
                    _aiState.value = EssayAiState.Error("Model returned an empty outline.")
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Outline generation timed out", e)
                _aiState.value = EssayAiState.Error("Outline generation timed out. Please try again.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Outline failed", e)
                _aiState.value = EssayAiState.Error(e.localizedMessage ?: "Failed to generate outline.")
            }
        }
    }

    fun reviewEssay(essay: EssayEntity, isOnline: Boolean) {
        if (countWords(essay.content) < 20) {
            _aiState.value = EssayAiState.Error("Write at least 20 words before requesting a rubric review.")
            return
        }
        if (!isOnline) {
            val feedback = OfflineStudyEngine.reviewOfflineEssay(
                title = essay.title,
                thesis = essay.thesis,
                content = essay.content,
                targetWords = essay.targetWords
            )
            saveEssay(essay.copy(lastFeedbackJson = encodeFeedbackJson(feedback)))
            _aiState.value = EssayAiState.FeedbackReady(feedback)
            return
        }
        val type = EssayType.entries.find { it.label == essay.essayType } ?: EssayType.ARGUMENTATIVE
        viewModelScope.launch {
            _aiState.value = EssayAiState.Working("Grading against academic rubric…")
            try {
                val feedback = aiService.reviewEssay(
                    title = essay.title,
                    essayType = type,
                    thesis = essay.thesis,
                    contentText = essay.content
                )
                val savedJson = encodeFeedbackJson(feedback)
                saveEssay(essay.copy(lastFeedbackJson = savedJson))
                _aiState.value = EssayAiState.FeedbackReady(feedback)
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Essay review timed out", e)
                _aiStatusError("Review timed out. Please try again.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Essay review failed", e)
                _aiStatusError(e.localizedMessage ?: "Failed to review essay.")
            }
        }
    }

    fun polishText(text: String, tone: PolishTone, isOnline: Boolean) {
        if (text.trim().length < 10) {
            _aiStatusError("Paste or write a sentence/paragraph to polish first.")
            return
        }
        if (!isOnline) {
            _aiStatusError("Connect to the internet to polish text with AI.")
            return
        }
        viewModelScope.launch {
            _aiState.value = EssayAiState.Working("Polishing (${tone.label})…")
            try {
                val output = aiService.streamPolishText(text.trim(), tone) { partial ->
                    _aiState.value = EssayAiState.StreamOutput("Polished Draft (${tone.label})", partial, OutputKind.POLISH)
                }
                if (output.isBlank()) {
                    _aiStatusError("Model returned empty text.")
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Polish timed out", e)
                _aiStatusError("Polish request timed out. Please try again.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Polish failed", e)
                _aiStatusError(e.localizedMessage ?: "Failed to polish text.")
            }
        }
    }

    fun formatCitation(sourceInfo: String, style: CitationStyle, isOnline: Boolean) {
        if (sourceInfo.isBlank()) return
        if (!isOnline) {
            _aiStatusError("Connect to the internet to format citations with AI.")
            return
        }
        viewModelScope.launch {
            _aiState.value = EssayAiState.Working("Formatting ${style.label} citation…")
            try {
                val output = aiService.streamCitation(sourceInfo.trim(), style) { partial ->
                    _aiState.value = EssayAiState.StreamOutput("${style.label} Citation", partial, OutputKind.CITATION)
                }
                if (output.isBlank()) {
                    _aiStatusError("Model returned an empty citation.")
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Citation timed out", e)
                _aiStatusError("Citation request timed out. Please try again.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Citation failed", e)
                _aiStatusError(e.localizedMessage ?: "Failed to format citation.")
            }
        }
    }

    private fun _aiStatusError(message: String) {
        _aiState.value = EssayAiState.Error(message)
    }

    private fun encodeFeedbackJson(f: EssayFeedback): String = JSONObject().apply {
        put("overallScore", f.overallScore)
        put("thesisScore", f.thesisScore)
        put("structureScore", f.structureScore)
        put("evidenceScore", f.evidenceScore)
        put("clarityScore", f.clarityScore)
        put("summary", f.summary)
        put("strengths", JSONArray(f.strengths))
        put("improvements", JSONArray(f.improvements))
        put("grammarTips", JSONArray(f.grammarTips))
    }.toString()

    private fun parseFeedbackJson(raw: String): EssayFeedback {
        val json = JSONObject(raw)
        fun arr(key: String): List<String> {
            val a = json.optJSONArray(key) ?: return emptyList()
            return (0 until a.length()).map { a.getString(it) }
        }
        return EssayFeedback(
            overallScore = json.optInt("overallScore", 0),
            thesisScore = json.optInt("thesisScore", 0),
            structureScore = json.optInt("structureScore", 0),
            evidenceScore = json.optInt("evidenceScore", 0),
            clarityScore = json.optInt("clarityScore", 0),
            summary = json.optString("summary", ""),
            strengths = arr("strengths"),
            improvements = arr("improvements"),
            grammarTips = arr("grammarTips")
        )
    }
}
