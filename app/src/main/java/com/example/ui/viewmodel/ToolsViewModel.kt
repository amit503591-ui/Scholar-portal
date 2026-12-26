package com.example.ui.viewmodel

import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core.DocumentExtractor
import com.example.core.ReminderScheduler
import com.example.core.ScholarDeskWidgetProvider
import com.example.core.loadScaledBitmap
import com.example.data.DownloadableSubjectPack
import com.example.data.OfflinePracticeBank
import com.example.data.OfflineStudyEngine
import com.example.data.SubjectPackStore
import com.example.data.ai.GeminiStudyService
import com.example.data.cloud.CloudSharedDeck
import com.example.data.cloud.CloudStudyGroup
import com.example.data.cloud.CloudSyncRepository
import com.example.data.local.CurrentAffairsEntity
import com.example.data.local.ExamEventEntity
import com.example.data.local.FlashcardDeckEntity
import com.example.data.local.FlashcardEntity
import com.example.data.local.InterviewSessionEntity
import com.example.data.local.MistakeItemEntity
import com.example.data.local.OmrReportEntity
import com.example.data.local.QuizAttemptEntity
import com.example.data.local.QuizEntity
import com.example.data.model.EvaluatedQuestionItem
import java.io.File
import com.example.data.local.ScholarRepository
import com.example.data.local.StudyNoteEntity
import com.example.data.local.SyllabusItemEntity
import com.example.data.model.AiFactCardResult
import com.example.data.model.CurrentAffairsDigestResult
import com.example.data.model.CurrentAffairsItem
import com.example.data.model.GeneratedFlashcard
import com.example.data.model.HandwrittenEvaluationResult
import com.example.data.model.InterviewFeedbackResult
import com.example.data.model.PaperOmrEvaluationResult
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private const val TAG = "ToolsViewModel"

sealed interface ToolStatus {
    data object Idle : ToolStatus
    data class Loading(val label: String) : ToolStatus
    data class Error(val message: String) : ToolStatus
}

@OptIn(ExperimentalCoroutinesApi::class)
class ToolsViewModel(
    private val repository: ScholarRepository,
    private val cloudRepo: CloudSyncRepository,
    private val aiService: GeminiStudyService
) : ViewModel() {

    val currentAffairs: StateFlow<List<CurrentAffairsEntity>> = repository.currentAffairs
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val examEvents: StateFlow<List<ExamEventEntity>> = repository.examEvents
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val syllabusItems: StateFlow<List<SyllabusItemEntity>> = repository.syllabusItems
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val interviewSessions: StateFlow<List<InterviewSessionEntity>> = repository.interviewSessions
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val decksForSharing: StateFlow<List<FlashcardDeckEntity>> = repository.decks
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allCardsForSharing: StateFlow<List<FlashcardEntity>> = repository.allCards
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val mistakes: StateFlow<List<MistakeItemEntity>> = repository.mistakes
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val omrReports: StateFlow<List<OmrReportEntity>> = repository.omrReports
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val studyNotes: StateFlow<List<StudyNoteEntity>> = repository.notes
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val quizAttempts: StateFlow<List<QuizAttemptEntity>> = repository.quizAttempts
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val studyActivity: StateFlow<List<com.example.data.local.StudyActivityEntity>> = repository.studyActivity
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _downloadingPackId = MutableStateFlow<String?>(null)
    val downloadingPackId: StateFlow<String?> = _downloadingPackId.asStateFlow()

    private val _installedPackIds = MutableStateFlow<Set<String>>(emptySet())
    val installedPackIds: StateFlow<Set<String>> = _installedPackIds.asStateFlow()

    // --- Status & Snackbar ---
    private val _status = MutableStateFlow<ToolStatus>(ToolStatus.Idle)
    val status: StateFlow<ToolStatus> = _status.asStateFlow()

    private val _snackbarMessage = MutableStateFlow<String?>(null)
    val snackbarMessage: StateFlow<String?> = _snackbarMessage.asStateFlow()

    fun consumeSnackbar() { _snackbarMessage.value = null }
    fun clearError() { if (_status.value is ToolStatus.Error) _status.value = ToolStatus.Idle }

    // --- Current Affairs Digest ---
    fun generateCurrentAffairs(examFocus: String, isOnline: Boolean) {
        if (!isOnline) {
            _status.value = ToolStatus.Error("You're offline. Saved briefings remain readable below.")
            return
        }
        viewModelScope.launch {
            _status.value = ToolStatus.Loading("Preparing exam briefing…")
            try {
                val result = aiService.generateCurrentAffairsDigest(examFocus.ifBlank { "UPSC, SSC & Banking" })
                val dateKey = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
                val itemsJson = JSONArray().apply {
                    result.items.forEach {
                        put(
                            JSONObject()
                                .put("category", it.category)
                                .put("headline", it.headline)
                                .put("keyPoints", it.keyPoints)
                                .put("examTakeaway", it.examTakeaway)
                        )
                    }
                }.toString()
                repository.saveCurrentAffairs(
                    CurrentAffairsEntity(
                        dateKey = dateKey,
                        title = result.title,
                        examFocus = examFocus.ifBlank { "General Competitive" },
                        itemsJson = JSONObject()
                            .put("overview", result.overview)
                            .put("items", JSONArray(itemsJson))
                            .toString()
                    )
                )
                _status.value = ToolStatus.Idle
                _snackbarMessage.value = "Daily briefing saved offline"
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Affairs digest timed out", e)
                _status.value = ToolStatus.Error("Request timed out. Please retry.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Affairs digest failed", e)
                _status.value = ToolStatus.Error(e.localizedMessage ?: "Failed to generate briefing.")
            }
        }
    }

    fun decodeCurrentAffairs(entity: CurrentAffairsEntity): CurrentAffairsDigestResult {
        return runCatching {
            val root = JSONObject(entity.itemsJson)
            val arr = root.optJSONArray("items") ?: JSONArray()
            val items = (0 until arr.length()).map { i ->
                val o = arr.getJSONObject(i)
                CurrentAffairsItem(
                    category = o.optString("category"),
                    headline = o.optString("headline"),
                    keyPoints = o.optString("keyPoints"),
                    examTakeaway = o.optString("examTakeaway")
                )
            }
            CurrentAffairsDigestResult(entity.title, root.optString("overview"), items)
        }.getOrElse { CurrentAffairsDigestResult(entity.title, "", emptyList()) }
    }

    fun deleteCurrentAffairs(id: Long) {
        viewModelScope.launch { repository.deleteCurrentAffairs(id) }
    }

    // --- Exam Calendar & Local Reminders ---
    fun addExamEvent(
        context: Context,
        jobId: String,
        examName: String,
        eventType: String,
        eventDateMillis: Long,
        notes: String,
        enableReminder: Boolean
    ) {
        if (examName.isBlank()) return
        viewModelScope.launch {
            val id = repository.saveExamEvent(
                ExamEventEntity(
                    jobId = jobId,
                    examName = examName.trim(),
                    eventType = eventType,
                    eventDateMillis = eventDateMillis,
                    notes = notes.trim(),
                    reminderEnabled = enableReminder
                )
            )
            if (enableReminder) {
                ReminderScheduler.scheduleReminder(context, id, examName.trim(), eventType, eventDateMillis)
            }
            if (eventDateMillis >= System.currentTimeMillis() - 86_400_000L) {
                ScholarDeskWidgetProvider.updateWidgetExamCountdown(context, examName.trim(), eventDateMillis)
            }
            _snackbarMessage.value = if (enableReminder) "Event & 1-day-before reminder saved" else "Event saved"
        }
    }

    fun updateExamEvent(
        context: Context,
        eventId: Long,
        jobId: String,
        examName: String,
        eventType: String,
        eventDateMillis: Long,
        notes: String,
        enableReminder: Boolean
    ) {
        if (examName.isBlank()) return
        viewModelScope.launch {
            ReminderScheduler.cancelReminder(context, eventId)
            repository.saveExamEvent(
                ExamEventEntity(
                    id = eventId,
                    jobId = jobId,
                    examName = examName.trim(),
                    eventType = eventType,
                    eventDateMillis = eventDateMillis,
                    notes = notes.trim(),
                    reminderEnabled = enableReminder
                )
            )
            if (enableReminder) {
                ReminderScheduler.scheduleReminder(context, eventId, examName.trim(), eventType, eventDateMillis)
            }
            if (eventDateMillis >= System.currentTimeMillis() - 86_400_000L) {
                ScholarDeskWidgetProvider.updateWidgetExamCountdown(context, examName.trim(), eventDateMillis)
            } else {
                ScholarDeskWidgetProvider.refreshAllWidgets(context)
            }
            _snackbarMessage.value = if (enableReminder) "Updated & 1-day-before alert rescheduled" else "Event updated"
        }
    }

    fun deleteExamEvent(context: Context, eventId: Long) {
        viewModelScope.launch {
            ReminderScheduler.cancelReminder(context, eventId)
            repository.deleteExamEvent(eventId)
            ScholarDeskWidgetProvider.refreshAllWidgets(context)
            _snackbarMessage.value = "Event removed"
        }
    }

    // --- Syllabus Coverage Tracker ---
    fun importSyllabusFromUri(context: Context, uri: Uri, examTitle: String, isOnline: Boolean) {
        if (!isOnline) {
            _status.value = ToolStatus.Error("Connect to extract topics from a PDF/DOCX syllabus, or add topics manually.")
            return
        }
        viewModelScope.launch {
            _status.value = ToolStatus.Loading("Reading syllabus file…")
            try {
                val extracted = DocumentExtractor.extractFromUri(context, uri)
                val source = extracted.getOrElse { throw it }
                _status.value = ToolStatus.Loading("Extracting structured topics…")
                val topics = aiService.extractSyllabusTopics(listOf(source), examTitle)
                if (topics.isEmpty()) {
                    _status.value = ToolStatus.Error("No syllabus topics found in this document.")
                    return@launch
                }
                val cleanExam = examTitle.trim().ifBlank { source.name.substringBeforeLast('.').take(40) }
                repository.saveSyllabusItems(
                    topics.map {
                        SyllabusItemEntity(
                            examTitle = cleanExam,
                            moduleName = it.moduleName,
                            topicName = it.topicName,
                            priority = it.priority
                        )
                    }
                )
                _status.value = ToolStatus.Idle
                _snackbarMessage.value = "Added ${topics.size} syllabus topics"
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Syllabus import failed", e)
                _status.value = ToolStatus.Error(e.localizedMessage ?: "Failed to import syllabus.")
            }
        }
    }

    fun addManualSyllabusTopic(examTitle: String, moduleName: String, topicName: String, priority: String) {
        if (topicName.isBlank()) return
        viewModelScope.launch {
            repository.saveSyllabusItems(
                listOf(
                    SyllabusItemEntity(
                        examTitle = examTitle.trim().ifBlank { "My Exam Syllabus" },
                        moduleName = moduleName.trim().ifBlank { "General" },
                        topicName = topicName.trim(),
                        priority = priority
                    )
                )
            )
            _snackbarMessage.value = "Topic added offline"
        }
    }

    fun toggleSyllabusTopic(item: SyllabusItemEntity) {
        viewModelScope.launch {
            repository.setSyllabusItemCompleted(item.id, !item.isCompleted)
            if (!item.isCompleted) repository.logDailyActivity(reviews = 1)
        }
    }

    fun deleteSyllabusTopic(id: Long) {
        viewModelScope.launch { repository.deleteSyllabusItem(id) }
    }

    // --- Handwritten Notes & Answer Scanner ---
    private val _scanResult = MutableStateFlow<HandwrittenEvaluationResult?>(null)
    val scanResult: StateFlow<HandwrittenEvaluationResult?> = _scanResult.asStateFlow()

    fun scanHandwritten(bitmap: Bitmap, mode: String, questionPrompt: String, isOnline: Boolean) {
        if (!isOnline) {
            _status.value = ToolStatus.Error("Connect to analyze handwritten photos with AI vision.")
            return
        }
        viewModelScope.launch {
            _status.value = ToolStatus.Loading(
                if (mode == "GRADE") "Reading & grading answer…" else "Transcribing notes & formulas…"
            )
            try {
                _scanResult.value = aiService.scanHandwrittenOrGradeAnswer(bitmap, mode, questionPrompt)
                _status.value = ToolStatus.Idle
                repository.logDailyActivity(reviews = 1)
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Handwriting scan timed out", e)
                _status.value = ToolStatus.Error("Scan timed out. Try a clearer photo.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Handwriting scan failed", e)
                _status.value = ToolStatus.Error(e.localizedMessage ?: "Failed to analyze photo.")
            }
        }
    }

    fun saveScanToNotes(result: HandwrittenEvaluationResult, title: String) {
        val body = buildString {
            appendLine(result.extractedText)
            if (result.improvedVersion.isNotBlank()) {
                appendLine()
                appendLine("--- Cleaned / Improved Version ---")
                append(result.improvedVersion)
            }
        }
        viewModelScope.launch {
            repository.saveNote(
                StudyNoteEntity(
                    title = title.trim().ifBlank { "Scanned Study Note" },
                    subject = "General",
                    content = body,
                    summary = result.summary
                )
            )
            _snackbarMessage.value = "Saved to offline Study Notes"
        }
    }

    // --- Voice Interview / Viva Coach ---
    private val _activeInterviewQuestion = MutableStateFlow("")
    val activeInterviewQuestion: StateFlow<String> = _activeInterviewQuestion.asStateFlow()

    private val _interviewFeedback = MutableStateFlow<InterviewFeedbackResult?>(null)
    val interviewFeedback: StateFlow<InterviewFeedbackResult?> = _interviewFeedback.asStateFlow()

    fun generateInterviewQuestion(track: String, topic: String, isOnline: Boolean) {
        if (!isOnline) {
            _status.value = ToolStatus.Error("Connect to generate a live panel question.")
            return
        }
        viewModelScope.launch {
            _status.value = ToolStatus.Loading("Preparing panel question…")
            _interviewFeedback.value = null
            try {
                _activeInterviewQuestion.value = aiService.generateInterviewQuestion(track, topic)
                _status.value = ToolStatus.Idle
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Interview question failed", e)
                _status.value = ToolStatus.Error(e.localizedMessage ?: "Could not generate question.")
            }
        }
    }

    fun evaluateInterviewAnswer(track: String, question: String, answerText: String, isOnline: Boolean) {
        if (answerText.isBlank()) {
            _status.value = ToolStatus.Error("Speak or type your answer first.")
            return
        }
        if (!isOnline) {
            _status.value = ToolStatus.Error("Connect to get AI panel feedback.")
            return
        }
        viewModelScope.launch {
            _status.value = ToolStatus.Loading("Scoring your answer…")
            try {
                val fb = aiService.evaluateInterviewAnswer(track, question, answerText)
                _interviewFeedback.value = fb
                val fbJson = JSONObject()
                    .put("overallScore", fb.overallScore)
                    .put("clarityScore", fb.clarityScore)
                    .put("structureScore", fb.structureScore)
                    .put("depthScore", fb.depthScore)
                    .put("confidenceScore", fb.confidenceScore)
                    .put("summary", fb.summary)
                    .put("strengths", JSONArray(fb.strengths))
                    .put("improvements", JSONArray(fb.improvements))
                    .put("sampleStrongAnswer", fb.sampleStrongAnswer)
                    .toString()
                repository.saveInterviewSession(
                    InterviewSessionEntity(
                        track = track,
                        question = question,
                        answerText = answerText,
                        overallScore = fb.overallScore,
                        feedbackJson = fbJson
                    )
                )
                repository.logDailyActivity(reviews = 1)
                _status.value = ToolStatus.Idle
                _snackbarMessage.value = "Session saved offline (${fb.overallScore}/100)"
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Interview evaluation failed", e)
                _status.value = ToolStatus.Error(e.localizedMessage ?: "Failed to evaluate answer.")
            }
        }
    }

    fun deleteInterviewSession(id: Long) {
        viewModelScope.launch { repository.deleteInterviewSession(id) }
    }

    // --- Study Groups & Shared Decks (Firestore — Optional Sign-In) ---
    val myStudyGroups: StateFlow<List<CloudStudyGroup>> = cloudRepo.observeMyStudyGroups()
        .catch { err ->
            val fsErr = generateSequence(err) { it.cause }.filterIsInstance<FirebaseFirestoreException>().firstOrNull()
            if (fsErr == null && err is CancellationException) throw err
            Log.w(TAG, "Study groups listener error", fsErr ?: err)
            emit(emptyList())
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _selectedGroupId = MutableStateFlow<String?>(null)
    val selectedGroupId: StateFlow<String?> = _selectedGroupId.asStateFlow()

    val sharedDecks: StateFlow<List<CloudSharedDeck>> = _selectedGroupId
        .flatMapLatest { groupId ->
            if (groupId.isNullOrBlank()) flowOf(emptyList())
            else cloudRepo.observeSharedDecks(groupId).catch { err ->
                val fsErr = generateSequence(err) { it.cause }.filterIsInstance<FirebaseFirestoreException>().firstOrNull()
                if (fsErr == null && err is CancellationException) throw err
                Log.w(TAG, "Shared decks listener error", fsErr ?: err)
                emit(emptyList())
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun selectGroup(groupId: String?) {
        _selectedGroupId.value = groupId
    }

    fun createStudyGroup(name: String, code: String) {
        if (name.isBlank() || code.isBlank()) return
        viewModelScope.launch {
            _status.value = ToolStatus.Loading("Creating group…")
            val res = cloudRepo.createStudyGroup(name, code)
            _status.value = ToolStatus.Idle
            res.fold(
                onSuccess = { grp ->
                    _selectedGroupId.value = grp.joinCode
                    _snackbarMessage.value = "Group created! Share code ${grp.joinCode}"
                },
                onFailure = { err ->
                    _status.value = ToolStatus.Error(err.localizedMessage ?: "Failed to create group.")
                }
            )
        }
    }

    fun joinStudyGroup(code: String) {
        if (code.isBlank()) return
        viewModelScope.launch {
            _status.value = ToolStatus.Loading("Joining group…")
            val res = cloudRepo.joinStudyGroupByCode(code)
            _status.value = ToolStatus.Idle
            res.fold(
                onSuccess = { grpName ->
                    val normalized = code.trim().uppercase().replace(Regex("[^A-Z0-9_-]"), "").take(16)
                    _selectedGroupId.value = normalized
                    _snackbarMessage.value = "Joined $grpName"
                },
                onFailure = { err ->
                    _status.value = ToolStatus.Error(err.localizedMessage ?: "Could not join group.")
                }
            )
        }
    }

    fun leaveStudyGroup(groupId: String) {
        viewModelScope.launch {
            cloudRepo.leaveStudyGroup(groupId)
            if (_selectedGroupId.value == groupId) _selectedGroupId.value = null
            _snackbarMessage.value = "Left study group"
        }
    }

    fun shareDeckToSelectedGroup(deck: FlashcardDeckEntity, cards: List<FlashcardEntity>) {
        val groupId = _selectedGroupId.value ?: return
        val payload = cards.map {
            mapOf("front" to it.front, "back" to it.back, "hint" to it.hint)
        }
        viewModelScope.launch {
            val res = cloudRepo.shareDeckToGroup(groupId, deck.title, deck.subject, payload)
            _snackbarMessage.value = if (res.isSuccess) "Shared '${deck.title}' to group"
            else res.exceptionOrNull()?.localizedMessage ?: "Failed to share deck"
        }
    }

    fun importSharedDeckOffline(sharedDeck: CloudSharedDeck) {
        val genCards = sharedDeck.cards.mapNotNull { map ->
            val f = map["front"].orEmpty().trim()
            val b = map["back"].orEmpty().trim()
            if (f.isBlank() || b.isBlank()) null
            else GeneratedFlashcard(front = f, back = b, hint = map["hint"].orEmpty().trim())
        }
        if (genCards.isEmpty()) return
        viewModelScope.launch {
            repository.createDeckWithCards(
                title = sharedDeck.title,
                subject = sharedDeck.subject,
                difficulty = "Shared",
                cards = genCards
            )
            _snackbarMessage.value = "Imported '${sharedDeck.title}' (${genCards.size} cards) offline!"
        }
    }

    fun deleteSharedDeck(groupId: String, deckId: String) {
        viewModelScope.launch {
            cloudRepo.deleteSharedDeck(groupId, deckId)
            _snackbarMessage.value = "Removed shared deck"
        }
    }

    // --- Question Paper Solver & OMR Answer Sheet Evaluator ---
    private val _omrResult = MutableStateFlow<PaperOmrEvaluationResult?>(null)
    val omrResult: StateFlow<PaperOmrEvaluationResult?> = _omrResult.asStateFlow()

    fun clearOmrResult() {
        _omrResult.value = null
    }

    fun extractDocumentTextForOmr(
        context: Context,
        uri: Uri,
        onExtracted: (text: String, fileName: String) -> Unit,
        onPdfLoaded: (pdfFile: File, pageCount: Int, fileName: String) -> Unit = { _, _, _ -> }
    ) {
        viewModelScope.launch {
            _status.value = ToolStatus.Loading("Reading document…")
            try {
                val mime = context.contentResolver.getType(uri).orEmpty().lowercase()
                val lastSeg = uri.lastPathSegment.orEmpty().lowercase()
                if (mime.contains("pdf") || lastSeg.endsWith(".pdf")) {
                    val copied = DocumentExtractor.copyPdfUriToCache(context, uri).getOrElse { throw it }
                    _status.value = ToolStatus.Idle
                    val name = uri.lastPathSegment?.substringAfterLast('/')?.take(48).orEmpty().ifBlank { "Question_Paper.pdf" }
                    onPdfLoaded(copied.first, copied.second, name)
                    _snackbarMessage.value = "Loaded PDF (${copied.second} pages ready for batch scan)"
                    return@launch
                }
                val res = DocumentExtractor.extractFromUri(context, uri)
                val source = res.getOrElse { throw it }
                _status.value = ToolStatus.Idle
                if (source.extractedText.isBlank()) {
                    _snackbarMessage.value = "No selectable text found. Add photo pages instead."
                } else {
                    onExtracted(source.extractedText, source.name)
                    _snackbarMessage.value = "Loaded text from ${source.name}"
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "OMR document extraction failed", e)
                _status.value = ToolStatus.Error(e.localizedMessage ?: "Failed to read file.")
            }
        }
    }

    fun fetchOmrPaperFromUrl(
        context: Context,
        rawUrl: String,
        isOnline: Boolean,
        onTextLoaded: (text: String, fileName: String) -> Unit,
        onPdfLoaded: (pdfFile: File, pageCount: Int, fileName: String) -> Unit
    ) {
        if (!isOnline) {
            _status.value = ToolStatus.Error("Connect to internet to fetch a question paper from a web link.")
            return
        }
        if (rawUrl.isBlank()) {
            _status.value = ToolStatus.Error("Paste a PDF, DOCX, TXT, or webpage link first.")
            return
        }
        viewModelScope.launch {
            _status.value = ToolStatus.Loading("Fetching paper from link…")
            try {
                val payload = DocumentExtractor.fetchPaperFromUrl(context, rawUrl).getOrElse { throw it }
                _status.value = ToolStatus.Idle
                if (payload.cachedPdfFile != null && payload.pdfPageCount > 0) {
                    onPdfLoaded(payload.cachedPdfFile, payload.pdfPageCount, payload.displayName)
                    _snackbarMessage.value = "Downloaded ${payload.displayName} (${payload.pdfPageCount} pages)"
                } else {
                    onTextLoaded(payload.extractedText, payload.displayName)
                    _snackbarMessage.value = "Loaded ${payload.extractedText.length} chars from ${payload.displayName}"
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "URL paper fetch failed", e)
                _status.value = ToolStatus.Error(e.localizedMessage ?: "Could not fetch paper from link.")
            }
        }
    }

    fun evaluatePaperOrOmrBatched(
        context: Context,
        mode: String,
        questionUris: List<Uri>,
        cachedPdfFile: File?,
        pdfPageCount: Int,
        omrSheetImage: Bitmap?,
        questionOrKeyText: String,
        studentResponsesText: String,
        examTitle: String,
        positiveMarks: Float,
        negativeMarks: Float,
        isOnline: Boolean
    ) {
        val safePos = positiveMarks.coerceAtLeast(0f)
        val safeNeg = negativeMarks.coerceAtLeast(0f)

        // 100% Offline Answer-Key Text Check when offline (or when no photo/PDF given)
        val hasVisualSource = questionUris.isNotEmpty() || cachedPdfFile != null || omrSheetImage != null
        if (!isOnline || (mode == "CHECK_OMR" && omrSheetImage == null && studentResponsesText.isNotBlank() && questionOrKeyText.isNotBlank())) {
            if (mode == "CHECK_OMR" && questionOrKeyText.isNotBlank() && studentResponsesText.isNotBlank()) {
                val offlineResult = OfflineStudyEngine.evaluateOmrOfflineFromText(
                    answerKeyText = questionOrKeyText,
                    studentResponsesText = studentResponsesText,
                    examTitle = examTitle,
                    positiveMarks = safePos,
                    negativeMarks = safeNeg
                )
                if (offlineResult != null) {
                    _omrResult.value = offlineResult
                    _status.value = ToolStatus.Idle
                    viewModelScope.launch {
                        repository.logDailyActivity(reviews = 1)
                        saveOmrResultHistoryInternal(offlineResult, "CHECK_OMR")
                    }
                    _snackbarMessage.value = "Offline Score: ${String.format(Locale.US, "%.2f", offlineResult.finalScore)} / ${String.format(Locale.US, "%.2f", offlineResult.maxMarks)}"
                    return
                }
            }
            if (!isOnline) {
                _status.value = ToolStatus.Error(
                    "Offline Mode: paste Answer Key (e.g. 1:A, 2:B) AND Student Responses (e.g. 1:A, 2:C) to score 100% offline, or reconnect to scan photos/PDFs."
                )
                return
            }
        }

        if (!hasVisualSource && questionOrKeyText.isBlank()) {
            _status.value = ToolStatus.Error("Add question paper photos (up to 60), a PDF/link, or paste text/key.")
            return
        }
        if (mode == "CHECK_OMR" && omrSheetImage == null && studentResponsesText.isBlank()) {
            _status.value = ToolStatus.Error("Upload the student's OMR photo or paste marked answers (e.g. 1:A, 2:C).")
            return
        }

        viewModelScope.launch {
            val batchSize = 4
            val mergedByNum = linkedMapOf<Int, EvaluatedQuestionItem>()
            val summaries = mutableListOf<String>()
            var resolvedTitle = examTitle.trim()

            try {
                // 1) Process uploaded photo URIs in safe memory-recycled batches of 4
                if (questionUris.isNotEmpty()) {
                    val chunks = questionUris.take(60).chunked(batchSize)
                    chunks.forEachIndexed { idx, uriBatch ->
                        val startPage = idx * batchSize + 1
                        val endPage = startPage + uriBatch.size - 1
                        _status.value = ToolStatus.Loading(
                            "Scanning photos $startPage–$endPage of ${questionUris.size.coerceAtMost(60)}…"
                        )
                        val loaded = uriBatch.mapNotNull { loadScaledBitmap(context, it, maxDimension = 1200) }
                        try {
                            if (loaded.isNotEmpty()) {
                                val res = aiService.evaluatePaperOrOmr(
                                    mode = mode,
                                    questionImages = loaded,
                                    omrSheetImage = omrSheetImage,
                                    questionOrKeyText = if (idx == 0) questionOrKeyText else "",
                                    examTitle = resolvedTitle,
                                    positiveMarks = safePos,
                                    negativeMarks = safeNeg,
                                    batchLabel = "Photo pages $startPage–$endPage of ${questionUris.size.coerceAtMost(60)}"
                                )
                                if (resolvedTitle.isBlank() && res.examTitle.isNotBlank()) resolvedTitle = res.examTitle
                                if (res.summary.isNotBlank()) summaries.add(res.summary)
                                res.items.forEach { item -> mergedByNum[item.questionNumber] = item }
                            }
                        } finally {
                            loaded.forEach { if (!it.isRecycled) it.recycle() }
                        }
                    }
                }

                // 2) Process fetched/local PDF pages in batches of 4 (up to 60 pages!)
                if (cachedPdfFile != null && pdfPageCount > 0) {
                    val totalPages = pdfPageCount.coerceAtMost(60)
                    var start = 0
                    while (start < totalPages) {
                        val take = batchSize.coerceAtMost(totalPages - start)
                        _status.value = ToolStatus.Loading(
                            "Scanning PDF pages ${start + 1}–${start + take} of $totalPages…"
                        )
                        val pageBmps = DocumentExtractor.renderPdfPageBatch(cachedPdfFile, start, take, maxSide = 1150f)
                        try {
                            if (pageBmps.isNotEmpty()) {
                                val res = aiService.evaluatePaperOrOmr(
                                    mode = mode,
                                    questionImages = pageBmps,
                                    omrSheetImage = omrSheetImage,
                                    questionOrKeyText = if (start == 0 && questionUris.isEmpty()) questionOrKeyText else "",
                                    examTitle = resolvedTitle,
                                    positiveMarks = safePos,
                                    negativeMarks = safeNeg,
                                    batchLabel = "PDF pages ${start + 1}–${start + take} of $totalPages"
                                )
                                if (resolvedTitle.isBlank() && res.examTitle.isNotBlank()) resolvedTitle = res.examTitle
                                if (res.summary.isNotBlank()) summaries.add(res.summary)
                                res.items.forEach { item -> mergedByNum[item.questionNumber] = item }
                            }
                        } finally {
                            pageBmps.forEach { if (!it.isRecycled) it.recycle() }
                        }
                        start += take
                    }
                }

                // 3) Text-only / very long text fallback (chunked up to 120k chars)
                if (questionUris.isEmpty() && cachedPdfFile == null && questionOrKeyText.isNotBlank()) {
                    val textChunks = questionOrKeyText.chunked(15_000).take(8)
                    textChunks.forEachIndexed { idx, chunk ->
                        _status.value = ToolStatus.Loading(
                            if (textChunks.size > 1) "Analyzing text part ${idx + 1} of ${textChunks.size}…"
                            else if (mode == "CHECK_OMR") "Checking OMR sheet & calculating marks…"
                            else "Solving question paper…"
                        )
                        val combinedText = if (studentResponsesText.isNotBlank()) {
                            "$chunk\n\n--- STUDENT MARKED ANSWERS ---\n$studentResponsesText"
                        } else chunk
                        val res = aiService.evaluatePaperOrOmr(
                            mode = mode,
                            questionImages = emptyList(),
                            omrSheetImage = omrSheetImage,
                            questionOrKeyText = combinedText,
                            examTitle = resolvedTitle,
                            positiveMarks = safePos,
                            negativeMarks = safeNeg,
                            batchLabel = if (textChunks.size > 1) "Part ${idx + 1} of ${textChunks.size}" else ""
                        )
                        if (resolvedTitle.isBlank() && res.examTitle.isNotBlank()) resolvedTitle = res.examTitle
                        if (res.summary.isNotBlank()) summaries.add(res.summary)
                        res.items.forEach { item -> mergedByNum[item.questionNumber] = item }
                    }
                }

                val finalItems = mergedByNum.values.sortedBy { it.questionNumber }
                val finalResult = PaperOmrEvaluationResult(
                    mode = mode,
                    examTitle = resolvedTitle.ifBlank { if (mode == "CHECK_OMR") "OMR Evaluation" else "Question Paper Solutions" },
                    summary = summaries.firstOrNull().orEmpty().ifBlank { "Processed ${finalItems.size} questions." },
                    positivePerQuestion = safePos,
                    negativePerQuestion = safeNeg,
                    items = finalItems
                )
                _omrResult.value = finalResult
                _status.value = ToolStatus.Idle
                repository.logDailyActivity(reviews = 1)
                saveOmrResultHistoryInternal(finalResult, mode)
                _snackbarMessage.value = if (mode == "CHECK_OMR") {
                    "Checked ${finalResult.totalQuestions} Qs • Net ${String.format(Locale.US, "%.2f", finalResult.finalScore)}"
                } else {
                    "Solved ${finalResult.totalQuestions} questions"
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "OMR batched evaluation timed out", e)
                _status.value = ToolStatus.Error("Batch timed out. Try fewer pages per run or clearer photos.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "OMR batched evaluation failed", e)
                _status.value = ToolStatus.Error(e.localizedMessage ?: "Failed to evaluate sheet.")
            }
        }
    }

    fun generateOfflineDrillPack(topic: String, count: Int, asQuiz: Boolean) {
        viewModelScope.launch {
            if (asQuiz) {
                val qs = OfflinePracticeBank.generateQuizQuestions(topic, count)
                repository.createQuizWithQuestions(
                    title = "$topic Drill",
                    subject = topic.substringBefore(" ").take(24),
                    difficulty = "Offline Practice",
                    questions = qs
                )
                _snackbarMessage.value = "Created offline ${qs.size}-Q quiz in Exam Prep → Quizzes!"
            } else {
                val cards = OfflinePracticeBank.generateFlashcards(topic, count)
                repository.createDeckWithCards(
                    title = "$topic Cards",
                    subject = topic.substringBefore(" ").take(24),
                    difficulty = "Offline Practice",
                    cards = cards
                )
                _snackbarMessage.value = "Created offline ${cards.size}-card deck in Exam Prep → Flashcards!"
            }
            repository.logDailyActivity(reviews = 1)
        }
    }

    fun formatOmrResultText(result: PaperOmrEvaluationResult): String = buildString {
        appendLine("Exam: ${result.examTitle}")
        if (result.summary.isNotBlank()) {
            appendLine("Summary: ${result.summary}")
        }
        appendLine()
        if (result.mode == "CHECK_OMR") {
            appendLine("Marking Scheme: +${String.format(Locale.US, "%.2f", result.positivePerQuestion)} / -${String.format(Locale.US, "%.2f", result.negativePerQuestion)}")
            appendLine("Total Questions: ${result.totalQuestions}")
            appendLine("Correct: ${result.correctCount} | Wrong: ${result.wrongCount} | Unattempted/Invalid: ${result.unattemptedCount}")
            appendLine("Total Positive Marks: +${String.format(Locale.US, "%.2f", result.totalPositiveMarks)}")
            appendLine("Negative Deduction: -${String.format(Locale.US, "%.2f", result.totalNegativeDeduction)}")
            appendLine("Final Net Score: ${String.format(Locale.US, "%.2f", result.finalScore)} / ${String.format(Locale.US, "%.2f", result.maxMarks)} (${result.accuracyPct}% accuracy)")
            appendLine()
            appendLine("--- Question-by-Question Audit ---")
            result.items.forEach { item ->
                val markText = when {
                    item.status.equals("CORRECT", true) -> "+${String.format(Locale.US, "%.2f", result.positivePerQuestion)}"
                    item.status.equals("WRONG", true) -> "-${String.format(Locale.US, "%.2f", result.negativePerQuestion)}"
                    else -> "0.00"
                }
                appendLine("Q${item.questionNumber}. [${item.status}] Marked: ${item.markedAnswer} | Correct: ${item.correctAnswer} | Marks: $markText")
                if (item.questionText.isNotBlank()) appendLine("   Q: ${item.questionText}")
                if (item.explanation.isNotBlank()) appendLine("   Note: ${item.explanation}")
                appendLine()
            }
        } else {
            appendLine("--- Question Paper Solutions (${result.totalQuestions} Questions) ---")
            appendLine()
            result.items.forEach { item ->
                appendLine("Q${item.questionNumber}. ${item.questionText}")
                appendLine("Answer: ${item.correctAnswer}")
                if (item.explanation.isNotBlank()) appendLine("Explanation: ${item.explanation}")
                appendLine()
            }
        }
    }

    fun saveOmrResultToNotes(result: PaperOmrEvaluationResult) {
        viewModelScope.launch {
            repository.saveNote(
                StudyNoteEntity(
                    title = result.examTitle.ifBlank {
                        if (result.mode == "CHECK_OMR") "OMR Evaluation Report" else "Solved Question Paper"
                    },
                    subject = "Exam Prep",
                    content = formatOmrResultText(result),
                    summary = if (result.mode == "CHECK_OMR") {
                        "Final Score: ${String.format(Locale.US, "%.2f", result.finalScore)}/${String.format(Locale.US, "%.2f", result.maxMarks)} (+${String.format(Locale.US, "%.2f", result.totalPositiveMarks)} / -${String.format(Locale.US, "%.2f", result.totalNegativeDeduction)})"
                    } else {
                        "Solved ${result.totalQuestions} questions offline"
                    }
                )
            )
            _snackbarMessage.value = "Saved report to offline Study Notes"
        }
    }

    fun logOmrAttemptToAnalytics(result: PaperOmrEvaluationResult) {
        if (result.mode != "CHECK_OMR" || result.totalQuestions == 0) return
        viewModelScope.launch {
            repository.recordQuizAttempt(
                QuizAttemptEntity(
                    quizId = 0L,
                    subject = result.examTitle.trim().take(36).ifBlank { "OMR Mock" },
                    correctCount = result.correctCount,
                    wrongCount = result.wrongCount,
                    skippedCount = result.unattemptedCount,
                    totalQuestions = result.totalQuestions,
                    netScore = result.finalScore,
                    accuracyPct = result.accuracyPct,
                    negativePenalty = result.totalNegativeDeduction
                )
            )
            _snackbarMessage.value = "Logged OMR score to Streak & Weak-Topic Analytics"
        }
    }

    // --- Subject-Wise Important Facts (AI Deep Dive + Offline Vault) ---
    private val _aiFactCard = MutableStateFlow<AiFactCardResult?>(null)
    val aiFactCard: StateFlow<AiFactCardResult?> = _aiFactCard.asStateFlow()

    fun generateAiSubjectFacts(
        subject: String,
        topic: String,
        examScope: String,
        isOnline: Boolean
    ) {
        if (topic.isBlank()) {
            _status.value = ToolStatus.Error("Enter a topic to generate important exam facts.")
            return
        }
        if (!isOnline) {
            _status.value = ToolStatus.Error("Connect to internet to generate new AI facts. Curated topics below work offline.")
            return
        }
        viewModelScope.launch {
            _status.value = ToolStatus.Loading("Curating high-yield facts for $topic…")
            try {
                _aiFactCard.value = aiService.generateSubjectFacts(
                    subject = if (subject == "All") "General Studies" else subject,
                    topic = topic.trim(),
                    examScope = examScope.trim()
                )
                _status.value = ToolStatus.Idle
                repository.logDailyActivity(reviews = 1)
                _snackbarMessage.value = "Generated exam facts for $topic"
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Facts generation timed out", e)
                _status.value = ToolStatus.Error("Request timed out. Please retry.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Facts generation failed", e)
                _status.value = ToolStatus.Error(e.localizedMessage ?: "Failed to generate facts.")
            }
        }
    }

    fun saveFactsToNotes(
        title: String,
        subject: String,
        facts: List<String>,
        mnemonic: String = ""
    ) {
        val body = buildString {
            facts.forEachIndexed { idx, fact ->
                appendLine("${idx + 1}. $fact")
            }
            if (mnemonic.isNotBlank()) {
                appendLine()
                appendLine("Memory Hook: $mnemonic")
            }
        }
        viewModelScope.launch {
            repository.saveNote(
                StudyNoteEntity(
                    title = title.trim().ifBlank { "Important Exam Facts" },
                    subject = if (subject == "All") "General" else subject,
                    content = body,
                    summary = "${facts.size} high-yield revision facts"
                )
            )
            _snackbarMessage.value = "Saved ${facts.size} facts to offline Study Notes"
        }
    }

    fun saveFactsToFlashcards(
        title: String,
        subject: String,
        facts: List<String>
    ) {
        if (facts.isEmpty()) return
        val cards = facts.mapIndexed { idx, fact ->
            val colonIdx = fact.indexOf(':')
            if (colonIdx in 3..45) {
                GeneratedFlashcard(
                    front = fact.substring(0, colonIdx).trim(),
                    back = fact.substring(colonIdx + 1).trim(),
                    hint = "$subject • Fact #${idx + 1}"
                )
            } else {
                GeneratedFlashcard(
                    front = "Key Fact #${idx + 1}: $title",
                    back = fact,
                    hint = subject
                )
            }
        }
        viewModelScope.launch {
            repository.createDeckWithCards(
                title = title.trim().ifBlank { "Important Facts Deck" },
                subject = if (subject == "All") "General" else subject,
                difficulty = "Exam Facts",
                cards = cards
            )
            _snackbarMessage.value = "Created offline deck with ${cards.size} cards"
        }
    }

    // --- Mistake Notebook & OMR History ---
    private suspend fun saveOmrResultHistoryInternal(result: PaperOmrEvaluationResult, modeOverride: String) {
        if (result.totalQuestions <= 0) return
        repository.saveOmrReport(
            OmrReportEntity(
                examTitle = result.examTitle.ifBlank { "OMR Mock" },
                mode = modeOverride,
                totalQuestions = result.totalQuestions,
                correctCount = result.correctCount,
                wrongCount = result.wrongCount,
                unattemptedCount = result.unattemptedCount,
                positivePerQ = result.positivePerQuestion,
                negativePerQ = result.negativePerQuestion,
                totalPositiveMarks = result.totalPositiveMarks,
                totalNegativeDeduction = result.totalNegativeDeduction,
                finalScore = result.finalScore,
                maxMarks = result.maxMarks,
                accuracyPct = result.accuracyPct,
                fullReportText = formatOmrResultText(result)
            )
        )
    }

    fun saveOmrReportFromSimulator(result: PaperOmrEvaluationResult) {
        viewModelScope.launch {
            saveOmrResultHistoryInternal(result, "SIMULATOR")
            repository.logDailyActivity(quizzes = 1)
            _snackbarMessage.value = "Saved simulator run (${String.format(Locale.US, "%.2f", result.finalScore)}/${String.format(Locale.US, "%.2f", result.maxMarks)}) to OMR History!"
        }
    }

    fun saveWrongItemsToMistakes(result: PaperOmrEvaluationResult, source: String) {
        val wrong = result.items.filter { it.status.equals("WRONG", ignoreCase = true) }
        if (wrong.isEmpty()) {
            _snackbarMessage.value = "No wrong answers to add — great accuracy!"
            return
        }
        viewModelScope.launch {
            repository.addMistakes(
                wrong.map { item ->
                    MistakeItemEntity(
                        source = source,
                        subject = result.examTitle.trim().take(30).ifBlank { "Mock Test" },
                        questionText = item.questionText.ifBlank { "Question #${item.questionNumber} (${result.examTitle})" },
                        yourAnswer = item.markedAnswer,
                        correctAnswer = item.correctAnswer,
                        explanation = item.explanation,
                        errorTag = "Concept Gap"
                    )
                }
            )
            _snackbarMessage.value = "Added ${wrong.size} wrong Qs to Mistake Notebook!"
        }
    }

    fun toggleMistakeResolved(item: MistakeItemEntity) {
        viewModelScope.launch { repository.setMistakeResolved(item.id, !item.isResolved) }
    }

    fun updateMistakeTag(id: Long, tag: String) {
        viewModelScope.launch { repository.updateMistakeTag(id, tag) }
    }

    fun deleteMistake(id: Long) {
        viewModelScope.launch { repository.deleteMistake(id) }
    }

    fun sendMistakesToFlashcards(items: List<MistakeItemEntity>) {
        if (items.isEmpty()) return
        val cards = items.take(50).map { m ->
            GeneratedFlashcard(
                front = m.questionText,
                back = "Correct: ${m.correctAnswer}" +
                    (if (m.yourAnswer.isNotBlank()) " (You marked: ${m.yourAnswer})" else "") +
                    (if (m.explanation.isNotBlank()) "\n${m.explanation}" else ""),
                hint = "${m.subject} • ${m.errorTag}"
            )
        }
        viewModelScope.launch {
            repository.createDeckWithCards(
                title = "Mistake Revision Deck (${cards.size} Qs)",
                subject = "Mistakes",
                difficulty = "Revision",
                cards = cards
            )
            _snackbarMessage.value = "Created offline deck with ${cards.size} mistake cards!"
        }
    }

    fun deleteOmrReport(id: Long) {
        viewModelScope.launch { repository.deleteOmrReport(id) }
    }

    // --- Downloadable Subject Pack Store (Online -> Offline) ---
    fun downloadSubjectPack(pack: DownloadableSubjectPack, isOnline: Boolean) {
        if (!isOnline) {
            _status.value = ToolStatus.Error("Connect to internet once to download '${pack.title}' for permanent offline study.")
            return
        }
        if (_downloadingPackId.value != null) return
        viewModelScope.launch {
            _downloadingPackId.value = pack.id
            val res = SubjectPackStore.downloadPack(pack)
            _downloadingPackId.value = null
            res.fold(
                onSuccess = { downloaded ->
                    repository.saveNote(
                        StudyNoteEntity(
                            title = "${pack.title} (Offline Pack)",
                            subject = pack.subject,
                            content = downloaded.noteBody,
                            summary = "${downloaded.flashcards.size} articles saved for offline reading"
                        )
                    )
                    repository.createDeckWithCards(
                        title = "${pack.title} Deck",
                        subject = pack.subject,
                        difficulty = "Pack",
                        cards = downloaded.flashcards.map { (title, extract) ->
                            GeneratedFlashcard(
                                front = "Key summary of $title",
                                back = extract,
                                hint = pack.subject
                            )
                        }
                    )
                    _installedPackIds.value = _installedPackIds.value + pack.id
                    repository.logDailyActivity(reviews = 1)
                    _snackbarMessage.value = "Installed '${pack.title}' (${downloaded.flashcards.size} notes & cards offline)!"
                },
                onFailure = { err ->
                    _status.value = ToolStatus.Error(err.localizedMessage ?: "Failed to download study pack.")
                }
            )
        }
    }

    // --- Focus Timer Log ---
    fun logFocusSession(subject: String, minutes: Int) {
        viewModelScope.launch {
            repository.logDailyActivity(reviews = 1)
            _snackbarMessage.value = "Logged ${minutes}m focus session ($subject) to your streak!"
        }
    }

    // --- Full Offline Backup & Restore (JSON) ---
    suspend fun buildBackupJson(): String = repository.exportFullBackupJson()

    fun restoreBackupJson(rawJson: String) {
        viewModelScope.launch {
            val res = repository.importFullBackupJson(rawJson)
            res.fold(
                onSuccess = { count ->
                    _snackbarMessage.value = "Restored $count records into offline database!"
                },
                onFailure = { err ->
                    _snackbarMessage.value = "Restore failed: ${err.localizedMessage ?: "invalid JSON"}"
                }
            )
        }
    }

    fun saveDescriptiveDraft(title: String, body: String, summary: String) {
        viewModelScope.launch {
            repository.saveNote(
                StudyNoteEntity(
                    title = title.ifBlank { "Descriptive / Précis Draft" },
                    subject = "Descriptive",
                    content = body,
                    summary = summary
                )
            )
            repository.logDailyActivity(essays = 1)
            _snackbarMessage.value = "Saved draft to offline Study Notes!"
        }
    }

    fun saveCbtResult(result: PaperOmrEvaluationResult, sectionSummary: String) {
        viewModelScope.launch {
            val enriched = result.copy(summary = sectionSummary)
            saveOmrResultHistoryInternal(enriched, "CBT_MOCK")
            repository.recordQuizAttempt(
                QuizAttemptEntity(
                    quizId = 0L,
                    subject = "CBT Full Mock",
                    correctCount = result.correctCount,
                    wrongCount = result.wrongCount,
                    skippedCount = result.unattemptedCount,
                    totalQuestions = result.totalQuestions,
                    netScore = result.finalScore,
                    accuracyPct = result.accuracyPct,
                    negativePenalty = result.totalNegativeDeduction
                )
            )
            _snackbarMessage.value = "Saved CBT Mock (${String.format(Locale.US, "%.2f", result.finalScore)}/${String.format(Locale.US, "%.2f", result.maxMarks)}) to History & Analytics!"
        }
    }

    fun deleteAllLocalData() {
        viewModelScope.launch {
            repository.clearAllLocalData()
            _installedPackIds.value = emptySet()
            _snackbarMessage.value = "All local study data deleted."
        }
    }

    // --- Zero-Firebase Offline Deck Sharing (Base64 Share Codes / JSON) ---
    fun buildOfflineDeckShareCode(deck: FlashcardDeckEntity, cards: List<FlashcardEntity>): String {
        val cardsArray = JSONArray()
        cards.take(100).forEach { card ->
            cardsArray.put(
                JSONObject()
                    .put("front", card.front)
                    .put("back", card.back)
                    .put("hint", card.hint)
            )
        }
        val payload = JSONObject()
            .put("title", deck.title.ifBlank { "Shared Deck" })
            .put("subject", deck.subject.ifBlank { "General" })
            .put("difficulty", deck.difficulty.ifBlank { "Standard" })
            .put("cards", cardsArray)
            .toString()
        val encoded = android.util.Base64.encodeToString(
            payload.toByteArray(Charsets.UTF_8),
            android.util.Base64.URL_SAFE or android.util.Base64.NO_WRAP or android.util.Base64.NO_PADDING
        )
        return "SCHOLARDESK_DECK:$encoded"
    }

    fun importOfflineDeckShareCode(rawInput: String) {
        viewModelScope.launch {
            runCatching {
                val trimmed = rawInput.trim()
                if (trimmed.isBlank()) throw IllegalArgumentException("Paste a share code or deck JSON first.")
                val jsonText = if (trimmed.startsWith("SCHOLARDESK_DECK:", ignoreCase = true)) {
                    val b64 = trimmed.substringAfter(":").replace(Regex("\\s+"), "")
                    val decoded = android.util.Base64.decode(
                        b64,
                        android.util.Base64.URL_SAFE or android.util.Base64.NO_WRAP or android.util.Base64.NO_PADDING
                    )
                    String(decoded, Charsets.UTF_8)
                } else {
                    trimmed
                }
                val obj = JSONObject(jsonText)
                val title = obj.optString("title", "Imported Deck").trim().take(120).ifBlank { "Imported Deck" }
                val subject = obj.optString("subject", "General").trim().take(60).ifBlank { "General" }
                val difficulty = obj.optString("difficulty", "Standard").trim().take(40).ifBlank { "Standard" }
                val arr = obj.optJSONArray("cards") ?: throw IllegalArgumentException("No cards array found in code.")
                val cards = mutableListOf<GeneratedFlashcard>()
                for (i in 0 until minOf(arr.length(), 150)) {
                    val item = arr.optJSONObject(i) ?: continue
                    val front = item.optString("front").trim()
                    val back = item.optString("back").trim()
                    if (front.isNotBlank() && back.isNotBlank()) {
                        cards.add(GeneratedFlashcard(front = front, back = back, hint = item.optString("hint").trim()))
                    }
                }
                if (cards.isEmpty()) throw IllegalArgumentException("No valid flashcards found in that share code.")
                repository.createDeckWithCards(title = title, subject = subject, difficulty = difficulty, cards = cards)
                title to cards.size
            }.onSuccess { (title, count) ->
                _snackbarMessage.value = "Imported '$title' ($count cards) offline — no account needed!"
            }.onFailure { err ->
                _snackbarMessage.value = "Import failed: ${err.localizedMessage ?: "Invalid share code."}"
            }
        }
    }

    // --- Multi-Source Pull-to-Refresh & Duplicate Content Checker ---
    private val _isRefreshingSources = MutableStateFlow(false)
    val isRefreshingSources: StateFlow<Boolean> = _isRefreshingSources.asStateFlow()

    private val _liveTopics = MutableStateFlow<List<com.example.data.model.ExamFactTopic>>(emptyList())
    val liveTopics: StateFlow<List<com.example.data.model.ExamFactTopic>> = _liveTopics.asStateFlow()

    private val _livePapers = MutableStateFlow<List<com.example.data.PastQuestionPaper>>(emptyList())
    val livePapers: StateFlow<List<com.example.data.PastQuestionPaper>> = _livePapers.asStateFlow()

    private val _sourceStatuses = MutableStateFlow<List<com.example.data.SourceFetchStatus>>(emptyList())
    val sourceStatuses: StateFlow<List<com.example.data.SourceFetchStatus>> = _sourceStatuses.asStateFlow()

    private val _lastDuplicateReport = MutableStateFlow<com.example.data.DuplicateAuditReport?>(null)
    val lastDuplicateReport: StateFlow<com.example.data.DuplicateAuditReport?> = _lastDuplicateReport.asStateFlow()

    fun refreshFromMultipleSources(isOnline: Boolean) {
        if (_isRefreshingSources.value) return
        viewModelScope.launch {
            _isRefreshingSources.value = true
            try {
                val allExistingTopics = com.example.data.ExamFactsCatalog.allTopics + _liveTopics.value
                val allExistingPapers = com.example.data.PastPapersCatalog.papers + _livePapers.value

                if (!isOnline) {
                    val audit = com.example.data.ContentDeduplicator.auditCatalogs(allExistingTopics, allExistingPapers)
                    _lastDuplicateReport.value = audit
                    _snackbarMessage.value = "Offline mode: checked ${audit.totalTopicsChecked} topics & ${audit.totalQuestionsChecked} questions (${audit.duplicateTopicsFound + audit.duplicateQuestionsFound} duplicates)."
                    return@launch
                }

                val existingAffairs = currentAffairs.value.flatMap { decodeCurrentAffairs(it).items }
                val sync = com.example.data.MultiSourceContentFetcher.fetchAllSources(
                    existingTopics = allExistingTopics,
                    existingPapers = allExistingPapers,
                    existingAffairs = existingAffairs
                )
                _sourceStatuses.value = sync.statuses

                if (sync.topics.isNotEmpty()) {
                    _liveTopics.value = sync.topics + _liveTopics.value
                }
                sync.triviaPaper?.let { newPaper ->
                    _livePapers.value = listOf(newPaper) + _livePapers.value.take(5)
                }
                if (sync.affairsItems.isNotEmpty()) {
                    val dateKey = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
                    val itemsJson = JSONArray().apply {
                        sync.affairsItems.forEach {
                            put(
                                JSONObject()
                                    .put("category", it.category)
                                    .put("headline", it.headline)
                                    .put("keyPoints", it.keyPoints)
                                    .put("examTakeaway", it.examTakeaway)
                            )
                        }
                    }
                    repository.saveCurrentAffairs(
                        CurrentAffairsEntity(
                            dateKey = dateKey,
                            title = "Multi-Source Digest (${sync.affairsItems.size} unique)",
                            examFocus = "BBC India • The Hindu • Deduplicated",
                            itemsJson = JSONObject()
                                .put("overview", "Fetched from multiple RSS feeds with automatic SHA-256 & Jaccard duplicate removal (${sync.totalDuplicatesRemoved} skipped).")
                                .put("items", itemsJson)
                                .toString()
                        )
                    )
                }

                val updatedAudit = com.example.data.ContentDeduplicator.auditCatalogs(
                    com.example.data.ExamFactsCatalog.allTopics + _liveTopics.value,
                    com.example.data.PastPapersCatalog.papers + _livePapers.value
                )
                _lastDuplicateReport.value = updatedAudit

                val okSources = sync.statuses.count { it.succeeded }
                val totalAdded = sync.topics.size + (sync.triviaPaper?.questions?.size ?: 0) + sync.affairsItems.size
                _snackbarMessage.value = "Refreshed $okSources/${sync.statuses.size} sources • +$totalAdded unique items • ${sync.totalDuplicatesRemoved} duplicates skipped."
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Multi-source refresh failed", e)
                _snackbarMessage.value = "Refresh failed: ${e.localizedMessage ?: "check connection"}"
            } finally {
                _isRefreshingSources.value = false
            }
        }
    }

    fun runDuplicateAudit() {
        val allTopics = com.example.data.ExamFactsCatalog.allTopics + _liveTopics.value
        val allPapers = com.example.data.PastPapersCatalog.papers + _livePapers.value
        val audit = com.example.data.ContentDeduplicator.auditCatalogs(allTopics, allPapers)
        _lastDuplicateReport.value = audit
        val totalDups = audit.duplicateTopicsFound + audit.duplicateQuestionsFound
        _snackbarMessage.value = if (totalDups == 0) {
            "Clean! Scanned ${audit.totalTopicsChecked} topics & ${audit.totalQuestionsChecked} questions — 0 duplicates."
        } else {
            "Found $totalDups near-duplicate(s) across ${audit.totalTopicsChecked} topics & ${audit.totalQuestionsChecked} questions."
        }
    }
}
