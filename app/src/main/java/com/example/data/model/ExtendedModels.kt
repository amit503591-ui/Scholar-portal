package com.example.data.model

import java.util.Calendar

enum class ActiveToolOverlay {
    CURRENT_AFFAIRS,
    SYLLABUS,
    EXAM_CALENDAR,
    VOICE_COACH,
    HANDWRITING_SCAN,
    STUDY_GROUPS,
    ANALYTICS,
    OMR_EVALUATOR,
    SUBJECT_FACTS,
    OMR_SIMULATOR,
    MISTAKE_NOTEBOOK,
    FOCUS_TIMER,
    FORMULA_VAULT,
    CBT_MOCK,
    REVISION_PLANNER,
    CUTOFF_ESTIMATOR,
    AUDIO_REVISION,
    TYPING_TRAINER,
    PAST_PAPERS,
    POWER_HUB,
    NTPC_GRAD_HUB,
    READING_MODE,
    RSSB_CET12_HUB,
    VGU_PGDCA_HUB,
    VMOU_BLIS_HUB,
    SYLLABUS_CAPSULES,
    SUBJECT_EBOOKS,
    TEST_SERIES,
    DETAILED_STUDY_LIBRARY,
    STUDENT_TOOLKIT,
    AUDIO_AND_CHALLENGE,
    TRACKER_AND_DOUBTS,
    GRAMMAR_MASTER,
    MONTHLY_CAPSULE_PDF,
    RSSB_CET_GRAD_2026,
    LIVE_BANKERSADDA_CA,
    PRACTICE_ARCADE,
    SMART_REVISION,
    STUDY_MASTERY,
    VOCAB_HUB,
    RAJASTHAN_GK_HUB,
    DAILY_NEWS_HUB,
    THE_HINDU_NEWS,
    FREE_JOB_ALERT,
    GLOBAL_SEARCH,
    FULL_CET_MOCK,
    RAJASTHAN_DISTRICTS,
    TIMELINE_COMPARE,
    TYPING_STENO,
    EXAM_WATCHLIST,
    INSIGHTS_RADAR,
    REVISION_REMINDERS,
    INDIA_STATIC_GK,
    GENERAL_SCIENCE,
    GENERAL_COMPUTER,
    CUSTOM_MOCK_BUILDER,
    TREND_ANALYZER,
    STATEMENT_DRILL,
    SMART_SRS_DECK,
    MNEMONIC_VAULT,
    RAPID_FIRE_CARDS,
    OFFICIAL_LETTER_LAB,
    MATH_FORMULA_SOLVER,
    STUDY_COUNTDOWN_PLANNER,
    VOICE_NOTES_CAPTURE,
    OFFLINE_BACKUP_HUB,
    MAP_QUIZ_ATLAS,
    ADAPTIVE_MOCK_ENGINE,
    COMPARISON_MATRICES,
    ELIMINATION_COACH,
    AUDIO_PODCAST_PLAYER,
    CONSTITUTION_DIGEST,
    RAJ_ADMIN_ECONOMY,
    REASONING_DI_LAB,
    SCIENCE_DIAGRAMS_LAB,
    CONFUSABLE_HINDI_ENG,
    ENVIRONMENT_ECOLOGY_HUB,
    DESCRIPTIVE_EVALUATOR,
    PHOTO_RESIZER,
    RESUME_MAKER,
    IMAGE_PDF_CONVERTER,
    MOBILE_PRINT,
    ADVANCE_CONTENT_VAULT
}

val MISTAKE_ERROR_TAGS = listOf("Concept Gap", "Silly Mistake", "Guessed", "Time Pressure")

enum class MarkingPreset(
    val label: String,
    val positiveMarks: Float,
    val negativeMarks: Float,
    val detail: String
) {
    PRACTICE("No Negative", 1f, 0f, "+1 / 0"),
    UPSC_RRB("UPSC / RRB", 2f, 0.67f, "+2 / −0.67 (−1/3)"),
    BANKING("Banking / SSC I", 1f, 0.25f, "+1 / −0.25 (−1/4)"),
    SSC_TIER2("SSC Tier II", 3f, 1f, "+3 / −1.00"),
    NEET_JEE("NEET / JEE", 4f, 1f, "+4 / −1.00"),
    STATE_PSC("State PSC", 1f, 0.33f, "+1 / −0.33 (−1/3)")
}

data class MockQuizResult(
    val correct: Int,
    val wrong: Int,
    val skipped: Int,
    val total: Int,
    val positiveTotal: Float,
    val negativePenalty: Float,
    val netScore: Float,
    val maxScore: Float,
    val accuracyPct: Int,
    val timeUsedSeconds: Int
)

data class SubjectAccuracyStat(
    val subject: String,
    val attempts: Int,
    val accuracyPct: Int,
    val avgNetScore: Float
)

data class CurrentAffairsItem(
    val category: String,
    val headline: String,
    val keyPoints: String,
    val examTakeaway: String
)

data class CurrentAffairsDigestResult(
    val title: String,
    val overview: String,
    val items: List<CurrentAffairsItem>
)

data class ExtractedSyllabusTopic(
    val moduleName: String,
    val topicName: String,
    val priority: String
)

data class HandwrittenEvaluationResult(
    val extractedText: String,
    val mode: String, // "OCR" or "GRADE"
    val score: Int,
    val summary: String,
    val strengths: List<String>,
    val missingPoints: List<String>,
    val improvedVersion: String
)

data class InterviewFeedbackResult(
    val overallScore: Int,
    val clarityScore: Int,
    val structureScore: Int,
    val depthScore: Int,
    val confidenceScore: Int,
    val summary: String,
    val strengths: List<String>,
    val improvements: List<String>,
    val sampleStrongAnswer: String
)

val ELIGIBILITY_CATEGORIES = listOf("General", "OBC", "SC", "ST", "PwBD", "Women (KVS/State)")
val EXAM_EVENT_TYPES = listOf("Notification", "Form Deadline", "Admit Card", "Exam Date", "Interview")
val INTERVIEW_TRACKS = listOf(
    "UPSC / Civil Services",
    "SSB / Defence",
    "Bank PO / Regulatory",
    "Campus Placement / Tech",
    "Academic Viva / Thesis"
)

enum class EligibilityStatus(val label: String) {
    ELIGIBLE("Eligible"),
    RELAXED_ELIGIBLE("Eligible (Relaxed)"),
    OVER_AGE("Over Age"),
    UNDER_AGE("Too Young"),
    CHECK_NOTICE("Check Notice")
}

data class EligibilityCheck(
    val status: EligibilityStatus,
    val ageYears: Int?,
    val note: String
)

fun computeAgeYears(birthDateIso: String): Int? {
    val parts = birthDateIso.trim().split("-", "/", ".")
    if (parts.size != 3) return null
    val year = parts[0].toIntOrNull() ?: return null
    val month = parts[1].toIntOrNull() ?: return null
    val day = parts[2].toIntOrNull() ?: return null
    if (year < 1940 || year > 2020 || month !in 1..12 || day !in 1..31) return null

    val today = Calendar.getInstance()
    var age = today.get(Calendar.YEAR) - year
    val curMonth = today.get(Calendar.MONTH) + 1
    val curDay = today.get(Calendar.DAY_OF_MONTH)
    if (curMonth < month || (curMonth == month && curDay < day)) {
        age--
    }
    return age.coerceAtLeast(0)
}

fun checkJobEligibility(job: GovtJobInfo, birthDateIso: String, category: String): EligibilityCheck {
    val age = computeAgeYears(birthDateIso)
        ?: return EligibilityCheck(EligibilityStatus.CHECK_NOTICE, null, "Add DOB to check age")

    // Special global/no-upper-cap handling
    val lowerLimit = job.ageLimit.lowercase()
    if (lowerLimit.contains("no upper age")) {
        return EligibilityCheck(EligibilityStatus.ELIGIBLE, age, "No upper cap for standard post")
    }

    val numbers = Regex("(\\d{2}(?:\\.5)?)")
        .findAll(job.ageLimit.substringBefore("•"))
        .mapNotNull { it.value.toFloatOrNull() }
        .toList()
    if (numbers.isEmpty()) {
        return EligibilityCheck(EligibilityStatus.CHECK_NOTICE, age, "Age varies by post")
    }

    val minAge = if (numbers.size >= 2) numbers.first() else 18f
    val baseMax = numbers.maxOrNull() ?: 35f

    val relaxation = when {
        job.category.equals("Defence", true) && job.id == "nda_cds" -> 0
        category == "OBC" -> 3
        category == "SC" || category == "ST" -> 5
        category == "PwBD" -> 10
        category.startsWith("Women") && job.id in listOf("ctet_kvs", "ugc_net", "state_psc") -> 5
        else -> 0
    }

    return when {
        age < minAge -> EligibilityCheck(
            EligibilityStatus.UNDER_AGE,
            age,
            "Starts at ${minAge.toInt()} yrs"
        )
        age <= baseMax -> EligibilityCheck(
            EligibilityStatus.ELIGIBLE,
            age,
            "Age $age within ${minAge.toInt()}–${baseMax.toInt()} yrs"
        )
        age <= baseMax + relaxation -> EligibilityCheck(
            EligibilityStatus.RELAXED_ELIGIBLE,
            age,
            "Eligible with +$relaxation yr $category relaxation"
        )
        else -> EligibilityCheck(
            EligibilityStatus.OVER_AGE,
            age,
            "Above max ${(baseMax + relaxation).toInt()} yrs ($category)"
        )
    }
}

fun formatIntervalPreview(intervalDays: Int): String = when {
    intervalDays <= 0 -> "10m"
    intervalDays == 1 -> "1d"
    intervalDays < 30 -> "${intervalDays}d"
    else -> "${intervalDays / 30}mo"
}

fun computeStreakDays(dateKeys: List<String>): Int {
    if (dateKeys.isEmpty()) return 0
    val set = dateKeys.toSet()
    val fmt = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.US)
    val cal = Calendar.getInstance()
    var streak = 0
    val todayKey = fmt.format(cal.time)
    if (todayKey !in set) {
        cal.add(Calendar.DAY_OF_YEAR, -1)
        if (fmt.format(cal.time) !in set) return 0
    }
    while (fmt.format(cal.time) in set) {
        streak++
        cal.add(Calendar.DAY_OF_YEAR, -1)
    }
    return streak
}

// --- Question Paper Solver & OMR Answer Sheet Evaluator ---
data class EvaluatedQuestionItem(
    val questionNumber: Int,
    val questionText: String,
    val markedAnswer: String, // "A", "B", "C", "D", "E", "BLANK", "MULTIPLE", or short answer
    val correctAnswer: String,
    val status: String, // "CORRECT", "WRONG", "UNATTEMPTED", "INVALID", "SOLVED"
    val explanation: String
)

data class PaperOmrEvaluationResult(
    val mode: String, // "SOLVE_PAPER" or "CHECK_OMR"
    val examTitle: String,
    val summary: String,
    val positivePerQuestion: Float,
    val negativePerQuestion: Float,
    val items: List<EvaluatedQuestionItem>
) {
    val totalQuestions: Int get() = items.size
    val correctCount: Int get() = items.count { it.status.equals("CORRECT", ignoreCase = true) }
    val wrongCount: Int get() = items.count { it.status.equals("WRONG", ignoreCase = true) }
    val unattemptedCount: Int get() = items.count {
        it.status.equals("UNATTEMPTED", ignoreCase = true) ||
            it.status.equals("INVALID", ignoreCase = true) ||
            it.markedAnswer.equals("BLANK", ignoreCase = true)
    }
    val totalPositiveMarks: Float get() = correctCount * positivePerQuestion
    val totalNegativeDeduction: Float get() = wrongCount * negativePerQuestion
    val finalScore: Float get() = totalPositiveMarks - totalNegativeDeduction
    val maxMarks: Float get() = totalQuestions * positivePerQuestion
    val accuracyPct: Int
        get() {
            val attempted = correctCount + wrongCount
            return if (attempted > 0) (correctCount * 100) / attempted else 0
        }
}

// --- Subject-Wise Important Facts for National & State Exams ---
data class ExamFactTopic(
    val id: String,
    val subject: String,
    val topic: String,
    val level: String, // "National", "State", or "Both"
    val examTags: List<String>,
    val facts: List<String>
)

data class AiFactCardResult(
    val title: String,
    val subject: String,
    val targetExams: String,
    val facts: List<String>,
    val quickMnemonic: String
)
