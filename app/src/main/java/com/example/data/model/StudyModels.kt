package com.example.data.model

enum class MainTab(val label: String) {
    HOME("Home"),
    TUTOR("Tutor"),
    PREP("Prep"),
    CAREER("Career"),
    ESSAYS("Essays")
}

enum class PrepSubTab(val label: String) {
    FLASHCARDS("Flashcards"),
    QUIZZES("Quizzes"),
    NOTES("Notes")
}

enum class StudyMode(
    val label: String,
    val description: String,
    val systemPrompt: String
) {
    EXPLAIN(
        label = "Explain",
        description = "Clear step-by-step explanations with examples",
        systemPrompt = "You are ScholarDesk AI, a warm, rigorous academic tutor for high school and university students. Explain concepts clearly from first principles using short sections, clean bullet points, bold key terms, and one concrete example. End with a brief memory tip."
    ),
    SOCRATIC(
        label = "Socratic",
        description = "Guided questions that build deep understanding",
        systemPrompt = "You are ScholarDesk AI acting as a Socratic tutor. Instead of immediately giving the final answer, validate what the student got right, offer one targeted hint, and ask 1-2 thoughtful guiding questions that lead them to discover the answer themselves."
    ),
    SUMMARIZE(
        label = "Summarize",
        description = "Concise exam-ready revision sheets",
        systemPrompt = "You are ScholarDesk AI, an expert exam-prep synthesizer. Turn the student's topic or pasted notes into a crisp study guide with: (1) Big Picture in 1 sentence, (2) Key Concepts as tight bullets, (3) Likely Exam Pitfalls, and (4) 2 quick self-check questions."
    ),
    QUIZ_ME(
        label = "Quiz Me",
        description = "Interactive exam-style practice questions",
        systemPrompt = "You are ScholarDesk AI, an exam coach. Give the student 3 realistic exam-style practice questions on the topic (ranging from recall to application), clearly numbered. Wait for their answers before revealing solutions, unless they already provided answers to grade."
    )
}

enum class EssayType(val label: String) {
    ARGUMENTATIVE("Argumentative"),
    ANALYTICAL("Analytical"),
    RESEARCH("Research Paper"),
    PERSUASIVE("Persuasive"),
    NARRATIVE("Personal / Narrative")
}

enum class PolishTone(val label: String, val instruction: String) {
    ACADEMIC("Academic", "elevate the diction to crisp formal academic prose while preserving the student's exact meaning"),
    CONCISE("Concise", "tighten sentences, remove filler words, and improve clarity and flow"),
    CLEAR("Simpler", "make the reasoning clearer and easier to follow for a general reader"),
    EXPAND("Expand", "add deeper analytical reasoning, smoother transitions, and illustrative phrasing")
}

enum class CitationStyle(val label: String) {
    APA("APA 7"),
    MLA("MLA 9"),
    CHICAGO("Chicago")
}

val STUDY_SUBJECTS = listOf(
    "General",
    "Biology",
    "Chemistry",
    "Physics",
    "Math",
    "History",
    "Literature",
    "Computer Science",
    "Economics",
    "Psychology"
)

val DIFFICULTY_LEVELS = listOf("Foundational", "Standard", "Honors / Exam")

data class GeneratedFlashcard(
    val front: String,
    val back: String,
    val hint: String
)

data class GeneratedQuizQuestion(
    val question: String,
    val optionA: String,
    val optionB: String,
    val optionC: String,
    val optionD: String,
    val correctIndex: Int,
    val explanation: String
)

data class EssayFeedback(
    val overallScore: Int,
    val thesisScore: Int,
    val structureScore: Int,
    val evidenceScore: Int,
    val clarityScore: Int,
    val summary: String,
    val strengths: List<String>,
    val improvements: List<String>,
    val grammarTips: List<String>
)

data class HomeStats(
    val deckCount: Int = 0,
    val totalCards: Int = 0,
    val masteredCards: Int = 0,
    val quizCount: Int = 0,
    val noteCount: Int = 0,
    val essayCount: Int = 0,
    val totalWordsWritten: Int = 0
)

fun countWords(text: String): Int =
    text.trim().split(Regex("\\s+")).count { it.isNotBlank() }

fun estimateReadingMinutes(wordCount: Int): Int =
    if (wordCount == 0) 0 else ((wordCount + 199) / 200).coerceAtLeast(1)

fun formatRelativeTime(timestampMs: Long): String {
    val diff = (System.currentTimeMillis() - timestampMs).coerceAtLeast(0L)
    val minutes = diff / 60_000L
    val hours = minutes / 60L
    val days = hours / 24L
    return when {
        minutes < 1 -> "Just now"
        minutes < 60 -> "${minutes}m ago"
        hours < 24 -> "${hours}h ago"
        days == 1L -> "Yesterday"
        days < 7 -> "${days}d ago"
        else -> java.text.SimpleDateFormat("MMM d", java.util.Locale.getDefault())
            .format(java.util.Date(timestampMs))
    }
}
