package com.example.data.model

enum class CareerSubTab(val label: String) {
    GOVT_JOBS("Govt Jobs"),
    CAREER_PATH("Career Path"),
    PAPER_AI("Paper AI")
}

enum class StudentTrack(
    val label: String,
    val badge: String,
    val tagline: String,
    val recommendedFeatures: List<String>,
    val prepChecklist: List<String>
) {
    GOVT_JOB(
        label = "Govt Job Aspirants",
        badge = "Competitive Exams",
        tagline = "Structured prep for Prelims, Mains, Interviews & Negative Marking",
        recommendedFeatures = listOf(
            "Compare 5–10 previous year PDFs to spot high-weight topics",
            "Timed MCQ quizzes tuned to exam pattern & negative marking",
            "Daily current affairs & static GK summaries saved offline",
            "Essay & Precis writing practice with academic rubric scoring"
        ),
        prepChecklist = listOf(
            "Map syllabus vs. past paper frequency",
            "Track accuracy rate under negative marking",
            "Revise high-yield flashcards weekly",
            "Draft descriptive essays within word limits"
        )
    ),
    CERTIFICATE(
        label = "Professional Certificates",
        badge = "Industry & Licenses",
        tagline = "Scenario-based mastery for CPA, CFA, AWS, PMP, Nursing & IT certs",
        recommendedFeatures = listOf(
            "Upload official exam blueprints & study guides for topic weighting",
            "Build spaced-repetition flashcard decks for terms & standards",
            "Socratic AI tutor for complex case-study reasoning",
            "Mock practice quizzes mapped to domain exam weights"
        ),
        prepChecklist = listOf(
            "Review official domain percentage weights",
            "Drill weak scenario topics first",
            "Summarize frameworks in offline study notes",
            "Log full mock scores to verify readiness"
        )
    ),
    DIPLOMA(
        label = "Diploma / Polytechnic",
        badge = "Applied & Technical",
        tagline = "Bridge hands-on skills into JE roles, lateral degrees & certifications",
        recommendedFeatures = listOf(
            "Filter Govt Jobs specifically open to Diploma holders (SSC JE, RRB ALP)",
            "Explore lateral entry degree & apprenticeship pathways",
            "Snap photos of circuit diagrams, formulas, or lab notes for AI help",
            "Technical formula flashcards available offline on commutes"
        ),
        prepChecklist = listOf(
            "Combine core trade basics with aptitude",
            "Target diploma-eligible PSU & rail exams",
            "Evaluate lateral B.Tech / B.E. options",
            "Add one industry tool certification"
        )
    ),
    DEGREE(
        label = "Degree Students (UG / PG)",
        badge = "Academic & Career",
        tagline = "Balance semester exams, research essays, campus placements & PG entrance",
        recommendedFeatures = listOf(
            "Essay Studio with outlines, APA/MLA/Chicago citations & grading",
            "Compare past semester question papers to predict exam questions",
            "Career path planner combining degree + electives + extra certs",
            "Convert lecture notes into offline summaries & quizzes"
        ),
        prepChecklist = listOf(
            "Synthesize past 3 years of semester papers",
            "Draft thesis & capstone papers early",
            "Compare PG entrance vs. Govt exam options",
            "Build a verifiable portfolio or cert stack"
        )
    )
}

val QUALIFICATION_OPTIONS = listOf(
    "10th Pass (High School)",
    "12th Science (PCM)",
    "12th Science (PCB)",
    "12th Commerce",
    "12th Arts / Humanities",
    "ITI / Vocational",
    "Diploma / Polytechnic",
    "B.A. / Humanities Degree",
    "B.Sc. (Science Degree)",
    "B.Com. / Finance Degree",
    "BBA / Management",
    "BCA / Computer Apps",
    "B.Tech / B.E. (Engineering)",
    "LLB / Law Degree",
    "B.Ed / Teaching Degree",
    "B.Pharm / Nursing / Allied",
    "MBBS / Dental / Medical",
    "B.Sc. Agriculture",
    "Master's Degree (PG)",
    "Ph.D. / Research",
    "Professional Cert (CA/CPA/CFA/PMP/IT)"
)

val CAREER_GOALS = listOf(
    "Balanced Roadmap",
    "Government Jobs",
    "Higher Education",
    "Private Sector Career",
    "Professional Certifications"
)

data class GovtJobInfo(
    val id: String,
    val title: String,
    val organization: String,
    val category: String,
    val qualificationTags: List<String>,
    val educationDetail: String,
    val ageLimit: String,
    val ageRelaxation: String,
    val examPattern: List<String>,
    val markingScheme: String,
    val salaryRange: String,
    val payLevel: String,
    val perks: List<String>,
    val selectionNote: String
)

enum class SourceKind(val label: String) {
    PDF("PDF"),
    DOCX("DOCX"),
    TXT("TXT"),
    URL("Web Link"),
    TEXT("Text Note")
}

data class UploadedSource(
    val id: String,
    val name: String,
    val kind: SourceKind,
    val extractedText: String = "",
    val pageBitmaps: List<android.graphics.Bitmap> = emptyList(),
    val infoLabel: String = ""
)

data class MostAskedTopic(
    val rank: Int,
    val topic: String,
    val frequency: String,
    val priority: String,
    val weightEstimate: String,
    val appearsInSources: String,
    val studyTip: String
)

data class MostAskedQuestion(
    val rank: Int,
    val question: String,
    val topicTag: String,
    val frequency: String,
    val questionType: String,
    val keyPointsAnswer: String
)

data class PaperComparisonResult(
    val overview: String,
    val sourcesCompared: Int,
    val mostAskedTopics: List<MostAskedTopic>,
    val mostAskedQuestions: List<MostAskedQuestion>,
    val preparationStrategy: List<String>
)

data class RecommendedPathItem(
    val title: String,
    val trackType: String, // e.g., "Higher Education", "Government Job", "Career Role", "Certification"
    val timeline: String,
    val whyItFits: String,
    val keyExamsOrSteps: List<String>,
    val salaryOrOutcome: String
)

data class CareerRecommendationResult(
    val profileSummary: String,
    val bestFitPaths: List<RecommendedPathItem>,
    val higherEducationOptions: List<RecommendedPathItem>,
    val govtExamMatches: List<RecommendedPathItem>,
    val recommendedCertifications: List<RecommendedPathItem>,
    val immediateNextSteps: List<String>
)
