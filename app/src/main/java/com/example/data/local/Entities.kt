package com.example.data.local

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "chat_threads")
data class ChatThreadEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val subject: String,
    val mode: String,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "chat_messages",
    foreignKeys = [
        ForeignKey(
            entity = ChatThreadEntity::class,
            parentColumns = ["id"],
            childColumns = ["threadId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("threadId")]
)
data class ChatMessageEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val threadId: Long,
    val role: String, // "user" or "model"
    val content: String,
    val hasImage: Boolean = false,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "flashcard_decks")
data class FlashcardDeckEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val subject: String,
    val difficulty: String,
    val createdAt: Long = System.currentTimeMillis(),
    val lastStudiedAt: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "flashcards",
    foreignKeys = [
        ForeignKey(
            entity = FlashcardDeckEntity::class,
            parentColumns = ["id"],
            childColumns = ["deckId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("deckId")]
)
data class FlashcardEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val deckId: Long,
    val front: String,
    val back: String,
    val hint: String = "",
    val isMastered: Boolean = false,
    val reviewCount: Int = 0,
    val easeFactor: Float = 2.5f,
    val intervalDays: Int = 0,
    val repetitions: Int = 0,
    val dueAtMillis: Long = 0L
)

@Entity(tableName = "quizzes")
data class QuizEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val subject: String,
    val difficulty: String,
    val bestScore: Int = -1,
    val totalQuestions: Int = 0,
    val attempts: Int = 0,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "quiz_questions",
    foreignKeys = [
        ForeignKey(
            entity = QuizEntity::class,
            parentColumns = ["id"],
            childColumns = ["quizId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("quizId")]
)
data class QuizQuestionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val quizId: Long,
    val question: String,
    val optionA: String,
    val optionB: String,
    val optionC: String,
    val optionD: String,
    val correctIndex: Int,
    val explanation: String
)

@Entity(tableName = "study_notes")
data class StudyNoteEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val subject: String,
    val content: String,
    val summary: String = "",
    val isPinned: Boolean = false,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "essays")
data class EssayEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val essayType: String,
    val prompt: String = "",
    val thesis: String = "",
    val content: String = "",
    val targetWords: Int = 600,
    val outline: String = "",
    val lastFeedbackJson: String = "",
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "bookmarked_jobs")
data class BookmarkedJobEntity(
    @PrimaryKey val jobId: String,
    val savedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "career_plans")
data class CareerPlanEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val qualificationsCsv: String,
    val focusGoal: String,
    val resultJson: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "paper_analyses")
data class PaperAnalysisEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val sourceNames: String,
    val overview: String,
    val resultJson: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "study_activity")
data class StudyActivityEntity(
    @PrimaryKey val dateKey: String, // yyyy-MM-dd
    val reviewCount: Int = 0,
    val quizCount: Int = 0,
    val essayCount: Int = 0
)

@Entity(tableName = "quiz_attempts")
data class QuizAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val quizId: Long,
    val subject: String,
    val correctCount: Int,
    val wrongCount: Int,
    val skippedCount: Int,
    val totalQuestions: Int,
    val netScore: Float,
    val accuracyPct: Int,
    val negativePenalty: Float,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "exam_events")
data class ExamEventEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val jobId: String = "",
    val examName: String,
    val eventType: String, // Notification, Form Deadline, Admit Card, Exam Date, Interview
    val eventDateMillis: Long,
    val notes: String = "",
    val reminderEnabled: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "current_affairs")
data class CurrentAffairsEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val dateKey: String,
    val title: String,
    val examFocus: String,
    val itemsJson: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "syllabus_items")
data class SyllabusItemEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val examTitle: String,
    val moduleName: String,
    val topicName: String,
    val priority: String = "Core",
    val isCompleted: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "interview_sessions")
data class InterviewSessionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val track: String,
    val question: String,
    val answerText: String,
    val overallScore: Int,
    val feedbackJson: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "mistake_items")
data class MistakeItemEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val source: String = "OMR", // "OMR", "SIMULATOR", "QUIZ"
    val subject: String = "General",
    val questionText: String,
    val yourAnswer: String,
    val correctAnswer: String,
    val explanation: String = "",
    val errorTag: String = "Concept Gap", // Concept Gap, Silly Mistake, Guessed, Time Pressure
    val isResolved: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "omr_reports")
data class OmrReportEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val examTitle: String,
    val mode: String, // "CHECK_OMR", "SOLVE_PAPER", "SIMULATOR"
    val totalQuestions: Int,
    val correctCount: Int,
    val wrongCount: Int,
    val unattemptedCount: Int,
    val positivePerQ: Float,
    val negativePerQ: Float,
    val totalPositiveMarks: Float,
    val totalNegativeDeduction: Float,
    val finalScore: Float,
    val maxMarks: Float,
    val accuracyPct: Int,
    val fullReportText: String,
    val createdAt: Long = System.currentTimeMillis()
)
