package com.example.ui.viewmodel

import android.graphics.Bitmap
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.OfflineStudyEngine
import com.example.data.ai.GeminiStudyService
import com.example.data.local.ChatMessageEntity
import com.example.data.local.ChatThreadEntity
import com.example.data.local.ScholarRepository
import com.example.data.local.StudyNoteEntity
import com.example.data.model.StudyMode
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

private const val TAG = "TutorViewModel"

sealed interface TutorStreamState {
    data object Idle : TutorStreamState
    data object Thinking : TutorStreamState
    data class Streaming(val partialText: String) : TutorStreamState
    data class Error(val message: String) : TutorStreamState
}

@OptIn(ExperimentalCoroutinesApi::class)
class TutorViewModel(
    private val repository: ScholarRepository,
    private val aiService: GeminiStudyService
) : ViewModel() {

    val threads: StateFlow<List<ChatThreadEntity>> = repository.chatThreads
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _activeThreadId = MutableStateFlow<Long?>(null)
    val activeThreadId: StateFlow<Long?> = _activeThreadId.asStateFlow()

    val messages: StateFlow<List<ChatMessageEntity>> = _activeThreadId
        .flatMapLatest { id ->
            if (id == null) flowOf(emptyList()) else repository.observeMessages(id)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _selectedMode = MutableStateFlow(StudyMode.EXPLAIN)
    val selectedMode: StateFlow<StudyMode> = _selectedMode.asStateFlow()

    private val _selectedSubject = MutableStateFlow("General")
    val selectedSubject: StateFlow<String> = _selectedSubject.asStateFlow()

    private val _attachedImage = MutableStateFlow<Bitmap?>(null)
    val attachedImage: StateFlow<Bitmap?> = _attachedImage.asStateFlow()

    private val _streamState = MutableStateFlow<TutorStreamState>(TutorStreamState.Idle)
    val streamState: StateFlow<TutorStreamState> = _streamState.asStateFlow()

    private val _snackbarMessage = MutableStateFlow<String?>(null)
    val snackbarMessage: StateFlow<String?> = _snackbarMessage.asStateFlow()

    fun selectMode(mode: StudyMode) {
        _selectedMode.value = mode
        val threadId = _activeThreadId.value ?: return
        viewModelScope.launch {
            repository.updateThreadConfig(threadId, mode.name, _selectedSubject.value)
        }
    }

    fun selectSubject(subject: String) {
        _selectedSubject.value = subject
        val threadId = _activeThreadId.value ?: return
        viewModelScope.launch {
            repository.updateThreadConfig(threadId, _selectedMode.value.name, subject)
        }
    }

    fun attachImage(bitmap: Bitmap?) {
        _attachedImage.value = bitmap
    }

    fun startNewThread() {
        _activeThreadId.value = null
        _streamState.value = TutorStreamState.Idle
        _attachedImage.value = null
    }

    fun openThread(thread: ChatThreadEntity) {
        _activeThreadId.value = thread.id
        _selectedSubject.value = thread.subject
        _selectedMode.value = StudyMode.entries.find { it.name == thread.mode } ?: StudyMode.EXPLAIN
        _streamState.value = TutorStreamState.Idle
    }

    fun deleteThread(threadId: Long) {
        viewModelScope.launch {
            repository.deleteThread(threadId)
            if (_activeThreadId.value == threadId) {
                _activeThreadId.value = null
            }
        }
    }

    fun clearError() {
        if (_streamState.value is TutorStreamState.Error) {
            _streamState.value = TutorStreamState.Idle
        }
    }

    fun consumeSnackbar() {
        _snackbarMessage.value = null
    }

    fun sendMessage(rawPrompt: String, isOnline: Boolean) {
        val trimmed = rawPrompt.trim()
        val image = _attachedImage.value
        if (trimmed.isEmpty() && image == null) return
        if (_streamState.value is TutorStreamState.Thinking ||
            _streamState.value is TutorStreamState.Streaming
        ) return

        val promptText = trimmed.ifEmpty { "Please inspect this image and help me study the concepts shown." }
        val mode = _selectedMode.value
        val subject = _selectedSubject.value

        if (!isOnline) {
            _attachedImage.value = null
            viewModelScope.launch {
                _streamState.value = TutorStreamState.Thinking
                val threadId = _activeThreadId.value ?: run {
                    val title = "[Offline] " + promptText.take(40).let { if (promptText.length > 40) "$it…" else it }
                    val newId = repository.createThread(title = title, subject = subject, mode = mode.name)
                    _activeThreadId.value = newId
                    newId
                }
                repository.addMessage(
                    threadId = threadId,
                    role = "user",
                    content = promptText,
                    hasImage = image != null
                )
                val notes = repository.notes.first()
                val cards = repository.allCards.first()
                val essays = repository.essays.first()
                val quizzes = repository.quizzes.first()
                val offlineAnswer = OfflineStudyEngine.answerOffline(
                    query = promptText,
                    mode = mode,
                    subject = subject,
                    notes = notes,
                    cards = cards,
                    essays = essays,
                    quizzes = quizzes
                ) + if (image != null) {
                    "\n\n*(Note: Photo vision scanning requires an internet connection; reconnect anytime to analyze the attached image.)*"
                } else ""
                repository.addMessage(threadId = threadId, role = "model", content = offlineAnswer)
                _streamState.value = TutorStreamState.Idle
            }
            return
        }

        _attachedImage.value = null

        viewModelScope.launch {
            _streamState.value = TutorStreamState.Thinking
            try {
                val threadId = _activeThreadId.value ?: run {
                    val title = promptText.take(48).let { if (promptText.length > 48) "$it…" else it }
                    val newId = repository.createThread(title = title, subject = subject, mode = mode.name)
                    _activeThreadId.value = newId
                    newId
                }

                val existingMessages = repository.getMessagesSnapshot(threadId)
                val historyPairs = existingMessages.map { it.role to it.content }

                repository.addMessage(
                    threadId = threadId,
                    role = "user",
                    content = promptText,
                    hasImage = image != null
                )

                val fullReply = aiService.streamTutorReply(
                    mode = mode,
                    subject = subject,
                    history = historyPairs,
                    userMessage = promptText,
                    image = image,
                    onChunk = { accumulated ->
                        _streamState.value = TutorStreamState.Streaming(accumulated)
                    }
                )

                if (fullReply.isNotBlank()) {
                    repository.addMessage(threadId = threadId, role = "model", content = fullReply)
                    val firstTitle = existingMessages.firstOrNull()?.content ?: promptText
                    repository.updateThreadMeta(
                        threadId = threadId,
                        title = firstTitle.take(48).let { if (firstTitle.length > 48) "$it…" else it }
                    )
                    _streamState.value = TutorStreamState.Idle
                } else {
                    _streamState.value = TutorStreamState.Error("The AI model returned an empty response. Please try again.")
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Tutor stream timed out", e)
                _streamState.value = TutorStreamState.Error("Request timed out. Check your connection and try again.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Tutor generation failed", e)
                _streamState.value = TutorStreamState.Error(
                    e.localizedMessage ?: "Could not reach AI Tutor. Please try again."
                )
            }
        }
    }

    fun saveReplyToNotes(content: String) {
        val subject = _selectedSubject.value
        val firstLine = content.lineSequence()
            .map { it.trim().trimStart('#', '-', '*', ' ') }
            .firstOrNull { it.isNotBlank() }
            ?: "Tutor Study Note"
        val title = firstLine.take(52).let { if (firstLine.length > 52) "$it…" else it }

        viewModelScope.launch {
            repository.saveNote(
                StudyNoteEntity(
                    title = title,
                    subject = subject,
                    content = content
                )
            )
            _snackbarMessage.value = "Saved to offline Study Notes"
        }
    }
}
