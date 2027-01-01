package com.example.core

import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.withTimeout

data class ArticleSummaryResult(
    val bulletsEn: List<String>,
    val bulletsHi: List<String>,
    val likelyMcqEn: String,
    val likelyMcqHi: String,
    val isLive: Boolean
)

/**
 * Generates concise 5-bullet bilingual (EN + हिंदी) exam summaries + 1 likely MCQ
 * for any Daily News or The Hindu article, with instant offline fallback.
 */
object ArticleSummaryHelper {
    private val model by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.5-flash-lite",
            systemInstruction = content {
                text(
                    "Summarize news for Indian competitive exams (UPSC/SSC/RSSB/RRB). Return EXACTLY:\n" +
                        "EN:\n- bullet 1\n- bullet 2\n- bullet 3\n- bullet 4\n- bullet 5\n" +
                        "HI:\n- हिंदी बिंदु 1\n- हिंदी बिंदु 2\n- हिंदी बिंदु 3\n- हिंदी बिंदु 4\n- हिंदी बिंदु 5\n" +
                        "MCQ_EN: <1 crisp question + 4 short options + answer>\n" +
                        "MCQ_HI: <same question in Hindi>"
                )
            },
            generationConfig = generationConfig {
                maxOutputTokens = 700
                thinkingConfig = thinkingConfig { thinkingLevel = ThinkingLevel.LOW }
            }
        )
    }

    suspend fun summarize(title: String, body: String, source: String, isOnline: Boolean): ArticleSummaryResult {
        if (isOnline) {
            val cloud = runCatching {
                val raw = withTimeout(14_000L) {
                    model.generateContent("Source: $source\nHeadline: $title\nDetails: $body").text.orEmpty()
                }
                parseSummary(raw)
            }.onFailure { if (it is CancellationException) throw it }.getOrNull()
            if (cloud != null && cloud.bulletsEn.isNotEmpty()) return cloud
        }
        return offlineSummary(title, body, source)
    }

    private fun parseSummary(raw: String): ArticleSummaryResult? {
        if (raw.isBlank()) return null
        val en = mutableListOf<String>()
        val hi = mutableListOf<String>()
        var mcqEn = ""
        var mcqHi = ""
        var mode = ""
        raw.lines().map { it.trim() }.filter { it.isNotEmpty() }.forEach { line ->
            when {
                line.equals("EN:", true) -> mode = "EN"
                line.equals("HI:", true) -> mode = "HI"
                line.startsWith("MCQ_EN:", true) -> { mcqEn = line.substringAfter(":").trim(); mode = "" }
                line.startsWith("MCQ_HI:", true) -> { mcqHi = line.substringAfter(":").trim(); mode = "" }
                line.startsWith("-") || line.startsWith("•") -> {
                    val clean = line.removePrefix("-").removePrefix("•").trim()
                    if (mode == "EN") en += clean else if (mode == "HI") hi += clean
                }
            }
        }
        if (en.isEmpty() && hi.isEmpty()) return null
        return ArticleSummaryResult(
            bulletsEn = en.ifEmpty { listOf(raw.take(240)) },
            bulletsHi = hi,
            likelyMcqEn = mcqEn,
            likelyMcqHi = mcqHi,
            isLive = true
        )
    }

    fun offlineSummary(title: String, body: String, source: String): ArticleSummaryResult {
        val trTitle = TranslatorEngine.translateOffline(title).translatedText
        val keySentences = body.split(Regex("[.!?]+"))
            .map { it.trim() }.filter { it.length >= 12 }.take(3)
        val enBullets = buildList {
            add("Headline: $title")
            keySentences.forEach { add(it) }
            add("Source: $source — verify dates, names & figures for Prelims/CET.")
        }.take(5)
        val hiBullets = listOf(
            "मुख्य समाचार: $trTitle",
            "स्रोत: $source — प्रमुख नाम, तिथि, मंत्रालय एवं राशि नोट करें।",
            "ऑनलाइन जुड़ने पर पूर्ण 5-बिंदु हिंदी सारांश और संभावित प्रश्न स्वतः बन जाएगा।"
        )
        return ArticleSummaryResult(
            bulletsEn = enBullets,
            bulletsHi = hiBullets,
            likelyMcqEn = "Quick Check: Which source/context relates to \"$title\"? ($source)",
            likelyMcqHi = "त्वरित प्रश्न: \"$title\" से संबंधित मुख्य तथ्य नोट करें।",
            isLive = false
        )
    }
}
