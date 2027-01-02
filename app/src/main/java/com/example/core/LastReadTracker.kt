package com.example.core

import android.content.Context
import com.example.data.model.ActiveToolOverlay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class LastReadEntry(
    val overlayName: String,
    val titleEn: String,
    val titleHi: String,
    val detailLabel: String,
    val itemIndex: Int = 0,
    val timestampMs: Long = System.currentTimeMillis()
) {
    val overlay: ActiveToolOverlay?
        get() = runCatching { ActiveToolOverlay.valueOf(overlayName) }.getOrNull()
}

/**
 * Persists the exact screen, bilingual title, section label, and item position
 * so students can tap "Continue Reading / जहाँ छोड़ा था वहाँ से पढ़ें" on Home.
 */
object LastReadTracker {
    private const val PREFS = "scholardesk_last_read_v1"
    private const val KEY_OVERLAY = "overlay"
    private const val KEY_TITLE_EN = "title_en"
    private const val KEY_TITLE_HI = "title_hi"
    private const val KEY_DETAIL = "detail"
    private const val KEY_INDEX = "index"
    private const val KEY_TS = "ts"

    private val _state = MutableStateFlow<LastReadEntry?>(null)
    val state: StateFlow<LastReadEntry?> = _state.asStateFlow()

    fun load(context: Context): LastReadEntry? {
        val prefs = context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val overlayName = prefs.getString(KEY_OVERLAY, null) ?: return null
        val entry = LastReadEntry(
            overlayName = overlayName,
            titleEn = prefs.getString(KEY_TITLE_EN, "Study Session").orEmpty(),
            titleHi = prefs.getString(KEY_TITLE_HI, "अध्ययन सत्र").orEmpty(),
            detailLabel = prefs.getString(KEY_DETAIL, "").orEmpty(),
            itemIndex = prefs.getInt(KEY_INDEX, 0),
            timestampMs = prefs.getLong(KEY_TS, System.currentTimeMillis())
        )
        _state.value = entry
        return entry
    }

    fun record(
        context: Context,
        overlay: ActiveToolOverlay,
        titleEn: String? = null,
        titleHi: String? = null,
        detailLabel: String = "",
        itemIndex: Int = 0
    ) {
        val (defaultEn, defaultHi) = defaultTitles(overlay)
        val entry = LastReadEntry(
            overlayName = overlay.name,
            titleEn = titleEn ?: defaultEn,
            titleHi = titleHi ?: defaultHi,
            detailLabel = detailLabel,
            itemIndex = itemIndex,
            timestampMs = System.currentTimeMillis()
        )
        context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
            .putString(KEY_OVERLAY, entry.overlayName)
            .putString(KEY_TITLE_EN, entry.titleEn)
            .putString(KEY_TITLE_HI, entry.titleHi)
            .putString(KEY_DETAIL, entry.detailLabel)
            .putInt(KEY_INDEX, entry.itemIndex)
            .putLong(KEY_TS, entry.timestampMs)
            .apply()
        _state.value = entry
    }

    fun clear(context: Context) {
        context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().clear().apply()
        _state.value = null
    }

    private fun defaultTitles(overlay: ActiveToolOverlay): Pair<String, String> = when (overlay) {
        ActiveToolOverlay.RAJASTHAN_DISTRICTS -> "Rajasthan 41 Districts" to "राजस्थान 41 जिले"
        ActiveToolOverlay.RAJASTHAN_GK_HUB -> "Rajasthan GK Master" to "राजस्थान सामान्य ज्ञान"
        ActiveToolOverlay.INDIA_STATIC_GK -> "India Static GK" to "भारत स्टैटिक जीके"
        ActiveToolOverlay.GENERAL_SCIENCE -> "General Science" to "सामान्य विज्ञान"
        ActiveToolOverlay.GENERAL_COMPUTER -> "General Computer GK" to "सामान्य कंप्यूटर ज्ञान"
        ActiveToolOverlay.RSSB_CET_GRAD_2026 -> "RSSB CET Grad 2026" to "RSSB CET स्नातक 2026"
        ActiveToolOverlay.GRAMMAR_MASTER -> "Hindi & English Grammar" to "हिंदी व अंग्रेज़ी व्याकरण"
        ActiveToolOverlay.VOCAB_HUB -> "Bilingual Vocab Hub" to "द्विभाषी शब्दावली"
        ActiveToolOverlay.DAILY_NEWS_HUB -> "Daily News & Updates" to "दैनिक समाचार व समसामयिकी"
        ActiveToolOverlay.THE_HINDU_NEWS -> "The Hindu Sections" to "द हिंदू संपादकीय व समाचार"
        ActiveToolOverlay.FREE_JOB_ALERT -> "Live Govt Job Alerts" to "सरकारी नौकरी अलर्ट"
        ActiveToolOverlay.MONTHLY_CAPSULE_PDF -> "Monthly Review Capsule" to "मासिक करंट अफेयर्स कैप्सूल"
        ActiveToolOverlay.READING_MODE -> "Focus Reading Mode" to "पठन मोड"
        ActiveToolOverlay.MNEMONIC_VAULT -> "Mnemonic Vault" to "याद करने की ट्रिक्स"
        ActiveToolOverlay.RAPID_FIRE_CARDS -> "Rapid-Fire One-Liners" to "तेज़ रिवीज़न कार्ड"
        ActiveToolOverlay.OFFICIAL_LETTER_LAB -> "Official Letter Lab" to "शासकीय पत्र लेखन"
        ActiveToolOverlay.MATH_FORMULA_SOLVER -> "Math Formula Solver" to "गणित सूत्र व हल"
        ActiveToolOverlay.STATEMENT_DRILL -> "Statement & Difficulty Drill" to "कथन-कारण अभ्यास"
        ActiveToolOverlay.CUSTOM_MOCK_BUILDER -> "Custom Mock Builder" to "कस्टम मॉक टेस्ट"
        ActiveToolOverlay.SMART_SRS_DECK -> "Smart SRS Deck" to "स्मार्ट दोहराव कार्ड"
        ActiveToolOverlay.TREND_ANALYZER -> "Exam Trend Analyzer" to "परीक्षा ट्रेंड विश्लेषण"
        ActiveToolOverlay.STUDY_COUNTDOWN_PLANNER -> "Study Countdown Planner" to "परीक्षा समय-सारणी"
        ActiveToolOverlay.MAP_QUIZ_ATLAS -> "Interactive Map Quiz Atlas" to "मानचित्र क्विज़ एटलस"
        ActiveToolOverlay.ADAPTIVE_MOCK_ENGINE -> "Adaptive Weak-Area Mock" to "कमज़ोर-विषय अडैप्टिव मॉक"
        ActiveToolOverlay.COMPARISON_MATRICES -> "Comparison Matrices" to "तुलनात्मक सारणियाँ"
        ActiveToolOverlay.ELIMINATION_COACH -> "Elimination Trap Coach" to "विकल्प विलोपन कोच"
        ActiveToolOverlay.AUDIO_PODCAST_PLAYER -> "Bilingual Audio Podcasts" to "द्विभाषी ऑडियो पॉडकास्ट"
        ActiveToolOverlay.CONSTITUTION_DIGEST -> "Full Constitution Facts" to "पूर्ण संविधान तथ्य कोष"
        ActiveToolOverlay.RAJ_ADMIN_ECONOMY -> "Raj Admin & Economy Hub" to "राजस्थान प्रशासन व अर्थव्यवस्था"
        ActiveToolOverlay.REASONING_DI_LAB -> "Reasoning & DI Chart Lab" to "तर्कशक्ति व ग्राफ (DI) लैब"
        ActiveToolOverlay.SCIENCE_DIAGRAMS_LAB -> "Science & CS Visual Lab" to "विज्ञान व कंप्यूटर आरेख लैब"
        ActiveToolOverlay.CONFUSABLE_HINDI_ENG -> "Confusable Hindi-Eng Pairs" to "शब्द-युग्म व भ्रामक शब्द"
        ActiveToolOverlay.ENVIRONMENT_ECOLOGY_HUB -> "Environment & Ecology Hub" to "पर्यावरण व पारिस्थितिकी"
        ActiveToolOverlay.DESCRIPTIVE_EVALUATOR -> "Descriptive Answer Evaluator" to "वर्णनात्मक उत्तर मूल्यांकन"
        ActiveToolOverlay.PHOTO_RESIZER -> "Photo Resizer & Compressor" to "फ़ोटो रिसाइज़र व KB कंप्रेसर"
        ActiveToolOverlay.RESUME_MAKER -> "Smart Resume Maker" to "स्मार्ट रिज़्यूमे / बायोडाटा मेकर"
        ActiveToolOverlay.IMAGE_PDF_CONVERTER -> "Image ⇄ PDF Converter" to "इमेज ⇄ PDF कन्वर्टर"
        ActiveToolOverlay.MOBILE_PRINT -> "Mobile Print Studio" to "मोबाइल प्रिंट (Wi-Fi / USB)"
        ActiveToolOverlay.ADVANCE_CONTENT_VAULT -> "Advance Vault (51 Packs • 1000 Capsules)" to "उन्नत अध्ययन कोष (51 पैक • 1000 कैप्सूल)"
        else -> overlay.name.replace("_", " ").lowercase().replaceFirstChar { it.uppercase() } to "अध्ययन मॉड्यूल"
    }
}
