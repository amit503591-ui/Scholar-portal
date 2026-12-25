package com.example.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.OfflinePracticeBank
import com.example.data.OfflineStudyEngine
import com.example.data.ai.GeminiStudyService
import com.example.data.local.FlashcardDeckEntity
import com.example.data.local.FlashcardEntity
import com.example.data.local.QuizEntity
import com.example.data.local.QuizQuestionEntity
import com.example.data.local.ScholarRepository
import com.example.data.local.StudyNoteEntity
import com.example.data.model.GeneratedFlashcard
import com.example.data.model.GeneratedQuizQuestion
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

private const val TAG = "ExamPrepViewModel"

sealed interface PrepAiStatus {
    data object Idle : PrepAiStatus
    data class Generating(val label: String) : PrepAiStatus
    data class Error(val message: String) : PrepAiStatus
}

@OptIn(ExperimentalCoroutinesApi::class)
class ExamPrepViewModel(
    private val repository: ScholarRepository,
    private val aiService: GeminiStudyService
) : ViewModel() {

    val decks: StateFlow<List<FlashcardDeckEntity>> = repository.decks
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allCards: StateFlow<List<FlashcardEntity>> = repository.allCards
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val quizzes: StateFlow<List<QuizEntity>> = repository.quizzes
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val notes: StateFlow<List<StudyNoteEntity>> = repository.notes
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val studyActivity: StateFlow<List<com.example.data.local.StudyActivityEntity>> = repository.studyActivity
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val quizAttempts: StateFlow<List<com.example.data.local.QuizAttemptEntity>> = repository.quizAttempts
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _activeDeck = MutableStateFlow<FlashcardDeckEntity?>(null)
    val activeDeck: StateFlow<FlashcardDeckEntity?> = _activeDeck.asStateFlow()

    val activeDeckCards: StateFlow<List<FlashcardEntity>> = _activeDeck
        .flatMapLatest { deck ->
            if (deck == null) flowOf(emptyList()) else repository.observeCardsForDeck(deck.id)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _activeQuiz = MutableStateFlow<QuizEntity?>(null)
    val activeQuiz: StateFlow<QuizEntity?> = _activeQuiz.asStateFlow()

    val activeQuizQuestions: StateFlow<List<QuizQuestionEntity>> = _activeQuiz
        .flatMapLatest { quiz ->
            if (quiz == null) flowOf(emptyList()) else repository.observeQuestions(quiz.id)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _aiStatus = MutableStateFlow<PrepAiStatus>(PrepAiStatus.Idle)
    val aiStatus: StateFlow<PrepAiStatus> = _aiStatus.asStateFlow()

    private val _noteSummaryStreaming = MutableStateFlow("")
    val noteSummaryStreaming: StateFlow<String> = _noteSummaryStreaming.asStateFlow()

    private val _snackbarMessage = MutableStateFlow<String?>(null)
    val snackbarMessage: StateFlow<String?> = _snackbarMessage.asStateFlow()

    fun openDeck(deck: FlashcardDeckEntity) {
        _activeDeck.value = deck
    }

    fun closeDeck() {
        _activeDeck.value = null
    }

    fun openQuiz(quiz: QuizEntity) {
        _activeQuiz.value = quiz
    }

    fun closeQuiz() {
        _activeQuiz.value = null
    }

    fun clearAiStatus() {
        _aiStatus.value = PrepAiStatus.Idle
    }

    fun consumeSnackbar() {
        _snackbarMessage.value = null
    }

    fun setCardMastered(card: FlashcardEntity, mastered: Boolean) {
        viewModelScope.launch {
            repository.reviewCardSm2(card, if (mastered) 4 else 1)
        }
    }

    fun reviewCardSm2(card: FlashcardEntity, quality: Int) {
        viewModelScope.launch {
            repository.reviewCardSm2(card, quality)
        }
    }

    fun resetDeck(deckId: Long) {
        viewModelScope.launch {
            repository.resetDeckSm2(deckId)
            _snackbarMessage.value = "Deck spaced repetition reset"
        }
    }

    fun recordMockQuizAttempt(quiz: QuizEntity, result: com.example.data.model.MockQuizResult) {
        viewModelScope.launch {
            repository.recordQuizAttempt(
                com.example.data.local.QuizAttemptEntity(
                    quizId = quiz.id,
                    subject = quiz.subject,
                    correctCount = result.correct,
                    wrongCount = result.wrong,
                    skippedCount = result.skipped,
                    totalQuestions = result.total,
                    netScore = result.netScore,
                    accuracyPct = result.accuracyPct,
                    negativePenalty = result.negativePenalty
                )
            )
            _snackbarMessage.value = "Attempt saved (Net ${"%.2f".format(result.netScore)})"
        }
    }

    fun addManualCard(deckId: Long, front: String, back: String, hint: String) {
        if (front.isBlank() || back.isBlank()) return
        viewModelScope.launch {
            repository.addCardToDeck(deckId, front.trim(), back.trim(), hint.trim())
            _snackbarMessage.value = "Flashcard added offline"
        }
    }

    fun createManualDeck(title: String, subject: String, difficulty: String, firstFront: String, firstBack: String) {
        if (title.isBlank()) return
        viewModelScope.launch {
            val cards = if (firstFront.isNotBlank() && firstBack.isNotBlank()) {
                listOf(GeneratedFlashcard(firstFront.trim(), firstBack.trim(), ""))
            } else {
                listOf(
                    GeneratedFlashcard(
                        front = "Key concept for ${title.trim()}",
                        back = "Tap + Add Card to write your own answer offline.",
                        hint = "Starter card"
                    )
                )
            }
            val newId = repository.createDeckWithCards(title.trim(), subject, difficulty, cards)
            _activeDeck.value = FlashcardDeckEntity(
                id = newId,
                title = title.trim(),
                subject = subject,
                difficulty = difficulty
            )
            _snackbarMessage.value = "Deck saved offline"
        }
    }

    fun deleteDeck(deckId: Long) {
        viewModelScope.launch {
            repository.deleteDeck(deckId)
            if (_activeDeck.value?.id == deckId) _activeDeck.value = null
        }
    }

    fun deleteCard(cardId: Long) {
        viewModelScope.launch { repository.deleteCard(cardId) }
    }

    fun generateAiDeck(
        topic: String,
        subject: String,
        difficulty: String,
        count: Int,
        isOnline: Boolean,
        onComplete: () -> Unit = {}
    ) {
        if (topic.isBlank()) return
        if (!isOnline) {
            viewModelScope.launch {
                val cards = OfflinePracticeBank.generateFlashcards(topic.ifBlank { subject }, count)
                val newId = repository.createDeckWithCards(topic.trim(), subject, "$difficulty (Offline)", cards)
                _activeDeck.value = FlashcardDeckEntity(
                    id = newId,
                    title = topic.trim(),
                    subject = subject,
                    difficulty = "$difficulty (Offline)"
                )
                _snackbarMessage.value = "Offline Mode: built ${cards.size} cards from Study Vault"
                onComplete()
            }
            return
        }
        viewModelScope.launch {
            _aiStatus.value = PrepAiStatus.Generating("Creating $count flashcards…")
            try {
                val cards = aiService.generateFlashcards(topic.trim(), subject, difficulty, count)
                if (cards.isEmpty()) {
                    _aiStatus.value = PrepAiStatus.Error("Model returned no flashcards. Try a clearer topic.")
                    return@launch
                }
                val newId = repository.createDeckWithCards(topic.trim(), subject, difficulty, cards)
                _aiStatus.value = PrepAiStatus.Idle
                _activeDeck.value = FlashcardDeckEntity(
                    id = newId,
                    title = topic.trim(),
                    subject = subject,
                    difficulty = difficulty
                )
                _snackbarMessage.value = "Saved ${cards.size} cards for offline study"
                onComplete()
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Flashcard generation timed out", e)
                _aiStatus.value = PrepAiStatus.Error("Generation timed out. Please try again.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Flashcard generation failed", e)
                _aiStatus.value = PrepAiStatus.Error(e.localizedMessage ?: "Failed to generate flashcards.")
            }
        }
    }

    fun generateAiQuiz(
        topic: String,
        subject: String,
        difficulty: String,
        count: Int,
        isOnline: Boolean,
        onComplete: () -> Unit = {}
    ) {
        if (topic.isBlank()) return
        if (!isOnline) {
            viewModelScope.launch {
                val questions = OfflinePracticeBank.generateQuizQuestions(topic.ifBlank { subject }, count)
                val newId = repository.createQuizWithQuestions(topic.trim(), subject, "$difficulty (Offline)", questions)
                _activeQuiz.value = QuizEntity(
                    id = newId,
                    title = topic.trim(),
                    subject = subject,
                    difficulty = "$difficulty (Offline)",
                    totalQuestions = questions.size
                )
                _snackbarMessage.value = "Offline Mode: built ${questions.size}-question quiz"
                onComplete()
            }
            return
        }
        viewModelScope.launch {
            _aiStatus.value = PrepAiStatus.Generating("Building $count exam questions…")
            try {
                val questions = aiService.generateQuiz(topic.trim(), subject, difficulty, count)
                if (questions.isEmpty()) {
                    _aiStatus.value = PrepAiStatus.Error("Model returned no questions. Please try again.")
                    return@launch
                }
                val newId = repository.createQuizWithQuestions(topic.trim(), subject, difficulty, questions)
                _aiStatus.value = PrepAiStatus.Idle
                _activeQuiz.value = QuizEntity(
                    id = newId,
                    title = topic.trim(),
                    subject = subject,
                    difficulty = difficulty,
                    totalQuestions = questions.size
                )
                _snackbarMessage.value = "Quiz saved offline (${questions.size} questions)"
                onComplete()
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Quiz generation timed out", e)
                _aiStatus.value = PrepAiStatus.Error("Quiz generation timed out. Please try again.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Quiz generation failed", e)
                _aiStatus.value = PrepAiStatus.Error(e.localizedMessage ?: "Failed to generate quiz.")
            }
        }
    }

    fun recordQuizScore(quizId: Long, score: Int) {
        viewModelScope.launch {
            repository.recordQuizScore(quizId, score)
        }
    }

    fun deleteQuiz(quizId: Long) {
        viewModelScope.launch {
            repository.deleteQuiz(quizId)
            if (_activeQuiz.value?.id == quizId) _activeQuiz.value = null
        }
    }

    fun saveNote(note: StudyNoteEntity) {
        if (note.title.isBlank() && note.content.isBlank()) return
        viewModelScope.launch {
            repository.saveNote(
                note.copy(
                    title = note.title.trim().ifBlank { "Untitled Note" },
                    content = note.content.trim()
                )
            )
            _snackbarMessage.value = "Note saved offline"
        }
    }

    fun togglePinNote(note: StudyNoteEntity) {
        viewModelScope.launch {
            repository.saveNote(note.copy(isPinned = !note.isPinned))
        }
    }

    fun deleteNote(noteId: Long) {
        viewModelScope.launch {
            repository.deleteNote(noteId)
        }
    }

    fun summarizeNote(note: StudyNoteEntity, isOnline: Boolean) {
        if (note.content.isBlank()) return
        if (!isOnline) {
            viewModelScope.launch {
                val offlineSummary = OfflineStudyEngine.summarizeOffline(note.title, note.content)
                _noteSummaryStreaming.value = offlineSummary
                repository.saveNote(note.copy(summary = offlineSummary))
                _snackbarMessage.value = "Offline summary saved"
            }
            return
        }
        viewModelScope.launch {
            _aiStatus.value = PrepAiStatus.Generating("Summarizing note…")
            _noteSummaryStreaming.value = ""
            try {
                val summary = aiService.streamSummary(note.title, note.content) { partial ->
                    _noteSummaryStreaming.value = partial
                }
                if (summary.isNotBlank()) {
                    repository.saveNote(note.copy(summary = summary))
                    _aiStatus.value = PrepAiStatus.Idle
                    _snackbarMessage.value = "Summary saved for offline review"
                } else {
                    _aiStatus.value = PrepAiStatus.Error("Model returned an empty summary.")
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Note summary timed out", e)
                _aiStatus.value = PrepAiStatus.Error("Summary timed out. Please try again.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Note summary failed", e)
                _aiStatus.value = PrepAiStatus.Error(e.localizedMessage ?: "Failed to summarize note.")
            }
        }
    }
}
