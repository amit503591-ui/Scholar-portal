package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [
        ChatThreadEntity::class,
        ChatMessageEntity::class,
        FlashcardDeckEntity::class,
        FlashcardEntity::class,
        QuizEntity::class,
        QuizQuestionEntity::class,
        StudyNoteEntity::class,
        EssayEntity::class,
        BookmarkedJobEntity::class,
        CareerPlanEntity::class,
        PaperAnalysisEntity::class,
        StudyActivityEntity::class,
        QuizAttemptEntity::class,
        ExamEventEntity::class,
        CurrentAffairsEntity::class,
        SyllabusItemEntity::class,
        InterviewSessionEntity::class,
        MistakeItemEntity::class,
        OmrReportEntity::class
    ],
    version = 4,
    exportSchema = false
)
abstract class ScholarDatabase : RoomDatabase() {
    abstract fun scholarDao(): ScholarDao

    companion object {
        @Volatile
        private var INSTANCE: ScholarDatabase? = null

        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `bookmarked_jobs` (`jobId` TEXT NOT NULL, `savedAt` INTEGER NOT NULL, PRIMARY KEY(`jobId`))"
                )
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `career_plans` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `qualificationsCsv` TEXT NOT NULL, `focusGoal` TEXT NOT NULL, `resultJson` TEXT NOT NULL, `createdAt` INTEGER NOT NULL)"
                )
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `paper_analyses` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `title` TEXT NOT NULL, `sourceNames` TEXT NOT NULL, `overview` TEXT NOT NULL, `resultJson` TEXT NOT NULL, `createdAt` INTEGER NOT NULL)"
                )
            }
        }

        private val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE `flashcards` ADD COLUMN `easeFactor` REAL NOT NULL DEFAULT 2.5")
                db.execSQL("ALTER TABLE `flashcards` ADD COLUMN `intervalDays` INTEGER NOT NULL DEFAULT 0")
                db.execSQL("ALTER TABLE `flashcards` ADD COLUMN `repetitions` INTEGER NOT NULL DEFAULT 0")
                db.execSQL("ALTER TABLE `flashcards` ADD COLUMN `dueAtMillis` INTEGER NOT NULL DEFAULT 0")
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `study_activity` (`dateKey` TEXT NOT NULL, `reviewCount` INTEGER NOT NULL, `quizCount` INTEGER NOT NULL, `essayCount` INTEGER NOT NULL, PRIMARY KEY(`dateKey`))"
                )
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `quiz_attempts` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `quizId` INTEGER NOT NULL, `subject` TEXT NOT NULL, `correctCount` INTEGER NOT NULL, `wrongCount` INTEGER NOT NULL, `skippedCount` INTEGER NOT NULL, `totalQuestions` INTEGER NOT NULL, `netScore` REAL NOT NULL, `accuracyPct` INTEGER NOT NULL, `negativePenalty` REAL NOT NULL, `timestamp` INTEGER NOT NULL)"
                )
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `exam_events` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `jobId` TEXT NOT NULL, `examName` TEXT NOT NULL, `eventType` TEXT NOT NULL, `eventDateMillis` INTEGER NOT NULL, `notes` TEXT NOT NULL, `reminderEnabled` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL)"
                )
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `current_affairs` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `dateKey` TEXT NOT NULL, `title` TEXT NOT NULL, `examFocus` TEXT NOT NULL, `itemsJson` TEXT NOT NULL, `createdAt` INTEGER NOT NULL)"
                )
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `syllabus_items` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `examTitle` TEXT NOT NULL, `moduleName` TEXT NOT NULL, `topicName` TEXT NOT NULL, `priority` TEXT NOT NULL, `isCompleted` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL)"
                )
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `interview_sessions` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `track` TEXT NOT NULL, `question` TEXT NOT NULL, `answerText` TEXT NOT NULL, `overallScore` INTEGER NOT NULL, `feedbackJson` TEXT NOT NULL, `createdAt` INTEGER NOT NULL)"
                )
            }
        }

        private val MIGRATION_3_4 = object : Migration(3, 4) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `mistake_items` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `source` TEXT NOT NULL, `subject` TEXT NOT NULL, `questionText` TEXT NOT NULL, `yourAnswer` TEXT NOT NULL, `correctAnswer` TEXT NOT NULL, `explanation` TEXT NOT NULL, `errorTag` TEXT NOT NULL, `isResolved` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL)"
                )
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `omr_reports` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `examTitle` TEXT NOT NULL, `mode` TEXT NOT NULL, `totalQuestions` INTEGER NOT NULL, `correctCount` INTEGER NOT NULL, `wrongCount` INTEGER NOT NULL, `unattemptedCount` INTEGER NOT NULL, `positivePerQ` REAL NOT NULL, `negativePerQ` REAL NOT NULL, `totalPositiveMarks` REAL NOT NULL, `totalNegativeDeduction` REAL NOT NULL, `finalScore` REAL NOT NULL, `maxMarks` REAL NOT NULL, `accuracyPct` INTEGER NOT NULL, `fullReportText` TEXT NOT NULL, `createdAt` INTEGER NOT NULL)"
                )
            }
        }

        fun getInstance(context: Context): ScholarDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ScholarDatabase::class.java,
                    "scholardesk_offline.db"
                )
                    .addMigrations(MIGRATION_1_2, MIGRATION_2_3, MIGRATION_3_4)
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
