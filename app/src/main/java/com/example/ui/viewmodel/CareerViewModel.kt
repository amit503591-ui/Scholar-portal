package com.example.ui.viewmodel

import android.content.Context
import android.net.Uri
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core.DocumentExtractor
import com.example.data.GovtJobsCatalog
import com.example.data.ai.GeminiStudyService
import com.example.data.cloud.CloudSyncRepository
import com.example.data.local.CareerPlanEntity
import com.example.data.local.PaperAnalysisEntity
import com.example.data.local.ScholarRepository
import com.example.data.model.CareerRecommendationResult
import com.example.data.model.GeneratedFlashcard
import com.example.data.model.GovtJobInfo
import com.example.data.model.MostAskedQuestion
import com.example.data.model.MostAskedTopic
import com.example.data.model.PaperComparisonResult
import com.example.data.model.RecommendedPathItem
import com.example.data.model.SourceKind
import com.example.data.model.UploadedSource
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

private const val TAG = "CareerViewModel"

sealed interface CareerAiState {
    data object Idle : CareerAiState
    data class Loading(val label: String) : CareerAiState
    data class Error(val message: String) : CareerAiState
}

class CareerViewModel(
    private val repository: ScholarRepository,
    private val cloudRepo: CloudSyncRepository,
    private val aiService: GeminiStudyService
) : ViewModel() {

    private val localBookmarkedIds: StateFlow<Set<String>> = repository.bookmarkedJobIds
        .combine(MutableStateFlow(Unit)) { list, _ -> list.toSet() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

    private val cloudBookmarkedIds: StateFlow<Set<String>> = cloudRepo.observeBookmarkedJobIds()
        .catch { error ->
            val fsErr = generateSequence(error) { it.cause }
                .filterIsInstance<FirebaseFirestoreException>()
                .firstOrNull()
            if (fsErr == null && error is CancellationException) throw error
            Log.w(TAG, "Cloud bookmarks unavailable; using local offline cache", fsErr ?: error)
            emit(emptySet())
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

    val bookmarkedJobIds: StateFlow<Set<String>> = combine(
        localBookmarkedIds,
        cloudBookmarkedIds
    ) { local, cloud ->
        local + cloud
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

    val savedCareerPlans: StateFlow<List<CareerPlanEntity>> = repository.careerPlans
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val savedPaperAnalyses: StateFlow<List<PaperAnalysisEntity>> = repository.paperAnalyses
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // --- Shared Qualification Multi-Select ---
    private val _selectedQualifications = MutableStateFlow<Set<String>>(emptySet())
    val selectedQualifications: StateFlow<Set<String>> = _selectedQualifications.asStateFlow()

    private val _focusGoal = MutableStateFlow("Balanced Roadmap")
    val focusGoal: StateFlow<String> = _focusGoal.asStateFlow()

    // --- Govt Jobs Filters ---
    private val _jobSearchQuery = MutableStateFlow("")
    val jobSearchQuery: StateFlow<String> = _jobSearchQuery.asStateFlow()

    private val _selectedJobCategory = MutableStateFlow("All")
    val selectedJobCategory: StateFlow<String> = _selectedJobCategory.asStateFlow()

    private val _bookmarkedOnly = MutableStateFlow(false)
    val bookmarkedOnly: StateFlow<Boolean> = _bookmarkedOnly.asStateFlow()

    val filteredJobs: StateFlow<List<GovtJobInfo>> = combine(
        _jobSearchQuery,
        _selectedJobCategory,
        _selectedQualifications,
        _bookmarkedOnly,
        bookmarkedJobIds
    ) { query, category, quals, onlySaved, savedIds ->
        val q = query.trim().lowercase()
        GovtJobsCatalog.allJobs.filter { job ->
            val matchCat = category == "All" || job.category.equals(category, ignoreCase = true)
            val matchSaved = !onlySaved || job.id in savedIds
            val matchQual = GovtJobsCatalog.matchesQualifications(job, quals)
            val matchSearch = q.isEmpty() ||
                job.title.lowercase().contains(q) ||
                job.organization.lowercase().contains(q) ||
                job.category.lowercase().contains(q) ||
                job.educationDetail.lowercase().contains(q) ||
                job.qualificationTags.any { it.lowercase().contains(q) }
            matchCat && matchSaved && matchQual && matchSearch
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), GovtJobsCatalog.allJobs)

    // --- Career Roadmap State ---
    private val _careerAiState = MutableStateFlow<CareerAiState>(CareerAiState.Idle)
    val careerAiState: StateFlow<CareerAiState> = _careerAiState.asStateFlow()

    private val _activeCareerResult = MutableStateFlow<CareerRecommendationResult?>(null)
    val activeCareerResult: StateFlow<CareerRecommendationResult?> = _activeCareerResult.asStateFlow()

    // --- Paper Analyzer State ---
    private val _sources = MutableStateFlow<List<UploadedSource>>(emptyList())
    val sources: StateFlow<List<UploadedSource>> = _sources.asStateFlow()

    private val _isExtractingSource = MutableStateFlow(false)
    val isExtractingSource: StateFlow<Boolean> = _isExtractingSource.asStateFlow()

    private val _paperAiState = MutableStateFlow<CareerAiState>(CareerAiState.Idle)
    val paperAiState: StateFlow<CareerAiState> = _paperAiState.asStateFlow()

    private val _activePaperResult = MutableStateFlow<PaperComparisonResult?>(null)
    val activePaperResult: StateFlow<PaperComparisonResult?> = _activePaperResult.asStateFlow()

    private val _activePaperTitle = MutableStateFlow("")
    val activePaperTitle: StateFlow<String> = _activePaperTitle.asStateFlow()

    private val _snackbarMessage = MutableStateFlow<String?>(null)
    val snackbarMessage: StateFlow<String?> = _snackbarMessage.asStateFlow()

    fun consumeSnackbar() {
        _snackbarMessage.value = null
    }

    fun updateJobSearch(query: String) {
        _jobSearchQuery.value = query
    }

    fun selectJobCategory(category: String) {
        _selectedJobCategory.value = category
    }

    fun toggleBookmarkedOnly() {
        _bookmarkedOnly.value = !_bookmarkedOnly.value
    }

    fun toggleQualification(qualification: String) {
        val current = _selectedQualifications.value.toMutableSet()
        if (!current.add(qualification)) current.remove(qualification)
        _selectedQualifications.value = current
    }

    fun clearQualifications() {
        _selectedQualifications.value = emptySet()
    }

    fun selectFocusGoal(goal: String) {
        _focusGoal.value = goal
    }

    fun toggleBookmark(job: GovtJobInfo) {
        val nowBookmarked = job.id !in bookmarkedJobIds.value
        viewModelScope.launch {
            repository.setJobBookmarked(job.id, nowBookmarked)
            if (Firebase.auth.currentUser == null) {
                _snackbarMessage.value = if (nowBookmarked) {
                    "Saved ${job.organization} role offline"
                } else {
                    "Removed bookmark"
                }
                return@launch
            }
            val cloudResult = cloudRepo.setJobBookmarked(job, nowBookmarked)
            _snackbarMessage.value = when {
                cloudResult.isSuccess && nowBookmarked -> "Saved & synced ${job.organization} role"
                cloudResult.isSuccess && !nowBookmarked -> "Removed bookmark"
                nowBookmarked -> "Saved offline (will sync when online)"
                else -> "Removed locally"
            }
        }
    }

    fun clearCareerError() {
        if (_careerAiState.value is CareerAiState.Error) _careerAiState.value = CareerAiState.Idle
    }

    fun generateCareerRoadmap(interests: String, isOnline: Boolean) {
        val quals = _selectedQualifications.value.toList()
        if (quals.isEmpty()) {
            _careerAiState.value = CareerAiState.Error(
                "Please select at least one educational qualification above to tailor your roadmap."
            )
            return
        }
        if (!isOnline) {
            _careerAiState.value = CareerAiState.Error(
                "You're offline. Open any saved roadmap below, or reconnect to generate a new AI plan."
            )
            return
        }
        val goal = _focusGoal.value
        viewModelScope.launch {
            _careerAiState.value = CareerAiState.Loading("Mapping careers, exams & degrees…")
            try {
                val result = aiService.generateCareerPaths(quals, goal, interests.trim())
                val json = encodeCareerResult(result)
                repository.saveCareerPlan(
                    CareerPlanEntity(
                        qualificationsCsv = quals.joinToString(", "),
                        focusGoal = goal,
                        resultJson = json
                    )
                )
                _activeCareerResult.value = result
                _careerAiState.value = CareerAiState.Idle

                val currentUser = Firebase.auth.currentUser
                if (currentUser != null) {
                    val displayName = currentUser.displayName.orEmpty()
                    cloudRepo.upsertUserProfile(displayName, quals)
                    val cloudRes = cloudRepo.saveCareerPlanSummary(quals, goal, result)
                    _snackbarMessage.value = if (cloudRes.isSuccess) {
                        "Career roadmap saved & synced to cloud"
                    } else {
                        "Career roadmap saved offline"
                    }
                } else {
                    _snackbarMessage.value = "Career roadmap saved offline"
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Career roadmap timed out", e)
                _careerAiState.value = CareerAiState.Error("Request timed out. Please try again.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Career roadmap generation failed", e)
                _careerAiState.value = CareerAiState.Error(
                    e.localizedMessage ?: "Unable to generate roadmap right now."
                )
            }
        }
    }

    fun openSavedCareerPlan(plan: CareerPlanEntity) {
        val decoded = decodeCareerResult(plan.resultJson)
        if (decoded != null) {
            _activeCareerResult.value = decoded
            _focusGoal.value = plan.focusGoal
        } else {
            _snackbarMessage.value = "Could not load saved roadmap."
        }
    }

    fun deleteSavedCareerPlan(planId: Long) {
        viewModelScope.launch {
            repository.deleteCareerPlan(planId)
            _snackbarMessage.value = "Roadmap deleted"
        }
    }

    // --- Paper & Link Sources ---
    fun addSourceFromUri(context: Context, uri: Uri) {
        viewModelScope.launch {
            _isExtractingSource.value = true
            try {
                val extracted = DocumentExtractor.extractFromUri(context, uri)
                extracted.fold(
                    onSuccess = { src ->
                        _sources.value = _sources.value + src
                        _snackbarMessage.value = "Added ${src.name}"
                    },
                    onFailure = { err ->
                        Log.w(TAG, "Document extraction failed", err)
                        _paperAiState.value = CareerAiState.Error(
                            err.localizedMessage ?: "Could not read selected file."
                        )
                    }
                )
            } catch (e: CancellationException) {
                throw e
            } finally {
                _isExtractingSource.value = false
            }
        }
    }

    fun addSourceFromUrl(url: String, isOnline: Boolean) {
        val trimmed = url.trim()
        if (trimmed.isBlank()) return
        if (!isOnline) {
            _paperAiState.value = CareerAiState.Error(
                "You're offline. Connect to fetch website links, or upload local PDF/DOCX/TXT files."
            )
            return
        }
        viewModelScope.launch {
            _isExtractingSource.value = true
            try {
                val extracted = DocumentExtractor.extractFromUrl(trimmed)
                extracted.fold(
                    onSuccess = { src ->
                        _sources.value = _sources.value + src
                        _snackbarMessage.value = "Fetched ${src.name}"
                    },
                    onFailure = { err ->
                        Log.w(TAG, "URL extraction failed", err)
                        _paperAiState.value = CareerAiState.Error(
                            err.localizedMessage ?: "Could not fetch website content."
                        )
                    }
                )
            } catch (e: CancellationException) {
                throw e
            } finally {
                _isExtractingSource.value = false
            }
        }
    }

    fun addPastedText(title: String, rawText: String) {
        val cleaned = rawText.trim()
        if (cleaned.length < 20) {
            _paperAiState.value = CareerAiState.Error("Please paste at least a short paragraph or set of questions.")
            return
        }
        val label = title.trim().ifBlank { "Pasted Note ${_sources.value.size + 1}" }
        val src = UploadedSource(
            id = UUID.randomUUID().toString(),
            name = label,
            kind = SourceKind.TEXT,
            extractedText = cleaned.take(24_000),
            infoLabel = "${cleaned.length} chars added"
        )
        _sources.value = _sources.value + src
        _snackbarMessage.value = "Added $label"
    }

    fun removeSource(sourceId: String) {
        _sources.value = _sources.value.filterNot { it.id == sourceId }
    }

    fun clearSources() {
        _sources.value = emptyList()
    }

    fun clearPaperError() {
        if (_paperAiState.value is CareerAiState.Error) _paperAiState.value = CareerAiState.Idle
    }

    fun compareSources(targetExam: String, isOnline: Boolean) {
        val currentSources = _sources.value
        if (currentSources.isEmpty()) {
            _paperAiState.value = CareerAiState.Error("Add at least one PDF, DOCX, TXT, link, or pasted note first.")
            return
        }
        if (!isOnline) {
            _paperAiState.value = CareerAiState.Error(
                "You're offline. Open a saved analysis below, or reconnect to run AI comparison."
            )
            return
        }
        val title = targetExam.trim().ifBlank {
            if (currentSources.size == 1) currentSources.first().name.take(40)
            else "Comparison (${currentSources.size} sources)"
        }
        val sourceNames = currentSources.map { it.name }
        viewModelScope.launch {
            _paperAiState.value = CareerAiState.Loading("Comparing ${currentSources.size} source(s) for repeated topics…")
            try {
                val result = aiService.compareStudySources(currentSources, targetExam.trim())
                val json = encodePaperResult(result)
                repository.savePaperAnalysis(
                    PaperAnalysisEntity(
                        title = title,
                        sourceNames = sourceNames.joinToString(" • "),
                        overview = result.overview,
                        resultJson = json
                    )
                )
                _activePaperTitle.value = title
                _activePaperResult.value = result
                _paperAiState.value = CareerAiState.Idle

                if (Firebase.auth.currentUser != null) {
                    val cloudRes = cloudRepo.savePaperAnalysisSummary(title, sourceNames, result)
                    _snackbarMessage.value = if (cloudRes.isSuccess) {
                        "Analysis saved & synced to cloud"
                    } else {
                        "Analysis saved offline"
                    }
                } else {
                    _snackbarMessage.value = "Analysis saved offline"
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Paper comparison timed out", e)
                _paperAiState.value = CareerAiState.Error("Comparison timed out. Try fewer pages or retry.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Paper comparison failed", e)
                _paperAiState.value = CareerAiState.Error(
                    e.localizedMessage ?: "Failed to compare documents."
                )
            }
        }
    }

    fun openSavedPaperAnalysis(entity: PaperAnalysisEntity) {
        val decoded = decodePaperResult(entity.resultJson)
        if (decoded != null) {
            _activePaperTitle.value = entity.title
            _activePaperResult.value = decoded
        } else {
            _snackbarMessage.value = "Could not load saved analysis."
        }
    }

    fun deleteSavedPaperAnalysis(analysisId: Long) {
        viewModelScope.launch {
            repository.deletePaperAnalysis(analysisId)
            _snackbarMessage.value = "Analysis deleted"
        }
    }

    fun savePaperResultToFlashcards(result: PaperComparisonResult, title: String, onSaved: () -> Unit) {
        val cards = buildList {
            result.mostAskedTopics.forEach { t ->
                add(
                    GeneratedFlashcard(
                        front = "[${t.priority}] ${t.topic} (${t.frequency})",
                        back = "${t.weightEstimate.ifBlank { "Key Topic" }}\n${t.studyTip}".trim(),
                        hint = if (t.appearsInSources.isNotBlank()) "Seen in: ${t.appearsInSources}" else "High-yield topic"
                    )
                )
            }
            result.mostAskedQuestions.forEach { q ->
                add(
                    GeneratedFlashcard(
                        front = q.question,
                        back = q.keyPointsAnswer.ifBlank { "Review core points for ${q.topicTag}." },
                        hint = "${q.topicTag} • ${q.frequency}"
                    )
                )
            }
        }
        if (cards.isEmpty()) return
        viewModelScope.launch {
            repository.createDeckWithCards(
                title = title.ifBlank { "Most Asked Exam Topics" },
                subject = "General",
                difficulty = "Honors / Exam",
                cards = cards
            )
            _snackbarMessage.value = "Saved ${cards.size} flashcards offline in Exam Prep"
            onSaved()
        }
    }

    // --- Local Offline JSON Serialization ---
    private fun encodeCareerResult(r: CareerRecommendationResult): String {
        fun encodeItems(items: List<RecommendedPathItem>): JSONArray = JSONArray().apply {
            items.forEach { item ->
                put(
                    JSONObject()
                        .put("title", item.title)
                        .put("trackType", item.trackType)
                        .put("timeline", item.timeline)
                        .put("whyItFits", item.whyItFits)
                        .put("salaryOrOutcome", item.salaryOrOutcome)
                        .put("keyExamsOrSteps", JSONArray(item.keyExamsOrSteps))
                )
            }
        }
        return JSONObject()
            .put("profileSummary", r.profileSummary)
            .put("bestFitPaths", encodeItems(r.bestFitPaths))
            .put("higherEducationOptions", encodeItems(r.higherEducationOptions))
            .put("govtExamMatches", encodeItems(r.govtExamMatches))
            .put("recommendedCertifications", encodeItems(r.recommendedCertifications))
            .put("immediateNextSteps", JSONArray(r.immediateNextSteps))
            .toString()
    }

    private fun decodeCareerResult(raw: String): CareerRecommendationResult? = runCatching {
        val root = JSONObject(raw)
        fun readItems(key: String): List<RecommendedPathItem> {
            val arr = root.optJSONArray(key) ?: return emptyList()
            return (0 until arr.length()).map { i ->
                val o = arr.getJSONObject(i)
                val sArr = o.optJSONArray("keyExamsOrSteps")
                val steps = if (sArr == null) emptyList() else (0 until sArr.length()).map { sArr.getString(it) }
                RecommendedPathItem(
                    title = o.optString("title"),
                    trackType = o.optString("trackType"),
                    timeline = o.optString("timeline"),
                    whyItFits = o.optString("whyItFits"),
                    keyExamsOrSteps = steps,
                    salaryOrOutcome = o.optString("salaryOrOutcome")
                )
            }
        }
        val nArr = root.optJSONArray("immediateNextSteps")
        val next = if (nArr == null) emptyList() else (0 until nArr.length()).map { nArr.getString(it) }
        CareerRecommendationResult(
            profileSummary = root.optString("profileSummary"),
            bestFitPaths = readItems("bestFitPaths"),
            higherEducationOptions = readItems("higherEducationOptions"),
            govtExamMatches = readItems("govtExamMatches"),
            recommendedCertifications = readItems("recommendedCertifications"),
            immediateNextSteps = next
        )
    }.getOrNull()

    private fun encodePaperResult(r: PaperComparisonResult): String {
        val topics = JSONArray().apply {
            r.mostAskedTopics.forEach { t ->
                put(
                    JSONObject()
                        .put("rank", t.rank)
                        .put("topic", t.topic)
                        .put("frequency", t.frequency)
                        .put("priority", t.priority)
                        .put("weightEstimate", t.weightEstimate)
                        .put("appearsInSources", t.appearsInSources)
                        .put("studyTip", t.studyTip)
                )
            }
        }
        val questions = JSONArray().apply {
            r.mostAskedQuestions.forEach { q ->
                put(
                    JSONObject()
                        .put("rank", q.rank)
                        .put("question", q.question)
                        .put("topicTag", q.topicTag)
                        .put("frequency", q.frequency)
                        .put("questionType", q.questionType)
                        .put("keyPointsAnswer", q.keyPointsAnswer)
                )
            }
        }
        return JSONObject()
            .put("overview", r.overview)
            .put("sourcesCompared", r.sourcesCompared)
            .put("mostAskedTopics", topics)
            .put("mostAskedQuestions", questions)
            .put("preparationStrategy", JSONArray(r.preparationStrategy))
            .toString()
    }

    private fun decodePaperResult(raw: String): PaperComparisonResult? = runCatching {
        val root = JSONObject(raw)
        val tArr = root.optJSONArray("mostAskedTopics")
        val topics = if (tArr == null) emptyList() else (0 until tArr.length()).map { i ->
            val o = tArr.getJSONObject(i)
            MostAskedTopic(
                rank = o.optInt("rank", i + 1),
                topic = o.optString("topic"),
                frequency = o.optString("frequency"),
                priority = o.optString("priority"),
                weightEstimate = o.optString("weightEstimate"),
                appearsInSources = o.optString("appearsInSources"),
                studyTip = o.optString("studyTip")
            )
        }
        val qArr = root.optJSONArray("mostAskedQuestions")
        val questions = if (qArr == null) emptyList() else (0 until qArr.length()).map { i ->
            val o = qArr.getJSONObject(i)
            MostAskedQuestion(
                rank = o.optInt("rank", i + 1),
                question = o.optString("question"),
                topicTag = o.optString("topicTag"),
                frequency = o.optString("frequency"),
                questionType = o.optString("questionType"),
                keyPointsAnswer = o.optString("keyPointsAnswer")
            )
        }
        val sArr = root.optJSONArray("preparationStrategy")
        val strategy = if (sArr == null) emptyList() else (0 until sArr.length()).map { sArr.getString(it) }
        PaperComparisonResult(
            overview = root.optString("overview"),
            sourcesCompared = root.optInt("sourcesCompared", 1),
            mostAskedTopics = topics,
            mostAskedQuestions = questions,
            preparationStrategy = strategy
        )
    }.getOrNull()
}
