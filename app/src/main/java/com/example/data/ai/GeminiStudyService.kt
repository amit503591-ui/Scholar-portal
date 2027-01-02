package com.example.data.ai

import android.graphics.Bitmap
import android.util.Log
import com.example.BuildConfig
import com.example.data.ContentLanguage
import com.example.data.model.AiFactCardResult
import com.example.data.model.CareerRecommendationResult
import com.example.data.model.CitationStyle
import com.example.data.model.CurrentAffairsDigestResult
import com.example.data.model.CurrentAffairsItem
import com.example.data.model.EssayFeedback
import com.example.data.model.EssayType
import com.example.data.model.EvaluatedQuestionItem
import com.example.data.model.ExtractedSyllabusTopic
import com.example.data.model.GeneratedFlashcard
import com.example.data.model.GeneratedQuizQuestion
import com.example.data.model.HandwrittenEvaluationResult
import com.example.data.model.InterviewFeedbackResult
import com.example.data.model.MostAskedQuestion
import com.example.data.model.MostAskedTopic
import com.example.data.model.PaperComparisonResult
import com.example.data.model.PaperOmrEvaluationResult
import com.example.data.model.PolishTone
import com.example.data.model.RecommendedPathItem
import com.example.data.model.StudyMode
import com.example.data.model.UploadedSource
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.Tool
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

private const val TAG = "GeminiStudyService"
private const val PRIMARY_MODEL = "gemini-4-hydrogen"
private const val FALLBACK_MODEL = "gemini-3.5-flash-lite"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded"
)

class GeminiStudyService {
    @Volatile
    var defaultContentLanguage: ContentLanguage = ContentLanguage.BOTH

    private fun languageRule(lang: ContentLanguage): String = when (lang) {
        ContentLanguage.HINDI ->
            "LANGUAGE RULE (STRICT PURE HINDI / शुद्ध हिंदी): Write ALL output text — headings, questions, options, answers, explanations, facts, hints, summaries, takeaways, and mnemonics — strictly in pure, formal, grammatically accurate Devanagari Hindi (शुद्ध हिंदी). Avoid English sentences; transliterate proper acronyms only where necessary with Hindi meaning in brackets."
        ContentLanguage.BOTH ->
            "LANGUAGE RULE (BILINGUAL EN + शुद्ध हिंदी): Present every key item clearly in both English and pure Devanagari Hindi (शुद्ध हिंदी) so both Hindi-medium and English-medium students can study seamlessly."
        ContentLanguage.ENGLISH ->
            "LANGUAGE RULE: Write in clear, concise academic English."
    }

    private val flashcardSchema by lazy {
        Schema.obj(
            properties = mapOf(
                "cards" to Schema.array(
                    items = Schema.obj(
                        properties = mapOf(
                            "front" to Schema.string(description = "Concise exam question or term"),
                            "back" to Schema.string(description = "Clear, accurate answer or definition"),
                            "hint" to Schema.string(description = "Short memory cue or clue")
                        )
                    ),
                    description = "Generated study flashcards"
                )
            )
        )
    }

    private val quizSchema by lazy {
        Schema.obj(
            properties = mapOf(
                "questions" to Schema.array(
                    items = Schema.obj(
                        properties = mapOf(
                            "question" to Schema.string(description = "Exam-style multiple choice question"),
                            "optionA" to Schema.string(description = "Answer choice A"),
                            "optionB" to Schema.string(description = "Answer choice B"),
                            "optionC" to Schema.string(description = "Answer choice C"),
                            "optionD" to Schema.string(description = "Answer choice D"),
                            "correctIndex" to Schema.integer(description = "0 for A, 1 for B, 2 for C, 3 for D"),
                            "explanation" to Schema.string(description = "Brief explanation of why the answer is right")
                        )
                    ),
                    description = "Multiple choice exam questions"
                )
            )
        )
    }

    private val feedbackSchema by lazy {
        Schema.obj(
            properties = mapOf(
                "overallScore" to Schema.integer(description = "Overall rubric score from 0 to 100"),
                "thesisScore" to Schema.integer(description = "Thesis clarity score from 0 to 100"),
                "structureScore" to Schema.integer(description = "Organization and flow score from 0 to 100"),
                "evidenceScore" to Schema.integer(description = "Argument depth and evidence score from 0 to 100"),
                "clarityScore" to Schema.integer(description = "Grammar, diction, and clarity score from 0 to 100"),
                "summary" to Schema.string(description = "Encouraging 2-sentence editorial summary"),
                "strengths" to Schema.array(items = Schema.string(), description = "2-3 specific strengths"),
                "improvements" to Schema.array(items = Schema.string(), description = "2-4 actionable revision steps"),
                "grammarTips" to Schema.array(items = Schema.string(), description = "2-3 targeted style or grammar edits")
            )
        )
    }

    private fun generalModel(
        modelName: String,
        level: ThinkingLevel,
        systemInstructionText: String
    ): GenerativeModel = Firebase.ai.generativeModel(
        modelName = modelName,
        systemInstruction = content { text(systemInstructionText) },
        generationConfig = generationConfig {
            thinkingConfig = thinkingConfig {
                thinkingLevel = level
            }
        }
    )

    private fun jsonModel(
        modelName: String,
        level: ThinkingLevel,
        schema: Schema,
        maxTokens: Int
    ): GenerativeModel = Firebase.ai.generativeModel(
        modelName = modelName,
        generationConfig = generationConfig {
            responseMimeType = "application/json"
            responseSchema = schema
            maxOutputTokens = maxTokens
            thinkingConfig = thinkingConfig {
                thinkingLevel = level
            }
        }
    )

    private val primaryStudyWriter by lazy {
        generalModel(
            modelName = PRIMARY_MODEL,
            level = ThinkingLevel.LOW,
            systemInstructionText = "You are ScholarDesk AI, a concise, accurate academic study coach and writing editor. Use clean plain-text structure with clear headings and bullet points."
        )
    }

    private val fallbackStudyWriter by lazy {
        generalModel(
            modelName = FALLBACK_MODEL,
            level = ThinkingLevel.MINIMAL,
            systemInstructionText = "You are ScholarDesk AI, a concise, accurate academic study coach and writing editor. Use clean plain-text structure with clear headings and bullet points."
        )
    }

    private val primaryFlashcardModel by lazy {
        jsonModel(PRIMARY_MODEL, ThinkingLevel.LOW, flashcardSchema, 8192)
    }

    private val fallbackFlashcardModel by lazy {
        jsonModel(FALLBACK_MODEL, ThinkingLevel.MINIMAL, flashcardSchema, 8192)
    }

    private val primaryQuizModel by lazy {
        jsonModel(PRIMARY_MODEL, ThinkingLevel.LOW, quizSchema, 8192)
    }

    private val fallbackQuizModel by lazy {
        jsonModel(FALLBACK_MODEL, ThinkingLevel.MINIMAL, quizSchema, 8192)
    }

    private val primaryFeedbackModel by lazy {
        jsonModel(PRIMARY_MODEL, ThinkingLevel.LOW, feedbackSchema, 4096)
    }

    private val fallbackFeedbackModel by lazy {
        jsonModel(FALLBACK_MODEL, ThinkingLevel.MINIMAL, feedbackSchema, 4096)
    }

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) return true
        if (e is ServerException) {
            val msg = e.message.orEmpty().lowercase()
            if ("app check" in msg || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(msg)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(msg) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { it in msg }
        }
        return false
    }

    private suspend fun <T> runWithFallback(
        primary: GenerativeModel,
        fallback: GenerativeModel,
        block: suspend (GenerativeModel) -> T
    ): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primary) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out after ${PRIMARY_TIMEOUT_MS}ms; falling back", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) throw e
            Log.w(TAG, "Primary model hit transient error; falling back", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallback) }
    }

    suspend fun streamTutorReply(
        mode: StudyMode,
        subject: String,
        history: List<Pair<String, String>>,
        userMessage: String,
        image: Bitmap?,
        onChunk: (String) -> Unit,
        contentLanguage: ContentLanguage = defaultContentLanguage
    ): String {
        val sysText = "${mode.systemPrompt} Current subject focus: $subject. ${languageRule(contentLanguage)} Write cleanly without excessive markdown clutter."
        val primary = generalModel(PRIMARY_MODEL, ThinkingLevel.LOW, sysText)
        val fallback = generalModel(FALLBACK_MODEL, ThinkingLevel.MINIMAL, sysText)

        val chatHistory: List<Content> = history.takeLast(12).map { (role, text) ->
            content(role) { text(text) }
        }

        val promptContent = content("user") {
            if (image != null) {
                image(image)
            }
            text(userMessage.ifBlank { "Please analyze this study image and explain the key concepts clearly." })
        }

        return runWithFallback(primary, fallback) { model ->
            val chat = model.startChat(history = chatHistory)
            val buffer = StringBuilder()
            chat.sendMessageStream(promptContent).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    buffer.append(delta)
                    onChunk(buffer.toString())
                }
            }
            val result = buffer.toString()
            if (BuildConfig.DEBUG) {
                Log.d(TAG, "Tutor reply completed (${result.length} chars)")
            }
            result
        }
    }

    suspend fun generateFlashcards(
        topic: String,
        subject: String,
        difficulty: String,
        count: Int,
        contentLanguage: ContentLanguage = defaultContentLanguage
    ): List<GeneratedFlashcard> {
        val prompt = """
            Generate exactly $count high-quality study flashcards for a student preparing for an exam.
            Topic: $topic
            Subject: $subject
            Difficulty: $difficulty
            Each card needs a focused front question/term, a concise accurate back answer, and a helpful hint.
            ${languageRule(contentLanguage)}
        """.trimIndent()

        val rawJson = runWithFallback(primaryFlashcardModel, fallbackFlashcardModel) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                buffer.append(chunk.text.orEmpty())
            }
            buffer.toString()
        }

        if (rawJson.isBlank()) throw IllegalStateException("Model returned an empty flashcard response.")
        val root = JSONObject(rawJson)
        val arr = root.getJSONArray("cards")
        return (0 until arr.length()).map { idx ->
            val item = arr.getJSONObject(idx)
            GeneratedFlashcard(
                front = item.getString("front").trim(),
                back = item.getString("back").trim(),
                hint = item.optString("hint", "").trim()
            )
        }
    }

    suspend fun generateQuiz(
        topic: String,
        subject: String,
        difficulty: String,
        count: Int,
        contentLanguage: ContentLanguage = defaultContentLanguage
    ): List<GeneratedQuizQuestion> {
        val prompt = """
            Generate exactly $count exam-style multiple choice questions with 4 distinct options each.
            Topic: $topic
            Subject: $subject
            Difficulty: $difficulty
            Set correctIndex to 0 for optionA, 1 for optionB, 2 for optionC, or 3 for optionD.
            Include a concise explanation for the correct answer.
            ${languageRule(contentLanguage)}
        """.trimIndent()

        val rawJson = runWithFallback(primaryQuizModel, fallbackQuizModel) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                buffer.append(chunk.text.orEmpty())
            }
            buffer.toString()
        }

        if (rawJson.isBlank()) throw IllegalStateException("Model returned an empty quiz response.")
        val root = JSONObject(rawJson)
        val arr = root.getJSONArray("questions")
        return (0 until arr.length()).map { idx ->
            val item = arr.getJSONObject(idx)
            GeneratedQuizQuestion(
                question = item.getString("question").trim(),
                optionA = item.getString("optionA").trim(),
                optionB = item.getString("optionB").trim(),
                optionC = item.getString("optionC").trim(),
                optionD = item.getString("optionD").trim(),
                correctIndex = item.optInt("correctIndex", 0).coerceIn(0, 3),
                explanation = item.optString("explanation", "").trim()
            )
        }
    }

    suspend fun reviewEssay(
        title: String,
        essayType: EssayType,
        thesis: String,
        contentText: String
    ): EssayFeedback {
        val prompt = """
            Evaluate this student essay using an encouraging, constructive academic rubric.
            Title: $title
            Type: ${essayType.label}
            Thesis Statement: ${thesis.ifBlank { "(Not separately specified)" }}
            Essay Draft:
            $contentText
        """.trimIndent()

        val rawJson = runWithFallback(primaryFeedbackModel, fallbackFeedbackModel) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                buffer.append(chunk.text.orEmpty())
            }
            buffer.toString()
        }

        if (rawJson.isBlank()) throw IllegalStateException("Model returned an empty feedback response.")
        val json = JSONObject(rawJson)
        fun readList(key: String): List<String> {
            val array = json.optJSONArray(key) ?: return emptyList()
            return (0 until array.length()).map { array.getString(it).trim() }.filter { it.isNotBlank() }
        }
        return EssayFeedback(
            overallScore = json.optInt("overallScore", 75).coerceIn(0, 100),
            thesisScore = json.optInt("thesisScore", 75).coerceIn(0, 100),
            structureScore = json.optInt("structureScore", 75).coerceIn(0, 100),
            evidenceScore = json.optInt("evidenceScore", 75).coerceIn(0, 100),
            clarityScore = json.optInt("clarityScore", 75).coerceIn(0, 100),
            summary = json.optString("summary", ""),
            strengths = readList("strengths"),
            improvements = readList("improvements"),
            grammarTips = readList("grammarTips")
        )
    }

    suspend fun streamEssayOutline(
        title: String,
        essayType: EssayType,
        promptText: String,
        thesis: String,
        targetWords: Int,
        onChunk: (String) -> Unit
    ): String {
        val request = """
            Create a structured, exam-ready essay outline for a student.
            Title: ${title.ifBlank { "Untitled Essay" }}
            Essay Type: ${essayType.label}
            Assignment Prompt: ${promptText.ifBlank { title }}
            Working Thesis: ${thesis.ifBlank { "Suggest a strong, debatable thesis statement." }}
            Target Length: ~$targetWords words

            Include:
            I. Introduction (Hook, Context, Thesis)
            II–IV. Body Paragraphs (Topic Sentence, Evidence/Analysis ideas, Transition)
            V. Counterargument & Rebuttal (if argumentative/persuasive) or Deeper Synthesis
            VI. Conclusion (Restated Insight & Broader Takeaway)
        """.trimIndent()
        return streamWriter(request, onChunk)
    }

    suspend fun streamPolishText(
        draft: String,
        tone: PolishTone,
        onChunk: (String) -> Unit
    ): String {
        val request = """
            Revise the student's text below to ${tone.instruction}.
            Keep the revised draft authentic to a strong student writer (do not invent fake citations).
            Return only the revised text, ready to paste into the essay.

            Original text:
            $draft
        """.trimIndent()
        return streamWriter(request, onChunk)
    }

    suspend fun streamSummary(
        title: String,
        contentText: String,
        onChunk: (String) -> Unit
    ): String {
        val request = """
            Summarize these student study notes into a tight, scannable revision guide with:
            - Core Takeaway (1 sentence)
            - Key Points (bullet list)
            - Exam Tip
            
            Note Title: $title
            Notes:
            $contentText
        """.trimIndent()
        return streamWriter(request, onChunk)
    }

    suspend fun streamCitation(
        sourceDetails: String,
        style: CitationStyle,
        onChunk: (String) -> Unit
    ): String {
        val request = """
            Format the following source details into a clean, accurate ${style.label} bibliography citation AND a matching in-text citation example.
            If any detail is missing (like year or publisher), insert a clear bracketed placeholder rather than inventing fake facts.
            
            Source details:
            $sourceDetails
        """.trimIndent()
        return streamWriter(request, onChunk)
    }

    private val paperComparisonSchema by lazy {
        Schema.obj(
            properties = mapOf(
                "overview" to Schema.string(description = "Clear 2-3 sentence summary comparing all uploaded sources"),
                "mostAskedTopics" to Schema.array(
                    items = Schema.obj(
                        properties = mapOf(
                            "rank" to Schema.integer(description = "Rank starting from 1"),
                            "topic" to Schema.string(description = "High-yield topic name"),
                            "frequency" to Schema.string(description = "e.g., 'Asked 5 times' or 'Very High'"),
                            "priority" to Schema.string(description = "High, Medium, or Review"),
                            "weightEstimate" to Schema.string(description = "e.g., '~18% weight'"),
                            "appearsInSources" to Schema.string(description = "Which files/links contain this topic"),
                            "studyTip" to Schema.string(description = "Focused 1-sentence preparation tip")
                        )
                    ),
                    description = "6 to 10 most frequently asked topics ranked by frequency"
                ),
                "mostAskedQuestions" to Schema.array(
                    items = Schema.obj(
                        properties = mapOf(
                            "rank" to Schema.integer(description = "Rank starting from 1"),
                            "question" to Schema.string(description = "Repeated or high-probability exam question"),
                            "topicTag" to Schema.string(description = "Short topic label"),
                            "frequency" to Schema.string(description = "e.g., '3/3 papers' or 'Repeated 2x'"),
                            "questionType" to Schema.string(description = "MCQ, Short Answer, Essay, Numerical, or Concept"),
                            "keyPointsAnswer" to Schema.string(description = "Concise model answer or key bullet points")
                        )
                    ),
                    description = "6 to 10 most repeated or highest-probability questions"
                ),
                "preparationStrategy" to Schema.array(
                    items = Schema.string(),
                    description = "3 to 5 concrete revision steps ordered by priority"
                )
            )
        )
    }

    private val careerSchema by lazy {
        val pathItemSchema = Schema.obj(
            properties = mapOf(
                "title" to Schema.string(description = "Specific career role, degree, exam, or certification name"),
                "trackType" to Schema.string(description = "Category label such as Government Exam, Higher Education, Career Role, or Certification"),
                "timeline" to Schema.string(description = "Typical duration or prep timeline"),
                "whyItFits" to Schema.string(description = "Concrete explanation tied to the student's selected qualifications"),
                "keyExamsOrSteps" to Schema.array(items = Schema.string(), description = "2 to 4 actionable exams or steps"),
                "salaryOrOutcome" to Schema.string(description = "Realistic pay range or career outcome")
            )
        )
        Schema.obj(
            properties = mapOf(
                "profileSummary" to Schema.string(description = "2-3 sentence synthesis of the student's combined qualifications"),
                "bestFitPaths" to Schema.array(items = pathItemSchema, description = "3 top overall career paths"),
                "higherEducationOptions" to Schema.array(items = pathItemSchema, description = "3 higher education options"),
                "govtExamMatches" to Schema.array(items = pathItemSchema, description = "3 to 4 eligible government exams"),
                "recommendedCertifications" to Schema.array(items = pathItemSchema, description = "3 high-ROI professional certifications"),
                "immediateNextSteps" to Schema.array(items = Schema.string(), description = "4 concrete steps to take this month")
            )
        )
    }

    private val primaryPaperModel by lazy {
        jsonModel(PRIMARY_MODEL, ThinkingLevel.LOW, paperComparisonSchema, 8192)
    }

    private val fallbackPaperModel by lazy {
        jsonModel(FALLBACK_MODEL, ThinkingLevel.MINIMAL, paperComparisonSchema, 8192)
    }

    private val primaryCareerModel by lazy {
        jsonModel(PRIMARY_MODEL, ThinkingLevel.LOW, careerSchema, 8192)
    }

    private val fallbackCareerModel by lazy {
        jsonModel(FALLBACK_MODEL, ThinkingLevel.MINIMAL, careerSchema, 8192)
    }

    suspend fun compareStudySources(
        sources: List<UploadedSource>,
        targetExam: String
    ): PaperComparisonResult {
        val promptContent = content("user") {
            text(
                """
                You are an expert exam analyst. Carefully compare ALL uploaded documents, notes, PDFs, and web pages below.
                Target exam / course (if specified): ${targetExam.ifBlank { "General Exam Preparation" }}
                Total sources: ${sources.size}
                Sources list: ${sources.joinToString(", ") { "${it.name} (${it.kind.label})" }}

                Identify:
                1. The MOST FREQUENTLY ASKED / overlapping TOPICS ranked by exam importance and repetition across sources.
                2. The MOST REPEATED or HIGH-PROBABILITY QUESTIONS (reworded cleanly if similar across papers) with concise key-point answers.
                3. A crisp prioritized preparation strategy.
                Do not invent unrelated filler — ground every topic and question strictly in the provided materials.
                """.trimIndent()
            )
            sources.forEachIndexed { idx, src ->
                if (src.extractedText.isNotBlank()) {
                    text("\n--- SOURCE ${idx + 1}: ${src.name} (${src.kind.label}) ---\n${src.extractedText.take(10_000)}")
                }
                if (src.pageBitmaps.isNotEmpty()) {
                    text("\n--- SOURCE ${idx + 1} (${src.name}, PDF pages) ---")
                    src.pageBitmaps.take(3).forEach { bmp -> image(bmp) }
                }
            }
        }

        val rawJson = runWithFallback(primaryPaperModel, fallbackPaperModel) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(promptContent).collect { chunk ->
                buffer.append(chunk.text.orEmpty())
            }
            buffer.toString()
        }

        if (rawJson.isBlank()) throw IllegalStateException("Model returned an empty comparison report.")
        val root = JSONObject(rawJson)
        val topicsArr = root.optJSONArray("mostAskedTopics")
        val topics = if (topicsArr == null) emptyList() else (0 until topicsArr.length()).map { i ->
            val o = topicsArr.getJSONObject(i)
            MostAskedTopic(
                rank = o.optInt("rank", i + 1),
                topic = o.optString("topic").trim(),
                frequency = o.optString("frequency", "High").trim(),
                priority = o.optString("priority", "High").trim(),
                weightEstimate = o.optString("weightEstimate", "").trim(),
                appearsInSources = o.optString("appearsInSources", "").trim(),
                studyTip = o.optString("studyTip", "").trim()
            )
        }.filter { it.topic.isNotBlank() }

        val qsArr = root.optJSONArray("mostAskedQuestions")
        val questions = if (qsArr == null) emptyList() else (0 until qsArr.length()).map { i ->
            val o = qsArr.getJSONObject(i)
            MostAskedQuestion(
                rank = o.optInt("rank", i + 1),
                question = o.optString("question").trim(),
                topicTag = o.optString("topicTag", "General").trim(),
                frequency = o.optString("frequency", "Repeated").trim(),
                questionType = o.optString("questionType", "Concept").trim(),
                keyPointsAnswer = o.optString("keyPointsAnswer", "").trim()
            )
        }.filter { it.question.isNotBlank() }

        val stratArr = root.optJSONArray("preparationStrategy")
        val strategy = if (stratArr == null) emptyList() else (0 until stratArr.length()).map {
            stratArr.getString(it).trim()
        }.filter { it.isNotBlank() }

        return PaperComparisonResult(
            overview = root.optString("overview", "").trim(),
            sourcesCompared = sources.size,
            mostAskedTopics = topics,
            mostAskedQuestions = questions,
            preparationStrategy = strategy
        )
    }

    suspend fun generateCareerPaths(
        qualifications: List<String>,
        goalArea: String,
        interests: String
    ): CareerRecommendationResult {
        val prompt = """
            You are an expert career counselor, higher education advisor, and government exam strategist.
            The student holds or is pursuing ALL of the following educational qualifications simultaneously:
            ${qualifications.joinToString("\n") { "- $it" }}
            Primary Focus Goal: $goalArea
            Personal Interests / Preferences: ${interests.ifBlank { "Open to high-growth, stable, and impactful options" }}

            Give practical, realistic, actionable guidance tailored specifically to the COMBINATION of qualifications above:
            - 3 bestFitPaths combining their unique qualification mix
            - 3 higherEducationOptions (bridge degrees, lateral entry, PG diplomas, Master's, or Ph.D. tracks)
            - 3 to 4 govtExamMatches they are genuinely eligible for (be accurate on degree/diploma/12th/10th requirements; mention both Indian central/state exams and global/public-service options when relevant)
            - 3 recommendedCertifications (high-ROI industry or licensing credentials)
            - 4 immediateNextSteps they can execute this month.
        """.trimIndent()

        val rawJson = runWithFallback(primaryCareerModel, fallbackCareerModel) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                buffer.append(chunk.text.orEmpty())
            }
            buffer.toString()
        }

        if (rawJson.isBlank()) throw IllegalStateException("Model returned an empty career roadmap.")
        val root = JSONObject(rawJson)

        fun readPathList(key: String): List<RecommendedPathItem> {
            val arr = root.optJSONArray(key) ?: return emptyList()
            return (0 until arr.length()).map { i ->
                val o = arr.getJSONObject(i)
                val stepsArr = o.optJSONArray("keyExamsOrSteps")
                val steps = if (stepsArr == null) emptyList() else (0 until stepsArr.length()).map {
                    stepsArr.getString(it).trim()
                }.filter { it.isNotBlank() }
                RecommendedPathItem(
                    title = o.optString("title").trim(),
                    trackType = o.optString("trackType").trim(),
                    timeline = o.optString("timeline").trim(),
                    whyItFits = o.optString("whyItFits").trim(),
                    keyExamsOrSteps = steps,
                    salaryOrOutcome = o.optString("salaryOrOutcome").trim()
                )
            }.filter { it.title.isNotBlank() }
        }

        val nextArr = root.optJSONArray("immediateNextSteps")
        val nextSteps = if (nextArr == null) emptyList() else (0 until nextArr.length()).map {
            nextArr.getString(it).trim()
        }.filter { it.isNotBlank() }

        return CareerRecommendationResult(
            profileSummary = root.optString("profileSummary", "").trim(),
            bestFitPaths = readPathList("bestFitPaths"),
            higherEducationOptions = readPathList("higherEducationOptions"),
            govtExamMatches = readPathList("govtExamMatches"),
            recommendedCertifications = readPathList("recommendedCertifications"),
            immediateNextSteps = nextSteps
        )
    }

    private suspend fun streamWriter(prompt: String, onChunk: (String) -> Unit): String {
        return runWithFallback(primaryStudyWriter, fallbackStudyWriter) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    buffer.append(delta)
                    onChunk(buffer.toString())
                }
            }
            buffer.toString()
        }
    }

    // --- Extended AI Capabilities ---
    private val currentAffairsSchema by lazy {
        Schema.obj(
            properties = mapOf(
                "title" to Schema.string(description = "Short digest title"),
                "overview" to Schema.string(description = "2-sentence overview of this exam briefing"),
                "items" to Schema.array(
                    items = Schema.obj(
                        properties = mapOf(
                            "category" to Schema.string(description = "Polity, Economy, Science & Tech, International, Environment, or Static GK"),
                            "headline" to Schema.string(description = "Concise high-yield headline"),
                            "keyPoints" to Schema.string(description = "3 tight factual bullet points separated by newlines"),
                            "examTakeaway" to Schema.string(description = "Likely prelims/mains exam angle")
                        )
                    ),
                    description = "6 high-yield study briefing items"
                )
            )
        )
    }

    private val syllabusSchema by lazy {
        Schema.obj(
            properties = mapOf(
                "topics" to Schema.array(
                    items = Schema.obj(
                        properties = mapOf(
                            "moduleName" to Schema.string(description = "Subject section or unit name"),
                            "topicName" to Schema.string(description = "Specific syllabus topic to study"),
                            "priority" to Schema.string(description = "High, Core, or Review")
                        )
                    ),
                    description = "Structured syllabus checklist topics"
                )
            )
        )
    }

    private val handwritingSchema by lazy {
        Schema.obj(
            properties = mapOf(
                "extractedText" to Schema.string(description = "Cleanly transcribed text, equations, or notes from the image"),
                "score" to Schema.integer(description = "0 to 100 rubric score when grading, or 0 for pure transcription"),
                "summary" to Schema.string(description = "Short summary of the notes or concise grading verdict"),
                "strengths" to Schema.array(items = Schema.string(), description = "2-3 strengths"),
                "missingPoints" to Schema.array(items = Schema.string(), description = "2-3 missing key points or formula checks"),
                "improvedVersion" to Schema.string(description = "Clean, structured study version or improved model answer")
            )
        )
    }

    private val interviewSchema by lazy {
        Schema.obj(
            properties = mapOf(
                "overallScore" to Schema.integer(description = "Overall score 0-100"),
                "clarityScore" to Schema.integer(description = "Clarity score 0-100"),
                "structureScore" to Schema.integer(description = "Structure / STAR method score 0-100"),
                "depthScore" to Schema.integer(description = "Content depth score 0-100"),
                "confidenceScore" to Schema.integer(description = "Tone and poise score 0-100"),
                "summary" to Schema.string(description = "Encouraging 2-sentence panel verdict"),
                "strengths" to Schema.array(items = Schema.string(), description = "2-3 strengths"),
                "improvements" to Schema.array(items = Schema.string(), description = "2-3 specific improvements"),
                "sampleStrongAnswer" to Schema.string(description = "Concise model high-scoring spoken answer")
            )
        )
    }

    private val primaryAffairsModel by lazy { jsonModel(PRIMARY_MODEL, ThinkingLevel.LOW, currentAffairsSchema, 6144) }
    private val fallbackAffairsModel by lazy { jsonModel(FALLBACK_MODEL, ThinkingLevel.MINIMAL, currentAffairsSchema, 6144) }

    private val primarySyllabusModel by lazy { jsonModel(PRIMARY_MODEL, ThinkingLevel.LOW, syllabusSchema, 6144) }
    private val fallbackSyllabusModel by lazy { jsonModel(FALLBACK_MODEL, ThinkingLevel.MINIMAL, syllabusSchema, 6144) }

    private val primaryHandwritingModel by lazy { jsonModel(PRIMARY_MODEL, ThinkingLevel.LOW, handwritingSchema, 6144) }
    private val fallbackHandwritingModel by lazy { jsonModel(FALLBACK_MODEL, ThinkingLevel.MINIMAL, handwritingSchema, 6144) }

    private val primaryInterviewModel by lazy { jsonModel(PRIMARY_MODEL, ThinkingLevel.LOW, interviewSchema, 4096) }
    private val fallbackInterviewModel by lazy { jsonModel(FALLBACK_MODEL, ThinkingLevel.MINIMAL, interviewSchema, 4096) }

    suspend fun generateCurrentAffairsDigest(
        examFocus: String,
        contentLanguage: ContentLanguage = defaultContentLanguage
    ): CurrentAffairsDigestResult {
        val today = java.text.SimpleDateFormat("MMMM d, yyyy", java.util.Locale.US).format(java.util.Date())
        val prompt = """
            Create a crisp competitive-exam Current Affairs & Static GK Study Digest for $today focused on: $examFocus.
            Cover high-yield recurring exam pillars: Polity & Constitution, Economy & Finance, Science & Tech, Environment & Climate, International Relations, and Static GK.
            Focus on durable factual concepts, key frameworks, constitutional articles, economic terms, and global institutions so students can revise reliably even offline.
            Do NOT fabricate breaking headlines with unverified dates — focus on enduring exam-relevant briefings and key static GK linkages.
            ${languageRule(contentLanguage)}
        """.trimIndent()

        val rawJson = runWithFallback(primaryAffairsModel, fallbackAffairsModel) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { buffer.append(it.text.orEmpty()) }
            buffer.toString()
        }
        if (rawJson.isBlank()) throw IllegalStateException("Empty briefing response.")
        val root = JSONObject(rawJson)
        val arr = root.optJSONArray("items")
        val items = if (arr == null) emptyList() else (0 until arr.length()).map { i ->
            val o = arr.getJSONObject(i)
            CurrentAffairsItem(
                category = o.optString("category", "General").trim(),
                headline = o.optString("headline").trim(),
                keyPoints = o.optString("keyPoints").trim(),
                examTakeaway = o.optString("examTakeaway").trim()
            )
        }.filter { it.headline.isNotBlank() }
        return CurrentAffairsDigestResult(
            title = root.optString("title", "Daily GK & Affairs Digest").trim(),
            overview = root.optString("overview", "").trim(),
            items = items
        )
    }

    suspend fun extractSyllabusTopics(
        sources: List<UploadedSource>,
        examTitle: String
    ): List<ExtractedSyllabusTopic> {
        val promptContent = content("user") {
            text(
                """
                Extract a clean, structured study syllabus checklist from the provided document(s) or text.
                Exam / Course: ${examTitle.ifBlank { "General Exam" }}
                Return 8 to 24 concrete, actionable study topics grouped under concise moduleName headings.
                Assign priority as High, Core, or Review based on exam importance.
                """.trimIndent()
            )
            sources.forEachIndexed { idx, src ->
                if (src.extractedText.isNotBlank()) {
                    text("\n--- SOURCE ${idx + 1}: ${src.name} ---\n${src.extractedText.take(12_000)}")
                }
                if (src.pageBitmaps.isNotEmpty()) {
                    src.pageBitmaps.take(3).forEach { bmp -> image(bmp) }
                }
            }
        }
        val rawJson = runWithFallback(primarySyllabusModel, fallbackSyllabusModel) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(promptContent).collect { buffer.append(it.text.orEmpty()) }
            buffer.toString()
        }
        if (rawJson.isBlank()) throw IllegalStateException("Empty syllabus extraction response.")
        val arr = JSONObject(rawJson).optJSONArray("topics") ?: return emptyList()
        return (0 until arr.length()).map { i ->
            val o = arr.getJSONObject(i)
            ExtractedSyllabusTopic(
                moduleName = o.optString("moduleName", "Core Unit").trim(),
                topicName = o.optString("topicName").trim(),
                priority = o.optString("priority", "Core").trim()
            )
        }.filter { it.topicName.isNotBlank() }
    }

    suspend fun scanHandwrittenOrGradeAnswer(
        bitmap: Bitmap,
        mode: String, // "OCR" or "GRADE"
        questionPrompt: String
    ): HandwrittenEvaluationResult {
        val instruction = if (mode == "GRADE") {
            "Transcribe this handwritten exam answer accurately AND grade it strictly out of 100 against competitive/academic rubric standards. Question context: ${questionPrompt.ifBlank { "Infer question from image" }}."
        } else {
            "Transcribe ALL handwritten text, bullet notes, or mathematical/scientific formulas cleanly from this image. Set score to 0. Provide a clean structured revision note in improvedVersion."
        }
        val promptContent = content("user") {
            image(bitmap)
            text(instruction)
        }
        val rawJson = runWithFallback(primaryHandwritingModel, fallbackHandwritingModel) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(promptContent).collect { buffer.append(it.text.orEmpty()) }
            buffer.toString()
        }
        if (rawJson.isBlank()) throw IllegalStateException("Empty scan response.")
        val root = JSONObject(rawJson)
        fun readStrList(key: String): List<String> {
            val a = root.optJSONArray(key) ?: return emptyList()
            return (0 until a.length()).map { a.getString(it).trim() }.filter { it.isNotBlank() }
        }
        return HandwrittenEvaluationResult(
            extractedText = root.optString("extractedText").trim(),
            mode = mode,
            score = root.optInt("score", 0).coerceIn(0, 100),
            summary = root.optString("summary").trim(),
            strengths = readStrList("strengths"),
            missingPoints = readStrList("missingPoints"),
            improvedVersion = root.optString("improvedVersion").trim()
        )
    }

    suspend fun generateInterviewQuestion(track: String, roleOrTopic: String): String {
        val prompt = """
            You are an experienced interview panelist for: $track.
            Focus area / role / thesis topic: ${roleOrTopic.ifBlank { "General panel round" }}.
            Ask ONE realistic, thought-provoking interview or viva question (1-2 sentences only, no preamble).
        """.trimIndent()
        return streamWriter(prompt) {}
            .trim()
            .removeSurrounding("\"")
    }

    suspend fun evaluateInterviewAnswer(
        track: String,
        question: String,
        answerText: String
    ): InterviewFeedbackResult {
        val prompt = """
            Evaluate this student's spoken/typed interview answer for: $track.
            Question asked: $question
            Candidate answer: $answerText
            Score fairly on clarity, structure (STAR / logical framing), content depth, and poise/confidence.
            Provide a concise sampleStrongAnswer demonstrating how to answer crisply in ~45 seconds.
        """.trimIndent()
        val rawJson = runWithFallback(primaryInterviewModel, fallbackInterviewModel) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { buffer.append(it.text.orEmpty()) }
            buffer.toString()
        }
        if (rawJson.isBlank()) throw IllegalStateException("Empty interview evaluation response.")
        val root = JSONObject(rawJson)
        fun readStrList(key: String): List<String> {
            val a = root.optJSONArray(key) ?: return emptyList()
            return (0 until a.length()).map { a.getString(it).trim() }.filter { it.isNotBlank() }
        }
        return InterviewFeedbackResult(
            overallScore = root.optInt("overallScore", 70).coerceIn(0, 100),
            clarityScore = root.optInt("clarityScore", 70).coerceIn(0, 100),
            structureScore = root.optInt("structureScore", 70).coerceIn(0, 100),
            depthScore = root.optInt("depthScore", 70).coerceIn(0, 100),
            confidenceScore = root.optInt("confidenceScore", 70).coerceIn(0, 100),
            summary = root.optString("summary").trim(),
            strengths = readStrList("strengths"),
            improvements = readStrList("improvements"),
            sampleStrongAnswer = root.optString("sampleStrongAnswer").trim()
        )
    }

    // --- Question Paper Solver & OMR Answer Sheet Evaluator ---
    private val omrEvalSchema by lazy {
        Schema.obj(
            properties = mapOf(
                "examTitle" to Schema.string(description = "Detected or provided exam/paper title"),
                "summary" to Schema.string(description = "Concise 2-sentence verdict of paper or OMR check"),
                "items" to Schema.array(
                    items = Schema.obj(
                        properties = mapOf(
                            "questionNumber" to Schema.integer(description = "Question number starting from 1"),
                            "questionText" to Schema.string(description = "Concise question text or short label"),
                            "markedAnswer" to Schema.string(description = "Student marked bubble/option e.g. A, B, C, D, BLANK, MULTIPLE, or '-' in solve mode"),
                            "correctAnswer" to Schema.string(description = "Correct option letter or concise answer"),
                            "status" to Schema.string(description = "One of: CORRECT, WRONG, UNATTEMPTED, INVALID, SOLVED"),
                            "explanation" to Schema.string(description = "Short clear reasoning for the correct answer")
                        )
                    ),
                    description = "Every detected question and/or OMR row checked in numerical order"
                )
            )
        )
    }

    private val subjectFactsSchema by lazy {
        Schema.obj(
            properties = mapOf(
                "title" to Schema.string(description = "Topic title for these important exam facts"),
                "subject" to Schema.string(description = "Subject name"),
                "targetExams" to Schema.string(description = "Relevant national and state exams"),
                "facts" to Schema.array(
                    items = Schema.string(),
                    description = "10 to 15 crisp, high-yield factual one-liners for competitive exams"
                ),
                "quickMnemonic" to Schema.string(description = "Short memory trick or revision tip")
            )
        )
    }

    private val primaryOmrModel by lazy { jsonModel(PRIMARY_MODEL, ThinkingLevel.LOW, omrEvalSchema, 8192) }
    private val fallbackOmrModel by lazy { jsonModel(FALLBACK_MODEL, ThinkingLevel.MINIMAL, omrEvalSchema, 8192) }

    private val primaryFactsModel by lazy { jsonModel(PRIMARY_MODEL, ThinkingLevel.LOW, subjectFactsSchema, 6144) }
    private val fallbackFactsModel by lazy { jsonModel(FALLBACK_MODEL, ThinkingLevel.MINIMAL, subjectFactsSchema, 6144) }

    suspend fun evaluatePaperOrOmr(
        mode: String, // "SOLVE_PAPER" or "CHECK_OMR"
        questionImages: List<Bitmap>,
        omrSheetImage: Bitmap?,
        questionOrKeyText: String,
        examTitle: String,
        positiveMarks: Float,
        negativeMarks: Float,
        batchLabel: String = ""
    ): PaperOmrEvaluationResult {
        val batchNote = if (batchLabel.isNotBlank()) "\nBatch context: $batchLabel. Preserve exact printed question numbers." else ""
        val promptContent = content("user") {
            if (mode == "CHECK_OMR") {
                text(
                    """
                    You are an ultra-careful OMR & Answer Sheet Evaluator for competitive exams.
                    Exam / Paper title: ${examTitle.ifBlank { "Competitive Exam Sheet" }}
                    Marking scheme: +$positiveMarks for CORRECT, -$negativeMarks for WRONG, 0 for UNATTEMPTED/BLANK.$batchNote

                    Instructions:
                    1. Examine the QUESTION PAPER / ANSWER KEY (images and/or text provided) to determine the exact correct option (A/B/C/D/E) or answer for every question number.
                    2. Examine the student's OMR / MARKED ANSWER SHEET image carefully row-by-row to read which bubble/option is darkened/filled for each question number.
                    3. If a bubble is empty mark markedAnswer = "BLANK" and status = "UNATTEMPTED".
                    4. If two or more bubbles are filled for one question mark markedAnswer = "MULTIPLE" and status = "INVALID".
                    5. Compare markedAnswer vs correctAnswer accurately and set status to "CORRECT", "WRONG", "UNATTEMPTED", or "INVALID".
                    6. Provide a concise explanation for every question's correct answer.
                    Return ALL detected questions in this batch in ascending numerical order.
                    """.trimIndent()
                )
            } else {
                text(
                    """
                    You are an expert exam solver. Read EVERY question from the uploaded question paper image(s) and/or text.
                    Exam / Paper title: ${examTitle.ifBlank { "Question Paper Solutions" }}$batchNote
                    Solve every question accurately using exact printed question numbers.
                    Set markedAnswer = "-", status = "SOLVED", correctAnswer to the exact option letter + answer text (e.g. "B) Article 32"), and give a clear step-by-step concise explanation.
                    """.trimIndent()
                )
            }

            if (questionOrKeyText.isNotBlank()) {
                text("\n--- QUESTION PAPER / ANSWER KEY TEXT ---\n${questionOrKeyText.take(18_000)}")
            }
            if (questionImages.isNotEmpty()) {
                text("\n--- QUESTION PAPER / ANSWER KEY IMAGE(S) ---")
                questionImages.take(4).forEach { bmp -> image(bmp) }
            }
            if (omrSheetImage != null) {
                text("\n--- STUDENT OMR / MARKED ANSWER SHEET IMAGE ---")
                image(omrSheetImage)
            }
        }

        val rawJson = runWithFallback(primaryOmrModel, fallbackOmrModel) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(promptContent).collect { buffer.append(it.text.orEmpty()) }
            buffer.toString()
        }
        if (rawJson.isBlank()) throw IllegalStateException("Empty evaluation response from AI.")
        val root = JSONObject(rawJson)
        val arr = root.optJSONArray("items")
        val items = if (arr == null) emptyList() else (0 until arr.length()).map { i ->
            val o = arr.getJSONObject(i)
            EvaluatedQuestionItem(
                questionNumber = o.optInt("questionNumber", i + 1),
                questionText = o.optString("questionText").trim(),
                markedAnswer = o.optString("markedAnswer", "-").trim(),
                correctAnswer = o.optString("correctAnswer").trim(),
                status = o.optString("status", if (mode == "CHECK_OMR") "UNATTEMPTED" else "SOLVED").trim().uppercase(),
                explanation = o.optString("explanation").trim()
            )
        }.sortedBy { it.questionNumber }

        return PaperOmrEvaluationResult(
            mode = mode,
            examTitle = root.optString("examTitle", examTitle.ifBlank { "Exam Evaluation" }).trim(),
            summary = root.optString("summary", "").trim(),
            positivePerQuestion = positiveMarks,
            negativePerQuestion = negativeMarks,
            items = items
        )
    }

    suspend fun generateSubjectFacts(
        subject: String,
        topic: String,
        examScope: String,
        contentLanguage: ContentLanguage = defaultContentLanguage
    ): AiFactCardResult {
        val prompt = """
            Generate 12 crisp, high-yield, exam-accurate IMPORTANT FACTS & ONE-LINERS for revision.
            Subject: $subject
            Topic: $topic
            Target Exam Scope (National / State): ${examScope.ifBlank { "All National & State Competitive Exams (UPSC, SSC, Banking, Railways, Defence, State PSC)" }}
            Focus strictly on durable, verifiable facts (constitutional articles, years, formulas, treaties, SI units, rivers, schemes, awards, state heritage).
            Keep each fact concise (1 sentence max) and include a quickMnemonic or memory hook.
            ${languageRule(contentLanguage)}
        """.trimIndent()
        val rawJson = runWithFallback(primaryFactsModel, fallbackFactsModel) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { buffer.append(it.text.orEmpty()) }
            buffer.toString()
        }
        if (rawJson.isBlank()) throw IllegalStateException("Empty facts response.")
        val root = JSONObject(rawJson)
        val arr = root.optJSONArray("facts")
        val facts = if (arr == null) emptyList() else (0 until arr.length()).map {
            arr.getString(it).trim()
        }.filter { it.isNotBlank() }
        return AiFactCardResult(
            title = root.optString("title", topic).trim(),
            subject = root.optString("subject", subject).trim(),
            targetExams = root.optString("targetExams", examScope).trim(),
            facts = facts,
            quickMnemonic = root.optString("quickMnemonic", "").trim()
        )
    }

    private val resumeSchema by lazy {
        Schema.obj(
            properties = mapOf(
                "fullName" to Schema.string(description = "Candidate full name"),
                "headline" to Schema.string(description = "Short target role or qualification headline"),
                "email" to Schema.string(description = "Email address if present"),
                "phone" to Schema.string(description = "Phone number if present"),
                "address" to Schema.string(description = "City, district, state or address"),
                "objective" to Schema.string(description = "Concise 1-2 sentence career objective"),
                "education" to Schema.string(description = "Education entries separated by newlines"),
                "skills" to Schema.string(description = "Comma-separated skills, tools, typing, computer courses"),
                "experience" to Schema.string(description = "Experience, internships or projects separated by newlines"),
                "certifications" to Schema.string(description = "Certificates, awards or exams separated by newlines"),
                "languages" to Schema.string(description = "Languages known comma-separated")
            )
        )
    }

    private val primaryResumeModel by lazy { jsonModel(PRIMARY_MODEL, ThinkingLevel.LOW, resumeSchema, 4096) }
    private val fallbackResumeModel by lazy { jsonModel(FALLBACK_MODEL, ThinkingLevel.MINIMAL, resumeSchema, 4096) }

    suspend fun extractResumeFields(
        extractedText: String,
        images: List<Bitmap>
    ): com.example.core.ResumeDraft {
        val promptContent = content {
            text(
                """
                You are an expert Indian resume and bio-data extractor.
                Read all provided text and document/certificate/ID/photo images carefully.
                Extract accurate factual details into the JSON fields below.
                Leave a field empty "" if not present — NEVER invent fake degrees, employers, phone numbers, or emails.
                Write a concise professional career objective only if the candidate's background is clear.
                Format education, experience, and certifications with one clear line per item (separated by '\n').
                """.trimIndent()
            )
            if (extractedText.isNotBlank()) {
                text("\n--- EXTRACTED DOCUMENT TEXT ---\n${extractedText.take(18_000)}")
            }
            if (images.isNotEmpty()) {
                text("\n--- UPLOADED DOCUMENT / PHOTO / PDF PAGE IMAGE(S) ---")
                images.take(5).forEach { bmp -> image(bmp) }
            }
        }
        val rawJson = runWithFallback(primaryResumeModel, fallbackResumeModel) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(promptContent).collect { buffer.append(it.text.orEmpty()) }
            buffer.toString()
        }
        if (rawJson.isBlank()) throw IllegalStateException("Empty resume extraction response.")
        val root = JSONObject(rawJson)
        return com.example.core.ResumeDraft(
            fullName = root.optString("fullName").trim(),
            headline = root.optString("headline").trim(),
            email = root.optString("email").trim(),
            phone = root.optString("phone").trim(),
            address = root.optString("address").trim(),
            objective = root.optString("objective").trim(),
            education = root.optString("education").trim(),
            skills = root.optString("skills").trim(),
            experience = root.optString("experience").trim(),
            certifications = root.optString("certifications").trim(),
            languages = root.optString("languages").trim().ifBlank { "Hindi, English" }
        )
    }

    data class GroundedWebSource(
        val title: String,
        val uri: String,
        val domain: String
    )

    data class GroundedExamSearchResult(
        val summaryText: String,
        val webSources: List<GroundedWebSource>,
        val webSearchQueries: List<String>
    )

    private fun googleSearchModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            generationConfig = generationConfig {
                maxOutputTokens = 4096
                thinkingConfig = thinkingConfig {
                    thinkingLevel = level
                }
            },
            tools = listOf(Tool.googleSearch())
        )

    private val primarySearchModel by lazy { googleSearchModel(PRIMARY_MODEL, ThinkingLevel.LOW) }
    private val fallbackSearchModel by lazy { googleSearchModel(FALLBACK_MODEL, ThinkingLevel.MINIMAL) }

    suspend fun searchCompetitiveExamAlerts(
        categoryLabel: String,
        customQuery: String = "",
        contentLanguage: ContentLanguage = defaultContentLanguage
    ): GroundedExamSearchResult {
        val topic = customQuery.trim().ifBlank {
            "latest Indian competitive exam $categoryLabel (RSSB CET, RPSC, SSC, RRB NTPC, IBPS, SBI, UPSC) 2026 2027"
        }
        val prompt = """
            Use Google Search to find the latest verified updates for Indian competitive exams regarding: "$topic".
            Focus specifically on official notifications, vacancies, last dates, admit cards, exam dates, answer keys, results, and syllabus updates.
            Format clearly in concise bullet points:
            • [Exam/Board] — [Status: Notification / Admit Card / Result / Answer Key / Exam Date] — [Key Date / Qualification / Action]
            Do NOT invent dates or vacancies that are not backed by search results. Mention clearly if a notice is tentative or official.
            ${languageRule(contentLanguage)}
        """.trimIndent()

        return runWithFallback(primarySearchModel, fallbackSearchModel) { model ->
            val response = model.generateContent(prompt)
            val text = response.text.orEmpty().trim()
            val grounding = response.candidates.firstOrNull()?.groundingMetadata
            val sources = grounding?.groundingChunks
                ?.mapNotNull { chunk ->
                    val web = chunk.web ?: return@mapNotNull null
                    val uri = web.uri?.trim().orEmpty()
                    if (uri.isBlank()) return@mapNotNull null
                    GroundedWebSource(
                        title = web.title?.trim().orEmpty().ifBlank { web.domain?.trim().orEmpty().ifBlank { "Google Search Source" } },
                        uri = uri,
                        domain = web.domain?.trim().orEmpty()
                    )
                }
                ?.distinctBy { it.uri }
                .orEmpty()
            val queries = grounding?.webSearchQueries.orEmpty().filter { it.isNotBlank() }.distinct()
            GroundedExamSearchResult(
                summaryText = text.ifBlank { "No live grounded summary returned. Try a more specific exam name." },
                webSources = sources,
                webSearchQueries = queries
            )
        }
    }
}

