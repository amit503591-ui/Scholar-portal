package com.example.data.local

import com.example.data.model.GeneratedFlashcard
import com.example.data.model.GeneratedQuizQuestion
import com.example.data.model.HomeStats
import com.example.data.model.countWords
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.withContext

class ScholarRepository(private val dao: ScholarDao) {
    val chatThreads: Flow<List<ChatThreadEntity>> = dao.observeChatThreads()
    val decks: Flow<List<FlashcardDeckEntity>> = dao.observeDecks()
    val allCards: Flow<List<FlashcardEntity>> = dao.observeAllCards()
    val quizzes: Flow<List<QuizEntity>> = dao.observeQuizzes()
    val notes: Flow<List<StudyNoteEntity>> = dao.observeNotes()
    val essays: Flow<List<EssayEntity>> = dao.observeEssays()
    val bookmarkedJobIds: Flow<List<String>> = dao.observeBookmarkedJobIds()
    val careerPlans: Flow<List<CareerPlanEntity>> = dao.observeCareerPlans()
    val paperAnalyses: Flow<List<PaperAnalysisEntity>> = dao.observePaperAnalyses()
    val studyActivity: Flow<List<StudyActivityEntity>> = dao.observeStudyActivity()
    val quizAttempts: Flow<List<QuizAttemptEntity>> = dao.observeQuizAttempts()
    val examEvents: Flow<List<ExamEventEntity>> = dao.observeExamEvents()
    val currentAffairs: Flow<List<CurrentAffairsEntity>> = dao.observeCurrentAffairs()
    val syllabusItems: Flow<List<SyllabusItemEntity>> = dao.observeSyllabusItems()
    val interviewSessions: Flow<List<InterviewSessionEntity>> = dao.observeInterviewSessions()
    val mistakes: Flow<List<MistakeItemEntity>> = dao.observeMistakes()
    val omrReports: Flow<List<OmrReportEntity>> = dao.observeOmrReports()

    suspend fun setJobBookmarked(jobId: String, bookmarked: Boolean) {
        if (bookmarked) dao.insertBookmarkedJob(BookmarkedJobEntity(jobId))
        else dao.deleteBookmarkedJob(jobId)
    }

    suspend fun saveCareerPlan(plan: CareerPlanEntity): Long = dao.insertCareerPlan(plan)
    suspend fun deleteCareerPlan(planId: Long) = dao.deleteCareerPlanById(planId)

    suspend fun savePaperAnalysis(analysis: PaperAnalysisEntity): Long = dao.insertPaperAnalysis(analysis)
    suspend fun deletePaperAnalysis(analysisId: Long) = dao.deletePaperAnalysisById(analysisId)

    // --- SM-2 Spaced Repetition ---
    suspend fun reviewCardSm2(card: FlashcardEntity, quality: Int) {
        // quality: 1 = Again, 3 = Hard, 4 = Good, 5 = Easy
        val now = System.currentTimeMillis()
        val dayMs = 86_400_000L
        var ease = card.easeFactor
        var reps = card.repetitions
        var interval = card.intervalDays

        when {
            quality < 3 -> {
                reps = 0
                interval = 0
                ease = (ease - 0.2f).coerceAtLeast(1.3f)
            }
            quality == 3 -> {
                reps = if (reps == 0) 1 else reps + 1
                interval = when (reps) {
                    1 -> 1
                    else -> (interval * 1.2f).toInt().coerceAtLeast(interval + 1)
                }
                ease = (ease - 0.14f).coerceAtLeast(1.3f)
            }
            quality == 4 -> {
                reps += 1
                interval = when (reps) {
                    1 -> 1
                    2 -> 4
                    else -> (interval * ease).toInt().coerceAtLeast(interval + 1)
                }
            }
            else -> {
                reps += 1
                ease = (ease + 0.15f).coerceAtMost(3.2f)
                interval = when (reps) {
                    1 -> 3
                    2 -> 7
                    else -> (interval * ease * 1.3f).toInt().coerceAtLeast(interval + 2)
                }
            }
        }

        val dueAt = if (interval == 0) now + 10 * 60_000L else now + interval * dayMs
        val mastered = quality >= 4 && reps >= 1
        dao.updateCardSm2(card.id, mastered, ease, interval, reps, dueAt)
        dao.touchDeck(card.deckId, now)
        logDailyActivity(reviews = 1)
    }

    suspend fun resetDeckSm2(deckId: Long) {
        dao.resetDeckSm2(deckId)
        dao.touchDeck(deckId, System.currentTimeMillis())
    }

    suspend fun logDailyActivity(reviews: Int = 0, quizzes: Int = 0, essays: Int = 0) {
        val dateKey = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.US)
            .format(java.util.Date())
        val existing = dao.getActivityForDate(dateKey)
        dao.upsertStudyActivity(
            StudyActivityEntity(
                dateKey = dateKey,
                reviewCount = (existing?.reviewCount ?: 0) + reviews,
                quizCount = (existing?.quizCount ?: 0) + quizzes,
                essayCount = (existing?.essayCount ?: 0) + essays
            )
        )
    }

    suspend fun recordQuizAttempt(attempt: QuizAttemptEntity) {
        dao.insertQuizAttempt(attempt)
        dao.recordQuizAttempt(attempt.quizId, attempt.correctCount)
        logDailyActivity(quizzes = 1)
    }

    suspend fun saveExamEvent(event: ExamEventEntity): Long = dao.insertExamEvent(event)
    suspend fun deleteExamEvent(eventId: Long) = dao.deleteExamEventById(eventId)

    suspend fun saveCurrentAffairs(digest: CurrentAffairsEntity): Long = dao.insertCurrentAffairs(digest)
    suspend fun deleteCurrentAffairs(digestId: Long) = dao.deleteCurrentAffairsById(digestId)

    suspend fun saveSyllabusItems(items: List<SyllabusItemEntity>) = dao.insertSyllabusItems(items)
    suspend fun setSyllabusItemCompleted(itemId: Long, completed: Boolean) =
        dao.setSyllabusItemCompleted(itemId, completed)
    suspend fun deleteSyllabusItem(itemId: Long) = dao.deleteSyllabusItemById(itemId)
    suspend fun deleteSyllabusByExam(examTitle: String) = dao.deleteSyllabusByExam(examTitle)

    suspend fun saveInterviewSession(session: InterviewSessionEntity): Long = dao.insertInterviewSession(session)
    suspend fun deleteInterviewSession(sessionId: Long) = dao.deleteInterviewSessionById(sessionId)

    // --- Mistake Notebook ---
    suspend fun addMistakes(items: List<MistakeItemEntity>) {
        if (items.isNotEmpty()) dao.insertMistakes(items)
    }
    suspend fun setMistakeResolved(id: Long, resolved: Boolean) = dao.setMistakeResolved(id, resolved)
    suspend fun updateMistakeTag(id: Long, tag: String) = dao.updateMistakeTag(id, tag)
    suspend fun deleteMistake(id: Long) = dao.deleteMistakeById(id)

    // --- OMR Report History ---
    suspend fun saveOmrReport(report: OmrReportEntity): Long = dao.insertOmrReport(report)
    suspend fun deleteOmrReport(id: Long) = dao.deleteOmrReportById(id)

    // --- Data Safety: Delete All Local Data ---
    suspend fun clearAllLocalData() = withContext(Dispatchers.IO) {
        dao.clearChatThreads()
        dao.clearDecks()
        dao.clearQuizzes()
        dao.clearNotes()
        dao.clearEssays()
        dao.clearBookmarks()
        dao.clearCareerPlans()
        dao.clearPaperAnalyses()
        dao.clearStudyActivity()
        dao.clearQuizAttempts()
        dao.clearExamEvents()
        dao.clearCurrentAffairs()
        dao.clearSyllabus()
        dao.clearInterviews()
        dao.clearMistakes()
        dao.clearOmrReports()
    }

    // --- Full Offline JSON Backup & Restore ---
    suspend fun exportFullBackupJson(): String = withContext(Dispatchers.IO) {
        val root = org.json.JSONObject()
        root.put("app", "ScholarDesk")
        root.put("schemaVersion", 4)
        root.put("exportedAt", System.currentTimeMillis())

        val notesArr = org.json.JSONArray()
        dao.getAllNotesSnapshot().forEach { n ->
            notesArr.put(org.json.JSONObject()
                .put("title", n.title)
                .put("subject", n.subject)
                .put("content", n.content)
                .put("summary", n.summary)
                .put("isPinned", n.isPinned)
                .put("updatedAt", n.updatedAt))
        }
        root.put("notes", notesArr)

        val decksArr = org.json.JSONArray()
        val cardsByDeck = dao.getAllCardsSnapshot().groupBy { it.deckId }
        dao.getAllDecksSnapshot().forEach { d ->
            val cardsArr = org.json.JSONArray()
            cardsByDeck[d.id].orEmpty().forEach { c ->
                cardsArr.put(org.json.JSONObject()
                    .put("front", c.front)
                    .put("back", c.back)
                    .put("hint", c.hint)
                    .put("isMastered", c.isMastered)
                    .put("reviewCount", c.reviewCount)
                    .put("easeFactor", c.easeFactor.toDouble())
                    .put("intervalDays", c.intervalDays)
                    .put("repetitions", c.repetitions)
                    .put("dueAtMillis", c.dueAtMillis))
            }
            decksArr.put(org.json.JSONObject()
                .put("title", d.title)
                .put("subject", d.subject)
                .put("difficulty", d.difficulty)
                .put("cards", cardsArr))
        }
        root.put("decks", decksArr)

        val essaysArr = org.json.JSONArray()
        dao.getAllEssaysSnapshot().forEach { e ->
            essaysArr.put(org.json.JSONObject()
                .put("title", e.title)
                .put("essayType", e.essayType)
                .put("prompt", e.prompt)
                .put("thesis", e.thesis)
                .put("content", e.content)
                .put("targetWords", e.targetWords)
                .put("outline", e.outline)
                .put("lastFeedbackJson", e.lastFeedbackJson))
        }
        root.put("essays", essaysArr)

        val eventsArr = org.json.JSONArray()
        dao.getAllExamEventsSnapshot().forEach { ev ->
            eventsArr.put(org.json.JSONObject()
                .put("jobId", ev.jobId)
                .put("examName", ev.examName)
                .put("eventType", ev.eventType)
                .put("eventDateMillis", ev.eventDateMillis)
                .put("notes", ev.notes)
                .put("reminderEnabled", ev.reminderEnabled))
        }
        root.put("examEvents", eventsArr)

        val sylArr = org.json.JSONArray()
        dao.getAllSyllabusSnapshot().forEach { s ->
            sylArr.put(org.json.JSONObject()
                .put("examTitle", s.examTitle)
                .put("moduleName", s.moduleName)
                .put("topicName", s.topicName)
                .put("priority", s.priority)
                .put("isCompleted", s.isCompleted))
        }
        root.put("syllabusItems", sylArr)

        val mistakesArr = org.json.JSONArray()
        dao.getAllMistakesSnapshot().forEach { m ->
            mistakesArr.put(org.json.JSONObject()
                .put("source", m.source)
                .put("subject", m.subject)
                .put("questionText", m.questionText)
                .put("yourAnswer", m.yourAnswer)
                .put("correctAnswer", m.correctAnswer)
                .put("explanation", m.explanation)
                .put("errorTag", m.errorTag)
                .put("isResolved", m.isResolved))
        }
        root.put("mistakes", mistakesArr)

        val reportsArr = org.json.JSONArray()
        dao.getAllOmrReportsSnapshot().forEach { r ->
            reportsArr.put(org.json.JSONObject()
                .put("examTitle", r.examTitle)
                .put("mode", r.mode)
                .put("totalQuestions", r.totalQuestions)
                .put("correctCount", r.correctCount)
                .put("wrongCount", r.wrongCount)
                .put("unattemptedCount", r.unattemptedCount)
                .put("positivePerQ", r.positivePerQ.toDouble())
                .put("negativePerQ", r.negativePerQ.toDouble())
                .put("totalPositiveMarks", r.totalPositiveMarks.toDouble())
                .put("totalNegativeDeduction", r.totalNegativeDeduction.toDouble())
                .put("finalScore", r.finalScore.toDouble())
                .put("maxMarks", r.maxMarks.toDouble())
                .put("accuracyPct", r.accuracyPct)
                .put("fullReportText", r.fullReportText))
        }
        root.put("omrReports", reportsArr)

        val actArr = org.json.JSONArray()
        dao.getAllActivitySnapshot().forEach { a ->
            actArr.put(org.json.JSONObject()
                .put("dateKey", a.dateKey)
                .put("reviewCount", a.reviewCount)
                .put("quizCount", a.quizCount)
                .put("essayCount", a.essayCount))
        }
        root.put("studyActivity", actArr)

        root.toString(2)
    }

    suspend fun importFullBackupJson(rawJson: String): Result<Int> = withContext(Dispatchers.IO) {
        runCatching {
            val root = org.json.JSONObject(rawJson)
            if (root.optString("app") != "ScholarDesk") {
                throw IllegalArgumentException("Not a valid ScholarDesk backup file.")
            }
            var imported = 0

            root.optJSONArray("notes")?.let { arr ->
                for (i in 0 until arr.length()) {
                    val o = arr.getJSONObject(i)
                    dao.insertNote(
                        StudyNoteEntity(
                            title = o.optString("title", "Imported Note"),
                            subject = o.optString("subject", "General"),
                            content = o.optString("content"),
                            summary = o.optString("summary"),
                            isPinned = o.optBoolean("isPinned"),
                            updatedAt = o.optLong("updatedAt", System.currentTimeMillis())
                        )
                    )
                    imported++
                }
            }

            root.optJSONArray("decks")?.let { arr ->
                for (i in 0 until arr.length()) {
                    val o = arr.getJSONObject(i)
                    val deckId = dao.insertDeck(
                        FlashcardDeckEntity(
                            title = o.optString("title", "Imported Deck"),
                            subject = o.optString("subject", "General"),
                            difficulty = o.optString("difficulty", "Standard")
                        )
                    )
                    val cardsArr = o.optJSONArray("cards") ?: org.json.JSONArray()
                    val cards = (0 until cardsArr.length()).map { j ->
                        val c = cardsArr.getJSONObject(j)
                        FlashcardEntity(
                            deckId = deckId,
                            front = c.optString("front"),
                            back = c.optString("back"),
                            hint = c.optString("hint"),
                            isMastered = c.optBoolean("isMastered"),
                            reviewCount = c.optInt("reviewCount"),
                            easeFactor = c.optDouble("easeFactor", 2.5).toFloat(),
                            intervalDays = c.optInt("intervalDays"),
                            repetitions = c.optInt("repetitions"),
                            dueAtMillis = c.optLong("dueAtMillis")
                        )
                    }
                    if (cards.isNotEmpty()) dao.insertCards(cards)
                    imported++
                }
            }

            root.optJSONArray("essays")?.let { arr ->
                for (i in 0 until arr.length()) {
                    val o = arr.getJSONObject(i)
                    dao.insertEssay(
                        EssayEntity(
                            title = o.optString("title", "Imported Essay"),
                            essayType = o.optString("essayType", "Argumentative"),
                            prompt = o.optString("prompt"),
                            thesis = o.optString("thesis"),
                            content = o.optString("content"),
                            targetWords = o.optInt("targetWords", 600),
                            outline = o.optString("outline"),
                            lastFeedbackJson = o.optString("lastFeedbackJson")
                        )
                    )
                    imported++
                }
            }

            root.optJSONArray("examEvents")?.let { arr ->
                for (i in 0 until arr.length()) {
                    val o = arr.getJSONObject(i)
                    dao.insertExamEvent(
                        ExamEventEntity(
                            jobId = o.optString("jobId"),
                            examName = o.optString("examName"),
                            eventType = o.optString("eventType", "Exam Date"),
                            eventDateMillis = o.optLong("eventDateMillis"),
                            notes = o.optString("notes"),
                            reminderEnabled = o.optBoolean("reminderEnabled", false)
                        )
                    )
                    imported++
                }
            }

            root.optJSONArray("syllabusItems")?.let { arr ->
                val list = (0 until arr.length()).map { i ->
                    val o = arr.getJSONObject(i)
                    SyllabusItemEntity(
                        examTitle = o.optString("examTitle", "My Syllabus"),
                        moduleName = o.optString("moduleName", "General"),
                        topicName = o.optString("topicName"),
                        priority = o.optString("priority", "Core"),
                        isCompleted = o.optBoolean("isCompleted")
                    )
                }.filter { it.topicName.isNotBlank() }
                if (list.isNotEmpty()) {
                    dao.insertSyllabusItems(list)
                    imported += list.size
                }
            }

            root.optJSONArray("mistakes")?.let { arr ->
                val list = (0 until arr.length()).map { i ->
                    val o = arr.getJSONObject(i)
                    MistakeItemEntity(
                        source = o.optString("source", "OMR"),
                        subject = o.optString("subject", "General"),
                        questionText = o.optString("questionText"),
                        yourAnswer = o.optString("yourAnswer"),
                        correctAnswer = o.optString("correctAnswer"),
                        explanation = o.optString("explanation"),
                        errorTag = o.optString("errorTag", "Concept Gap"),
                        isResolved = o.optBoolean("isResolved")
                    )
                }.filter { it.questionText.isNotBlank() || it.correctAnswer.isNotBlank() }
                if (list.isNotEmpty()) {
                    dao.insertMistakes(list)
                    imported += list.size
                }
            }

            root.optJSONArray("omrReports")?.let { arr ->
                for (i in 0 until arr.length()) {
                    val o = arr.getJSONObject(i)
                    dao.insertOmrReport(
                        OmrReportEntity(
                            examTitle = o.optString("examTitle", "Imported OMR Report"),
                            mode = o.optString("mode", "CHECK_OMR"),
                            totalQuestions = o.optInt("totalQuestions"),
                            correctCount = o.optInt("correctCount"),
                            wrongCount = o.optInt("wrongCount"),
                            unattemptedCount = o.optInt("unattemptedCount"),
                            positivePerQ = o.optDouble("positivePerQ", 1.0).toFloat(),
                            negativePerQ = o.optDouble("negativePerQ", 0.0).toFloat(),
                            totalPositiveMarks = o.optDouble("totalPositiveMarks", 0.0).toFloat(),
                            totalNegativeDeduction = o.optDouble("totalNegativeDeduction", 0.0).toFloat(),
                            finalScore = o.optDouble("finalScore", 0.0).toFloat(),
                            maxMarks = o.optDouble("maxMarks", 0.0).toFloat(),
                            accuracyPct = o.optInt("accuracyPct"),
                            fullReportText = o.optString("fullReportText")
                        )
                    )
                    imported++
                }
            }

            root.optJSONArray("studyActivity")?.let { arr ->
                for (i in 0 until arr.length()) {
                    val o = arr.getJSONObject(i)
                    val dateKey = o.optString("dateKey")
                    if (dateKey.isNotBlank()) {
                        dao.upsertStudyActivity(
                            StudyActivityEntity(
                                dateKey = dateKey,
                                reviewCount = o.optInt("reviewCount"),
                                quizCount = o.optInt("quizCount"),
                                essayCount = o.optInt("essayCount")
                            )
                        )
                    }
                }
            }
            imported
        }
    }

    val homeStats: Flow<HomeStats> = combine(
        decks,
        allCards,
        quizzes,
        notes,
        essays
    ) { deckList, cardList, quizList, noteList, essayList ->
        HomeStats(
            deckCount = deckList.size,
            totalCards = cardList.size,
            masteredCards = cardList.count { it.isMastered },
            quizCount = quizList.size,
            noteCount = noteList.size,
            essayCount = essayList.size,
            totalWordsWritten = essayList.sumOf { countWords(it.content) }
        )
    }

    fun observeMessages(threadId: Long): Flow<List<ChatMessageEntity>> =
        dao.observeMessagesForThread(threadId)

    suspend fun getMessagesSnapshot(threadId: Long): List<ChatMessageEntity> =
        dao.getMessagesSnapshot(threadId)

    suspend fun createThread(title: String, subject: String, mode: String): Long =
        dao.insertThread(ChatThreadEntity(title = title, subject = subject, mode = mode))

    suspend fun updateThreadMeta(threadId: Long, title: String) =
        dao.updateThreadMeta(threadId, title, System.currentTimeMillis())

    suspend fun updateThreadConfig(threadId: Long, mode: String, subject: String) =
        dao.updateThreadConfig(threadId, mode, subject)

    suspend fun deleteThread(threadId: Long) = dao.deleteThreadById(threadId)

    suspend fun addMessage(
        threadId: Long,
        role: String,
        content: String,
        hasImage: Boolean = false
    ): Long = dao.insertMessage(
        ChatMessageEntity(
            threadId = threadId,
            role = role,
            content = content,
            hasImage = hasImage
        )
    )

    // --- Flashcards ---
    fun observeCardsForDeck(deckId: Long): Flow<List<FlashcardEntity>> =
        dao.observeCardsForDeck(deckId)

    suspend fun createDeckWithCards(
        title: String,
        subject: String,
        difficulty: String,
        cards: List<GeneratedFlashcard>
    ): Long {
        val deckId = dao.insertDeck(
            FlashcardDeckEntity(title = title, subject = subject, difficulty = difficulty)
        )
        dao.insertCards(
            cards.map {
                FlashcardEntity(
                    deckId = deckId,
                    front = it.front,
                    back = it.back,
                    hint = it.hint
                )
            }
        )
        return deckId
    }

    suspend fun addCardToDeck(deckId: Long, front: String, back: String, hint: String) {
        dao.insertCard(FlashcardEntity(deckId = deckId, front = front, back = back, hint = hint))
        dao.touchDeck(deckId, System.currentTimeMillis())
    }

    suspend fun setCardMastered(cardId: Long, deckId: Long, mastered: Boolean) {
        dao.updateCardMastery(cardId, mastered)
        dao.touchDeck(deckId, System.currentTimeMillis())
    }

    suspend fun resetDeck(deckId: Long) {
        dao.resetDeckMastery(deckId)
        dao.touchDeck(deckId, System.currentTimeMillis())
    }

    suspend fun deleteDeck(deckId: Long) = dao.deleteDeckById(deckId)

    suspend fun deleteCard(cardId: Long) = dao.deleteCardById(cardId)

    // --- Quizzes ---
    fun observeQuestions(quizId: Long): Flow<List<QuizQuestionEntity>> =
        dao.observeQuestionsForQuiz(quizId)

    suspend fun createQuizWithQuestions(
        title: String,
        subject: String,
        difficulty: String,
        questions: List<GeneratedQuizQuestion>
    ): Long {
        val quizId = dao.insertQuiz(
            QuizEntity(
                title = title,
                subject = subject,
                difficulty = difficulty,
                totalQuestions = questions.size
            )
        )
        dao.insertQuizQuestions(
            questions.map {
                QuizQuestionEntity(
                    quizId = quizId,
                    question = it.question,
                    optionA = it.optionA,
                    optionB = it.optionB,
                    optionC = it.optionC,
                    optionD = it.optionD,
                    correctIndex = it.correctIndex.coerceIn(0, 3),
                    explanation = it.explanation
                )
            }
        )
        return quizId
    }

    suspend fun recordQuizScore(quizId: Long, score: Int) = dao.recordQuizAttempt(quizId, score)

    suspend fun deleteQuiz(quizId: Long) = dao.deleteQuizById(quizId)

    // --- Notes ---
    suspend fun saveNote(note: StudyNoteEntity): Long =
        if (note.id == 0L) {
            dao.insertNote(note.copy(updatedAt = System.currentTimeMillis()))
        } else {
            dao.updateNote(note.copy(updatedAt = System.currentTimeMillis()))
            note.id
        }

    suspend fun deleteNote(noteId: Long) = dao.deleteNoteById(noteId)

    // --- Essays ---
    fun observeEssay(essayId: Long): Flow<EssayEntity?> = dao.observeEssayById(essayId)

    suspend fun saveEssay(essay: EssayEntity): Long =
        if (essay.id == 0L) {
            dao.insertEssay(essay.copy(updatedAt = System.currentTimeMillis()))
        } else {
            dao.updateEssay(essay.copy(updatedAt = System.currentTimeMillis()))
            essay.id
        }

    suspend fun deleteEssay(essayId: Long) = dao.deleteEssayById(essayId)

    // --- Starter Offline Library (only inserted once when empty) ---
    suspend fun seedStarterOfflinePackIfEmpty() = withContext(Dispatchers.IO) {
        if (dao.countDecks() == 0) {
            val bioDeckId = dao.insertDeck(
                FlashcardDeckEntity(
                    title = "Cellular Respiration Essentials",
                    subject = "Biology",
                    difficulty = "Standard"
                )
            )
            dao.insertCards(
                listOf(
                    FlashcardEntity(
                        deckId = bioDeckId,
                        front = "What is the primary purpose of cellular respiration?",
                        back = "To convert biochemical energy from glucose into ATP, which powers cellular work.",
                        hint = "Think of ATP as the cell's energy currency.",
                        isMastered = true,
                        reviewCount = 2
                    ),
                    FlashcardEntity(
                        deckId = bioDeckId,
                        front = "Where does glycolysis take place, and does it require oxygen?",
                        back = "It occurs in the cytoplasm and is anaerobic (does not require oxygen). It yields 2 net ATP and 2 pyruvate.",
                        hint = "First stage outside the mitochondria.",
                        isMastered = true,
                        reviewCount = 1
                    ),
                    FlashcardEntity(
                        deckId = bioDeckId,
                        front = "Which stage of aerobic respiration generates the most ATP?",
                        back = "Oxidative phosphorylation (electron transport chain + chemiosmosis) in the inner mitochondrial membrane produces roughly 28–34 ATP.",
                        hint = "Occurs across the cristae.",
                        isMastered = false,
                        reviewCount = 1
                    ),
                    FlashcardEntity(
                        deckId = bioDeckId,
                        front = "What is the final electron acceptor in the electron transport chain?",
                        back = "Oxygen (O₂), which combines with electrons and hydrogen ions to form water (H₂O).",
                        hint = "Why you need to breathe.",
                        isMastered = false,
                        reviewCount = 0
                    )
                )
            )
        }

        if (dao.countQuizzes() == 0) {
            val histQuizId = dao.insertQuiz(
                QuizEntity(
                    title = "Industrial Revolution Quick Check",
                    subject = "History",
                    difficulty = "Standard",
                    totalQuestions = 4,
                    bestScore = -1,
                    attempts = 0
                )
            )
            dao.insertQuizQuestions(
                listOf(
                    QuizQuestionEntity(
                        quizId = histQuizId,
                        question = "Which industry was first transformed by mechanized factory production in Britain?",
                        optionA = "Steel smelting",
                        optionB = "Cotton textiles",
                        optionC = "Railways",
                        optionD = "Telecommunications",
                        correctIndex = 1,
                        explanation = "Innovations like the spinning jenny and water frame mechanized cotton textile weaving decades before heavy steel or rail expansion."
                    ),
                    QuizQuestionEntity(
                        quizId = histQuizId,
                        question = "Why did Britain industrialize earlier than most continental European nations?",
                        optionA = "Accessible coal, navigable rivers, capital, and stable property laws",
                        optionB = "A larger peasant farming population",
                        optionC = "Lack of international trade ports",
                        optionD = "Banning private banking institutions",
                        correctIndex = 0,
                        explanation = "Abundant shallow coal deposits, canal/river transport, colonial capital, and patent protections converged uniquely in Britain."
                    ),
                    QuizQuestionEntity(
                        quizId = histQuizId,
                        question = "What major improvement did James Watt contribute to the steam engine?",
                        optionA = "Solar mirrors for boiling water",
                        optionB = "A separate condenser that sharply boosted fuel efficiency",
                        optionC = "Diesel internal combustion pistons",
                        optionD = "Electric armature coils",
                        correctIndex = 1,
                        explanation = "Watt's separate condenser kept the main cylinder hot, cutting coal use dramatically and enabling engines far from coal mines."
                    ),
                    QuizQuestionEntity(
                        quizId = histQuizId,
                        question = "Which social shift accompanied rapid industrialization in the 19th century?",
                        optionA = "Widespread migration from cities back to farms",
                        optionB = "Rapid urbanization and the growth of a wage-earning working class",
                        optionC = "Disappearance of international commerce",
                        optionD = "Immediate 30-hour workweeks in all factories",
                        correctIndex = 1,
                        explanation = "Workers moved to industrial towns for factory wages, driving rapid city growth and later spurring labor reform movements."
                    )
                )
            )
        }

        if (dao.countNotes() == 0) {
            dao.insertNote(
                StudyNoteEntity(
                    title = "Thesis Statement Formula",
                    subject = "Literature",
                    content = "A strong analytical thesis makes a specific, arguable claim — never just a plot summary.\n\nFormula:\n[Claim / Position] + because [Reason 1] + and [Reason 2] + [So What? / Broader significance].\n\nWeak: Social media affects teenagers.\nStrong: Excessive algorithmic social media undermines adolescent sleep and focus because endless feeds disrupt circadian rhythms and fragment deep reading, warranting school-wide digital hygiene policies.",
                    summary = "Combine a debatable claim, two concrete reasons, and broader significance. Avoid mere facts or announcements.",
                    isPinned = true
                )
            )
        }

        if (dao.countEssays() == 0) {
            dao.insertEssay(
                EssayEntity(
                    title = "Should Schools Teach Digital Literacy as a Core Subject?",
                    essayType = "Argumentative",
                    prompt = "Argue whether digital literacy should be mandatory alongside math and literature.",
                    thesis = "Because students navigate algorithmic feeds, synthetic media, and online research daily, schools should mandate digital literacy as a core subject to strengthen civic reasoning, source evaluation, and academic integrity.",
                    content = "Every morning before opening a textbook, most students scroll through dozens of headlines, short videos, and automated summaries curated by recommendation algorithms. Yet while schools dedicate years to teaching how to factor polynomials or analyze novels, formal instruction in evaluating online evidence often arrives only as a brief library workshop.\n\nTreating digital literacy as an optional elective leaves young people vulnerable to persuasive misinformation and shallow research habits. Core coursework in source verification—such as lateral reading, cross-checking primary data, and recognizing AI-generated content—equips students with habits they will apply across every discipline.\n\nCritics reasonably worry that adding a new requirement could crowd an already packed curriculum. However, digital literacy does not need to displace traditional subjects; integrating source audits into history, science lab reports, and English essays reinforces critical thinking where students already practice it.",
                    targetWords = 600,
                    outline = "I. Introduction\n- Hook: Algorithmic media before first class\n- Thesis: Mandate core digital literacy for civic & academic rigor\n\nII. Body Paragraph 1: Evaluating Evidence\n- Lateral reading & primary source tracing\n\nIII. Body Paragraph 2: Addressing Counterargument\n- Packed curriculum concern vs. cross-subject integration\n\nIV. Conclusion\n- Restate significance for lifelong independent learning"
                )
            )
        }
    }
}
