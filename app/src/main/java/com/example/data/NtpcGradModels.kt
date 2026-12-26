package com.example.data

import com.example.data.model.ExamFactTopic

data class NtpcWorkedExample(
    val num: Int,
    val question: String,
    val solution: String,
    val shortTrick: String
)

data class NtpcPdfTopicPack(
    val id: String,
    val section: String, // "Reasoning", "Mathematics", "General Awareness"
    val title: String,
    val hindiTitle: String,
    val frequency: String,
    val patternSummary: String,
    val masterTrickEn: String,
    val masterTrickHi: String,
    val keyFacts: List<String>,
    val examples: List<NtpcWorkedExample>
) {
    fun toExamFactTopic(): ExamFactTopic = ExamFactTopic(
        id = id,
        subject = when (section) {
            "Reasoning", "Mathematics" -> "Quant & Reasoning"
            else -> if (title.contains("Computer", true)) "Computer & IT"
            else if (title.contains("Polity", true)) "Polity"
            else if (title.contains("History", true) || title.contains("Ancient", true)) "History"
            else if (title.contains("Geo", true)) "Geography"
            else if (title.contains("Economy", true)) "Economy"
            else if (title.contains("Science", true)) "Science & Tech"
            else "Static GK"
        },
        topic = "NTPC Grad PDF: $title",
        level = "National",
        examTags = listOf("RRB", "NTPC", "NTPC Grad", "CEN 05/2024", "CEN 06/2025"),
        facts = listOf("Shift Frequency: $frequency — $patternSummary") + keyFacts
    )
}

object NtpcGradPdfCatalog {
    val cheatSheetFacts = listOf(
        "Empirical Statistics (~40% shifts): Mode = 3 × Median − 2 × Mean",
        "2-Year CI vs SI Difference: Difference = P × (R / 100)²",
        "False Weight Profit %: Gain% = [(True Weight − False Weight) / False Weight] × 100",
        "Cyclic Quadrilateral Exterior Angle: Exterior Angle = Interior Opposite Angle",
        "Common Roots (Both) of Quadratics: a₁/a₂ = b₁/b₂ = c₁/c₂"
    )

    val allPacks: List<NtpcPdfTopicPack> by lazy {
        NtpcGradReasoningPack.topics + NtpcGradMathsPack.topics + NtpcGradGaPack.topics
    }

    val asExamFactTopics: List<ExamFactTopic> by lazy {
        allPacks.map { it.toExamFactTopic() }
    }
}
