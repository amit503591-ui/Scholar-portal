package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ScholarDao {
    // --- Chat Threads & Messages ---
    @Query("SELECT * FROM chat_threads ORDER BY updatedAt DESC")
    fun observeChatThreads(): Flow<List<ChatThreadEntity>>

    @Query("SELECT * FROM chat_messages WHERE threadId = :threadId ORDER BY timestamp ASC, id ASC")
    fun observeMessagesForThread(threadId: Long): Flow<List<ChatMessageEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertThread(thread: ChatThreadEntity): Long

    @Query("UPDATE chat_threads SET title = :title, updatedAt = :updatedAt WHERE id = :threadId")
    suspend fun updateThreadMeta(threadId: Long, title: String, updatedAt: Long)

    @Query("UPDATE chat_threads SET mode = :mode, subject = :subject WHERE id = :threadId")
    suspend fun updateThreadConfig(threadId: Long, mode: String, subject: String)

    @Query("DELETE FROM chat_threads WHERE id = :threadId")
    suspend fun deleteThreadById(threadId: Long)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMessage(message: ChatMessageEntity): Long

    @Query("SELECT * FROM chat_messages WHERE threadId = :threadId ORDER BY timestamp ASC, id ASC")
    suspend fun getMessagesSnapshot(threadId: Long): List<ChatMessageEntity>

    // --- Flashcard Decks ---
    @Query("SELECT * FROM flashcard_decks ORDER BY lastStudiedAt DESC")
    fun observeDecks(): Flow<List<FlashcardDeckEntity>>

    @Query("SELECT * FROM flashcards")
    fun observeAllCards(): Flow<List<FlashcardEntity>>

    @Query("SELECT * FROM flashcards WHERE deckId = :deckId ORDER BY id ASC")
    fun observeCardsForDeck(deckId: Long): Flow<List<FlashcardEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDeck(deck: FlashcardDeckEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCards(cards: List<FlashcardEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCard(card: FlashcardEntity): Long

    @Query("UPDATE flashcards SET isMastered = :mastered, reviewCount = reviewCount + 1 WHERE id = :cardId")
    suspend fun updateCardMastery(cardId: Long, mastered: Boolean)

    @Query("UPDATE flashcards SET isMastered = 0 WHERE deckId = :deckId")
    suspend fun resetDeckMastery(deckId: Long)

    @Query("UPDATE flashcard_decks SET lastStudiedAt = :timestamp WHERE id = :deckId")
    suspend fun touchDeck(deckId: Long, timestamp: Long)

    @Query("DELETE FROM flashcard_decks WHERE id = :deckId")
    suspend fun deleteDeckById(deckId: Long)

    @Query("DELETE FROM flashcards WHERE id = :cardId")
    suspend fun deleteCardById(cardId: Long)

    // --- Quizzes ---
    @Query("SELECT * FROM quizzes ORDER BY createdAt DESC")
    fun observeQuizzes(): Flow<List<QuizEntity>>

    @Query("SELECT * FROM quiz_questions WHERE quizId = :quizId ORDER BY id ASC")
    fun observeQuestionsForQuiz(quizId: Long): Flow<List<QuizQuestionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuiz(quiz: QuizEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuizQuestions(questions: List<QuizQuestionEntity>)

    @Query(
        "UPDATE quizzes SET bestScore = CASE WHEN :score > bestScore THEN :score ELSE bestScore END, attempts = attempts + 1 WHERE id = :quizId"
    )
    suspend fun recordQuizAttempt(quizId: Long, score: Int)

    @Query("DELETE FROM quizzes WHERE id = :quizId")
    suspend fun deleteQuizById(quizId: Long)

    // --- Study Notes ---
    @Query("SELECT * FROM study_notes ORDER BY isPinned DESC, updatedAt DESC")
    fun observeNotes(): Flow<List<StudyNoteEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNote(note: StudyNoteEntity): Long

    @Update
    suspend fun updateNote(note: StudyNoteEntity)

    @Query("DELETE FROM study_notes WHERE id = :noteId")
    suspend fun deleteNoteById(noteId: Long)

    // --- Essays ---
    @Query("SELECT * FROM essays ORDER BY updatedAt DESC")
    fun observeEssays(): Flow<List<EssayEntity>>

    @Query("SELECT * FROM essays WHERE id = :essayId LIMIT 1")
    fun observeEssayById(essayId: Long): Flow<EssayEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEssay(essay: EssayEntity): Long

    @Update
    suspend fun updateEssay(essay: EssayEntity)

    @Query("DELETE FROM essays WHERE id = :essayId")
    suspend fun deleteEssayById(essayId: Long)

    // --- Seeding check ---
    @Query("SELECT COUNT(*) FROM flashcard_decks")
    suspend fun countDecks(): Int

    @Query("SELECT COUNT(*) FROM quizzes")
    suspend fun countQuizzes(): Int

    @Query("SELECT COUNT(*) FROM study_notes")
    suspend fun countNotes(): Int

    @Query("SELECT COUNT(*) FROM essays")
    suspend fun countEssays(): Int

    // --- Bookmarked Govt Jobs ---
    @Query("SELECT jobId FROM bookmarked_jobs")
    fun observeBookmarkedJobIds(): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBookmarkedJob(item: BookmarkedJobEntity)

    @Query("DELETE FROM bookmarked_jobs WHERE jobId = :jobId")
    suspend fun deleteBookmarkedJob(jobId: String)

    // --- Career Plans ---
    @Query("SELECT * FROM career_plans ORDER BY createdAt DESC")
    fun observeCareerPlans(): Flow<List<CareerPlanEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCareerPlan(plan: CareerPlanEntity): Long

    @Query("DELETE FROM career_plans WHERE id = :planId")
    suspend fun deleteCareerPlanById(planId: Long)

    // --- Paper Analyses ---
    @Query("SELECT * FROM paper_analyses ORDER BY createdAt DESC")
    fun observePaperAnalyses(): Flow<List<PaperAnalysisEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPaperAnalysis(analysis: PaperAnalysisEntity): Long

    @Query("DELETE FROM paper_analyses WHERE id = :analysisId")
    suspend fun deletePaperAnalysisById(analysisId: Long)

    // --- SM-2 Flashcard Scheduling ---
    @Query(
        "UPDATE flashcards SET isMastered = :mastered, reviewCount = reviewCount + 1, " +
            "easeFactor = :easeFactor, intervalDays = :intervalDays, repetitions = :repetitions, dueAtMillis = :dueAtMillis " +
            "WHERE id = :cardId"
    )
    suspend fun updateCardSm2(
        cardId: Long,
        mastered: Boolean,
        easeFactor: Float,
        intervalDays: Int,
        repetitions: Int,
        dueAtMillis: Long
    )

    @Query("UPDATE flashcards SET isMastered = 0, intervalDays = 0, repetitions = 0, dueAtMillis = 0 WHERE deckId = :deckId")
    suspend fun resetDeckSm2(deckId: Long)

    // --- Study Activity & Streak ---
    @Query("SELECT * FROM study_activity ORDER BY dateKey DESC")
    fun observeStudyActivity(): Flow<List<StudyActivityEntity>>

    @Query("SELECT * FROM study_activity WHERE dateKey = :dateKey LIMIT 1")
    suspend fun getActivityForDate(dateKey: String): StudyActivityEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertStudyActivity(activity: StudyActivityEntity)

    // --- Quiz Attempts Analytics ---
    @Query("SELECT * FROM quiz_attempts ORDER BY timestamp DESC")
    fun observeQuizAttempts(): Flow<List<QuizAttemptEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuizAttempt(attempt: QuizAttemptEntity): Long

    // --- Exam Calendar Events ---
    @Query("SELECT * FROM exam_events ORDER BY eventDateMillis ASC")
    fun observeExamEvents(): Flow<List<ExamEventEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertExamEvent(event: ExamEventEntity): Long

    @Query("DELETE FROM exam_events WHERE id = :eventId")
    suspend fun deleteExamEventById(eventId: Long)

    // --- Current Affairs Digest ---
    @Query("SELECT * FROM current_affairs ORDER BY createdAt DESC")
    fun observeCurrentAffairs(): Flow<List<CurrentAffairsEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCurrentAffairs(digest: CurrentAffairsEntity): Long

    @Query("DELETE FROM current_affairs WHERE id = :digestId")
    suspend fun deleteCurrentAffairsById(digestId: Long)

    // --- Syllabus Tracker ---
    @Query("SELECT * FROM syllabus_items ORDER BY examTitle ASC, moduleName ASC, id ASC")
    fun observeSyllabusItems(): Flow<List<SyllabusItemEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSyllabusItems(items: List<SyllabusItemEntity>)

    @Query("UPDATE syllabus_items SET isCompleted = :completed WHERE id = :itemId")
    suspend fun setSyllabusItemCompleted(itemId: Long, completed: Boolean)

    @Query("DELETE FROM syllabus_items WHERE id = :itemId")
    suspend fun deleteSyllabusItemById(itemId: Long)

    @Query("DELETE FROM syllabus_items WHERE examTitle = :examTitle")
    suspend fun deleteSyllabusByExam(examTitle: String)

    // --- Voice Interview / Viva Sessions ---
    @Query("SELECT * FROM interview_sessions ORDER BY createdAt DESC")
    fun observeInterviewSessions(): Flow<List<InterviewSessionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertInterviewSession(session: InterviewSessionEntity): Long

    @Query("DELETE FROM interview_sessions WHERE id = :sessionId")
    suspend fun deleteInterviewSessionById(sessionId: Long)

    // --- Mistake Notebook ---
    @Query("SELECT * FROM mistake_items ORDER BY isResolved ASC, createdAt DESC")
    fun observeMistakes(): Flow<List<MistakeItemEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMistakes(items: List<MistakeItemEntity>)

    @Query("UPDATE mistake_items SET isResolved = :resolved WHERE id = :id")
    suspend fun setMistakeResolved(id: Long, resolved: Boolean)

    @Query("UPDATE mistake_items SET errorTag = :tag WHERE id = :id")
    suspend fun updateMistakeTag(id: Long, tag: String)

    @Query("DELETE FROM mistake_items WHERE id = :id")
    suspend fun deleteMistakeById(id: Long)

    // --- OMR Report History ---
    @Query("SELECT * FROM omr_reports ORDER BY createdAt DESC")
    fun observeOmrReports(): Flow<List<OmrReportEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOmrReport(report: OmrReportEntity): Long

    @Query("DELETE FROM omr_reports WHERE id = :id")
    suspend fun deleteOmrReportById(id: Long)

    // --- Backup Snapshot Queries ---
    @Query("SELECT * FROM study_notes")
    suspend fun getAllNotesSnapshot(): List<StudyNoteEntity>

    @Query("SELECT * FROM flashcard_decks")
    suspend fun getAllDecksSnapshot(): List<FlashcardDeckEntity>

    @Query("SELECT * FROM flashcards")
    suspend fun getAllCardsSnapshot(): List<FlashcardEntity>

    @Query("SELECT * FROM essays")
    suspend fun getAllEssaysSnapshot(): List<EssayEntity>

    @Query("SELECT * FROM exam_events")
    suspend fun getAllExamEventsSnapshot(): List<ExamEventEntity>

    @Query("SELECT * FROM syllabus_items")
    suspend fun getAllSyllabusSnapshot(): List<SyllabusItemEntity>

    @Query("SELECT * FROM mistake_items")
    suspend fun getAllMistakesSnapshot(): List<MistakeItemEntity>

    @Query("SELECT * FROM omr_reports")
    suspend fun getAllOmrReportsSnapshot(): List<OmrReportEntity>

    @Query("SELECT * FROM study_activity")
    suspend fun getAllActivitySnapshot(): List<StudyActivityEntity>

    // --- Play Store Data Safety: Clear all local user data ---
    @Query("DELETE FROM chat_threads") suspend fun clearChatThreads()
    @Query("DELETE FROM flashcard_decks") suspend fun clearDecks()
    @Query("DELETE FROM quizzes") suspend fun clearQuizzes()
    @Query("DELETE FROM study_notes") suspend fun clearNotes()
    @Query("DELETE FROM essays") suspend fun clearEssays()
    @Query("DELETE FROM bookmarked_jobs") suspend fun clearBookmarks()
    @Query("DELETE FROM career_plans") suspend fun clearCareerPlans()
    @Query("DELETE FROM paper_analyses") suspend fun clearPaperAnalyses()
    @Query("DELETE FROM study_activity") suspend fun clearStudyActivity()
    @Query("DELETE FROM quiz_attempts") suspend fun clearQuizAttempts()
    @Query("DELETE FROM exam_events") suspend fun clearExamEvents()
    @Query("DELETE FROM current_affairs") suspend fun clearCurrentAffairs()
    @Query("DELETE FROM syllabus_items") suspend fun clearSyllabus()
    @Query("DELETE FROM interview_sessions") suspend fun clearInterviews()
    @Query("DELETE FROM mistake_items") suspend fun clearMistakes()
    @Query("DELETE FROM omr_reports") suspend fun clearOmrReports()
}
