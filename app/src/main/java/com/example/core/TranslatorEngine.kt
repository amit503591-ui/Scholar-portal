package com.example.core

import com.example.data.BilingualVocabCatalog
import com.example.data.CetQaBilingualHelper
import com.example.data.RegionalGlossaryCatalog
import com.example.data.TranslatorLexiconCatalog
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.withTimeout
import java.util.Locale

enum class TranslationDirection(val label: String) {
    AUTO("Auto"),
    EN_TO_HI("EN → हिंदी"),
    HI_TO_EN("हिंदी → EN")
}

data class TranslationResult(
    val sourceText: String,
    val translatedText: String,
    val resolvedDirection: TranslationDirection,
    val note: String = "",
    val isLive: Boolean = false,
    val sourceLabel: String = "Offline Glossary",
    val synonyms: List<String> = emptyList(),
    val antonyms: List<String> = emptyList(),
    val paryayvachi: List<String> = emptyList(),
    val vilom: List<String> = emptyList(),
    val muhavare: List<String> = emptyList()
)

object TranslatorEngine {

    private val DEVANAGARI_REGEX = Regex("[\\u0900-\\u097F]")

    // High-yield exam, official letter, GK & everyday bilingual phrase pairs
    private val EXTRA_PAIRS: List<Pair<String, String>> = listOf(
        "notification" to "अधिसूचना",
        "circular" to "परिपत्र",
        "memorandum" to "ज्ञापन",
        "demi-official letter" to "अर्द्धशासकीय पत्र",
        "office order" to "कार्यालय आदेश",
        "press release" to "प्रेस विज्ञप्ति",
        "tender" to "निविदा",
        "amendment" to "संशोधन",
        "jurisdiction" to "अधिकार क्षेत्र",
        "quorum" to "गणपूर्ति",
        "constitution" to "संविधान",
        "fundamental rights" to "मौलिक अधिकार",
        "directive principles" to "नीति निदेशक तत्व",
        "fundamental duties" to "मूल कर्तव्य",
        "parliament" to "संसद",
        "supreme court" to "सर्वोच्च न्यायालय",
        "high court" to "उच्च न्यायालय",
        "governor" to "राज्यपाल",
        "chief minister" to "मुख्यमंत्री",
        "election commission" to "निर्वाचन आयोग",
        "budget" to "बजट",
        "inflation" to "मुद्रास्फीति / महंगाई",
        "subsidy" to "अनुदान / सब्सिडी",
        "revenue" to "राजस्व",
        "tax" to "कर",
        "unemployment" to "बेरोजगारी",
        "poverty" to "गरीबी",
        "environment" to "पर्यावरण",
        "biodiversity" to "जैव विविधता",
        "ecosystem" to "पारिस्थितिकी तंत्र",
        "climate change" to "जलवायु परिवर्तन",
        "photosynthesis" to "प्रकाश संश्लेषण",
        "gravity" to "गुरुत्वाकर्षण",
        "velocity" to "वेग",
        "acceleration" to "त्वरण",
        "energy" to "ऊर्जा",
        "resistance" to "प्रतिरोध",
        "vitamin" to "विटामिन",
        "disease" to "रोग",
        "vaccine" to "टीका",
        "blood pressure" to "रक्तचाप",
        "river" to "नदी",
        "mountain" to "पर्वत",
        "desert" to "मरुस्थल",
        "plateau" to "पठार",
        "district" to "जिला",
        "capital" to "राजधानी",
        "population" to "जनसंख्या",
        "literacy" to "साक्षरता",
        "sex ratio" to "लिंगानुपात",
        "history" to "इतिहास",
        "geography" to "भूगोल",
        "economics" to "अर्थशास्त्र",
        "politics" to "राजनीति",
        "public administration" to "लोक प्रशासन",
        "tradition" to "परंपरा",
        "folk dance" to "लोकनृत्य",
        "folk song" to "लोकगीत",
        "culture" to "संस्कृति",
        "heritage" to "विरासत",
        "fort" to "किला / दुर्ग",
        "stepwell" to "बावड़ी",
        "fair" to "मेला",
        "festival" to "त्योहार",
        "award" to "पुरस्कार",
        "scheme" to "योजना",
        "appointment" to "नियुक्ति",
        "science" to "विज्ञान",
        "computer" to "कंप्यूटर",
        "network" to "नेटवर्क",
        "security" to "सुरक्षा",
        "database" to "डेटाबेस",
        "software" to "सॉफ्टवेयर",
        "hardware" to "हार्डवेयर",
        "hello" to "नमस्ते",
        "thank you" to "धन्यवाद",
        "good morning" to "सुप्रभात",
        "good evening" to "शुभ संध्या",
        "study" to "अध्ययन / पढ़ाई",
        "revision" to "पुनरावृत्ति",
        "practice" to "अभ्यास",
        "exam" to "परीक्षा",
        "syllabus" to "पाठ्यक्रम",
        "question" to "प्रश्न",
        "answer" to "उत्तर",
        "explanation" to "व्याख्या",
        "important" to "महत्वपूर्ण",
        "education" to "शिक्षा",
        "government" to "सरकार",
        "development" to "विकास",
        "agriculture" to "कृषि",
        "industry" to "उद्योग",
        "mineral" to "खनिज",
        "independence" to "स्वतंत्रता",
        "democracy" to "लोकतंत्र",
        "justice" to "न्याय",
        "equality" to "समानता",
        "knowledge" to "ज्ञान",
        "success" to "सफलता",
        "hard work" to "कठिन परिश्रम",
        "time" to "समय",
        "water" to "जल",
        "forest" to "वन",
        "soil" to "मृदा / मिट्टी",
        "crop" to "फसल",
        "power" to "शक्ति / विद्युत",
        "health" to "स्वास्थ्य",
        "society" to "समाज",
        "language" to "भाषा",
        "grammar" to "व्याकरण",
        "vocabulary" to "शब्दावली",
        "summary" to "सारांश",
        "example" to "उदाहरण",
        "difference" to "अंतर",
        "meaning" to "अर्थ",
        "right" to "सही / अधिकार",
        "wrong" to "गलत",
        "true" to "सत्य",
        "false" to "असत्य",
        "increase" to "बढ़ना / वृद्धि",
        "decrease" to "घटना / कमी",
        "start" to "प्रारंभ / शुरू करना",
        "stop" to "रुकना / बंद करना",
        "help" to "सहायता / मदद",
        "how are you" to "आप कैसे हैं?",
        "what is your name" to "आपका नाम क्या है?",
        "all the best" to "शुभकामनाएँ"
    )

    private val enToHiMap: Map<String, String> by lazy {
        buildMap {
            EXTRA_PAIRS.forEach { (en, hi) -> put(en.lowercase(Locale.US), hi) }
            BilingualVocabCatalog.cards.forEach { card ->
                val enKey = card.frontEn.trim().lowercase(Locale.US)
                if (enKey.isNotEmpty() && card.frontHi.isNotBlank()) {
                    putIfAbsent(enKey, card.frontHi.trim())
                }
            }
            RegionalGlossaryCatalog.packs.firstOrNull { it.code == "hi" }?.terms?.forEach { term ->
                val enKey = term.english.trim().lowercase(Locale.US)
                if (enKey.isNotEmpty() && term.translated.isNotBlank()) {
                    putIfAbsent(enKey, term.translated.trim())
                }
            }
        }
    }

    private val hiToEnMap: Map<String, String> by lazy {
        buildMap {
            EXTRA_PAIRS.forEach { (en, hi) ->
                hi.split("/", ",").forEach { variant ->
                    val k = variant.trim().lowercase(Locale.ROOT)
                    if (k.isNotEmpty()) putIfAbsent(k, en.replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.US) else it.toString() })
                }
            }
            BilingualVocabCatalog.cards.forEach { card ->
                card.frontHi.split("/", ",").forEach { variant ->
                    val k = variant.trim().lowercase(Locale.ROOT)
                    if (k.isNotEmpty()) putIfAbsent(k, card.frontEn.trim())
                }
            }
            RegionalGlossaryCatalog.packs.firstOrNull { it.code == "hi" }?.terms?.forEach { term ->
                term.translated.split("/", ",").forEach { variant ->
                    val k = variant.trim().lowercase(Locale.ROOT)
                    if (k.isNotEmpty()) putIfAbsent(k, term.english.trim())
                }
            }
        }
    }

    private val primaryModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.5-flash-lite",
            systemInstruction = content {
                text(
                    "You are a fast, accurate English–Hindi exam translator & vocabulary coach. " +
                        "Respond strictly using these labeled lines (omit a line only if not applicable):\n" +
                        "TRANSLATION: <natural, accurate translation>\n" +
                        "SYNONYMS: <2-4 comma-separated English synonyms>\n" +
                        "ANTONYMS: <2-4 comma-separated English antonyms>\n" +
                        "PARYAYVACHI: <3-5 comma-separated Hindi पर्यायवाची in Devanagari>\n" +
                        "VILOM: <1-3 comma-separated Hindi विलोमशब्द in Devanagari>\n" +
                        "NOTE: <1 short grammar/usage/idiom tip>"
                )
            },
            generationConfig = generationConfig {
                maxOutputTokens = 520
                thinkingConfig = thinkingConfig { thinkingLevel = ThinkingLevel.LOW }
            }
        )
    }

    private val fallbackModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-4-hydrogen",
            systemInstruction = content {
                text(
                    "Translate accurately between English and Hindi. Format:\n" +
                        "TRANSLATION: <accurate translation>\n" +
                        "NOTE: <optional concise meaning/tip>"
                )
            },
            generationConfig = generationConfig {
                maxOutputTokens = 400
                thinkingConfig = thinkingConfig { thinkingLevel = ThinkingLevel.LOW }
            }
        )
    }

    fun detectDirection(text: String, preferred: TranslationDirection = TranslationDirection.AUTO): TranslationDirection {
        if (preferred != TranslationDirection.AUTO) return preferred
        return if (DEVANAGARI_REGEX.containsMatchIn(text)) {
            TranslationDirection.HI_TO_EN
        } else {
            TranslationDirection.EN_TO_HI
        }
    }

    suspend fun translate(
        rawText: String,
        direction: TranslationDirection = TranslationDirection.AUTO,
        isOnline: Boolean
    ): TranslationResult {
        val text = rawText.trim()
        val resolved = detectDirection(text, direction)
        if (text.isEmpty()) {
            return TranslationResult("", "", resolved, "", false, "Empty")
        }

        // First try fast live cloud translation when online
        if (isOnline) {
            val cloudResult = runCatching { translateWithCloud(text, resolved) }
                .onFailure { if (it is CancellationException) throw it }
                .getOrNull()
            if (cloudResult != null && cloudResult.translatedText.isNotBlank()) {
                return cloudResult
            }
        }

        // Graceful offline dictionary / phrase fallback
        return attachLexicon(translateOffline(text, resolved), text)
    }

    private fun attachLexicon(res: TranslationResult, rawQuery: String): TranslationResult {
        val local = TranslatorLexiconCatalog.lookup(rawQuery)
        val localFromTranslated = if (res.translatedText.isNotBlank() && res.translatedText.length <= 40) {
            TranslatorLexiconCatalog.lookup(res.translatedText)
        } else null
        return res.copy(
            synonyms = (res.synonyms + local.synonyms + localFromTranslated?.synonyms.orEmpty()).distinct().take(6),
            antonyms = (res.antonyms + local.antonyms + localFromTranslated?.antonyms.orEmpty()).distinct().take(6),
            paryayvachi = (res.paryayvachi + local.paryayvachi + localFromTranslated?.paryayvachi.orEmpty()).distinct().take(6),
            vilom = (res.vilom + local.vilom + localFromTranslated?.vilom.orEmpty()).distinct().take(4),
            muhavare = (res.muhavare + local.muhavare + localFromTranslated?.muhavare.orEmpty()).distinct().take(3)
        )
    }

    private suspend fun translateWithCloud(text: String, resolved: TranslationDirection): TranslationResult? {
        val targetLang = if (resolved == TranslationDirection.EN_TO_HI) "Hindi (Devanagari script)" else "English"
        val srcLang = if (resolved == TranslationDirection.EN_TO_HI) "English" else "Hindi"
        val prompt = "Translate this $srcLang text into clear, natural $targetLang:\n\n$text"

        val responseText = try {
            withTimeout(12_000L) {
                primaryModel.generateContent(prompt).text.orEmpty()
            }
        } catch (e: CancellationException) {
            throw e
        } catch (_: Throwable) {
            withTimeout(18_000L) {
                fallbackModel.generateContent(prompt).text.orEmpty()
            }
        }.trim()

        if (responseText.isBlank()) return null

        val lines = responseText.lines().map { it.trim() }.filter { it.isNotEmpty() }
        fun parseList(prefix: String): List<String> =
            lines.firstOrNull { it.startsWith(prefix, ignoreCase = true) }
                ?.substringAfter(":")?.split(",", "،", "|")
                ?.map { it.trim() }
                ?.filter { it.isNotBlank() && !it.equals("none", ignoreCase = true) && it != "N/A" }
                .orEmpty()

        val trLine = lines.firstOrNull { it.startsWith("TRANSLATION:", ignoreCase = true) }
            ?.substringAfter(":")?.trim()
        val noteLine = lines.firstOrNull { it.startsWith("NOTE:", ignoreCase = true) }
            ?.substringAfter(":")?.trim().orEmpty()

        val finalTranslation = trLine?.takeIf { it.isNotBlank() } ?: responseText
        return attachLexicon(
            TranslationResult(
                sourceText = text,
                translatedText = finalTranslation,
                resolvedDirection = resolved,
                note = noteLine,
                isLive = true,
                sourceLabel = "Live AI Translation",
                synonyms = parseList("SYNONYMS:"),
                antonyms = parseList("ANTONYMS:"),
                paryayvachi = parseList("PARYAYVACHI:"),
                vilom = parseList("VILOM:")
            ),
            text
        )
    }

    fun translateOffline(rawText: String, direction: TranslationDirection = TranslationDirection.AUTO): TranslationResult {
        val text = rawText.trim()
        val resolved = detectDirection(text, direction)
        val key = text.lowercase(Locale.ROOT).trimEnd('.', '?', '!', '।', ',')

        if (resolved == TranslationDirection.EN_TO_HI) {
            val exact = enToHiMap[key]
            if (exact != null) {
                val vocabCard = BilingualVocabCatalog.cards.firstOrNull { it.frontEn.equals(text, ignoreCase = true) }
                val note = vocabCard?.meaningHi?.takeIf { it.isNotBlank() }
                    ?: vocabCard?.meaningEn?.takeIf { it.isNotBlank() }
                    ?: "Exact exam glossary match"
                return attachLexicon(
                    TranslationResult(text, exact, resolved, note, false, "Offline Exam Glossary"),
                    text
                )
            }

            // Partial word-by-word glossary replacement + existing helper
            val words = text.split(Regex("\\s+"))
            var hitCount = 0
            val mappedWords = words.map { w ->
                val clean = w.lowercase(Locale.US).trim(',', '.', '?', '!', ';', ':', '(', ')')
                val hit = enToHiMap[clean]
                if (hit != null) {
                    hitCount++
                    hit.substringBefore("/").trim()
                } else w
            }
            if (hitCount > 0) {
                return TranslationResult(
                    sourceText = text,
                    translatedText = mappedWords.joinToString(" "),
                    resolvedDirection = resolved,
                    note = "Offline word match ($hitCount/${words.size} terms). Connect online for full sentence translation.",
                    isLive = false,
                    sourceLabel = "Offline Exam Glossary"
                )
            }
            val helperFallback = runCatching { CetQaBilingualHelper.toHindiText(text) }.getOrNull().orEmpty()
            val usable = helperFallback.isNotBlank() && helperFallback != text
            return TranslationResult(
                sourceText = text,
                translatedText = if (usable) helperFallback else "Connect to internet for full translation of this sentence.",
                resolvedDirection = resolved,
                note = if (usable) "Offline study helper" else "Offline glossary supports exam & daily keywords.",
                isLive = false,
                sourceLabel = if (usable) "Offline Study Helper" else "Offline Mode"
            )
        } else {
            val exact = hiToEnMap[key]
            if (exact != null) {
                val vocabCard = BilingualVocabCatalog.cards.firstOrNull {
                    it.frontHi.split("/", ",").any { part -> part.trim().equals(text, ignoreCase = true) }
                }
                val note = vocabCard?.meaningEn?.takeIf { it.isNotBlank() } ?: "Exact exam glossary match"
                return attachLexicon(
                    TranslationResult(text, exact, resolved, note, false, "Offline Exam Glossary"),
                    text
                )
            }

            val words = text.split(Regex("\\s+"))
            var hitCount = 0
            val mappedWords = words.map { w ->
                val clean = w.trim(',', '.', '?', '!', '।', ';', ':', '(', ')').lowercase(Locale.ROOT)
                val hit = hiToEnMap[clean]
                if (hit != null) {
                    hitCount++
                    hit
                } else w
            }
            return if (hitCount > 0) {
                TranslationResult(
                    sourceText = text,
                    translatedText = mappedWords.joinToString(" "),
                    resolvedDirection = resolved,
                    note = "Offline word match ($hitCount/${words.size} terms). Connect online for full sentence translation.",
                    isLive = false,
                    sourceLabel = "Offline Exam Glossary"
                )
            } else {
                TranslationResult(
                    sourceText = text,
                    translatedText = "पूर्ण वाक्य अनुवाद हेतु कृपया इंटरनेट से जुड़ें।",
                    resolvedDirection = resolved,
                    note = "Connect online for full Hindi → English sentence translation.",
                    isLive = false,
                    sourceLabel = "Offline Mode"
                )
            }
        }
    }
}
