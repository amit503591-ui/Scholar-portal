package com.example.core

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import com.example.data.DailyNewsItem
import com.example.data.NewsCategory

data class WrongAnswerRecord(
    val id: String,
    val source: String,
    val questionEn: String,
    val questionHi: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanationEn: String,
    val explanationHi: String,
    val missedCount: Int = 1,
    val timestampMs: Long = System.currentTimeMillis()
)

data class StudyHighlight(
    val id: String,
    val sourceTag: String,
    val titleEn: String,
    val textEn: String,
    val textHi: String,
    val createdAtMs: Long = System.currentTimeMillis()
)

data class LiveCaArticle(
    val id: String,
    val title: String,
    val summary: String,
    val dateLabel: String,
    val url: String,
    val category: String
)

class ScholarFeatureStore(context: Context) {
    private val prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    private val _wrongAnswers = MutableStateFlow(loadWrongAnswers())
    val wrongAnswers: StateFlow<List<WrongAnswerRecord>> = _wrongAnswers.asStateFlow()

    private val _highlights = MutableStateFlow(loadHighlights())
    val highlights: StateFlow<List<StudyHighlight>> = _highlights.asStateFlow()

    private val _completedCetUnits = MutableStateFlow(loadCompletedUnits())
    val completedCetUnits: StateFlow<Set<String>> = _completedCetUnits.asStateFlow()

    private val _focusMinutesToday = MutableStateFlow(loadFocusMinutesToday())
    val focusMinutesToday: StateFlow<Int> = _focusMinutesToday.asStateFlow()

    private val _focusSessionsToday = MutableStateFlow(loadFocusSessionsToday())
    val focusSessionsToday: StateFlow<Int> = _focusSessionsToday.asStateFlow()

    private val _cachedLiveCa = MutableStateFlow(loadCachedLiveCa())
    val cachedLiveCa: StateFlow<List<LiveCaArticle>> = _cachedLiveCa.asStateFlow()

    private val _lastCaSyncLabel = MutableStateFlow(prefs.getString(KEY_CA_LAST_SYNC, "Never refreshed") ?: "Never refreshed")
    val lastCaSyncLabel: StateFlow<String> = _lastCaSyncLabel.asStateFlow()

    private val _targetMarks = MutableStateFlow(loadTargetMarks())
    val targetMarks: StateFlow<Map<String, Int>> = _targetMarks.asStateFlow()

    private val _cachedDailyNews = MutableStateFlow(loadCachedDailyNews())
    val cachedDailyNews: StateFlow<List<DailyNewsItem>> = _cachedDailyNews.asStateFlow()

    private val _lastDailyNewsSyncLabel = MutableStateFlow(
        prefs.getString(KEY_DAILY_NEWS_LAST_SYNC, "Showing curated digest • Pull to fetch live")
            ?: "Showing curated digest • Pull to fetch live"
    )
    val lastDailyNewsSyncLabel: StateFlow<String> = _lastDailyNewsSyncLabel.asStateFlow()

    fun recordWrongAnswer(record: WrongAnswerRecord) {
        val current = _wrongAnswers.value.toMutableList()
        val existingIdx = current.indexOfFirst { it.id == record.id }
        if (existingIdx >= 0) {
            val prev = current[existingIdx]
            current[existingIdx] = prev.copy(
                missedCount = prev.missedCount + 1,
                timestampMs = System.currentTimeMillis()
            )
        } else {
            current.add(0, record)
        }
        val capped = current.take(150)
        _wrongAnswers.value = capped
        saveWrongAnswers(capped)
    }

    fun removeWrongAnswer(id: String) {
        val updated = _wrongAnswers.value.filterNot { it.id == id }
        _wrongAnswers.value = updated
        saveWrongAnswers(updated)
    }

    fun clearWrongAnswers() {
        _wrongAnswers.value = emptyList()
        prefs.edit().remove(KEY_WRONG_ANSWERS).apply()
    }

    fun addHighlight(highlight: StudyHighlight): Boolean {
        val current = _highlights.value
        if (current.any { it.id == highlight.id }) return false
        val updated = listOf(highlight) + current
        _highlights.value = updated
        saveHighlights(updated)
        return true
    }

    fun removeHighlight(id: String) {
        val updated = _highlights.value.filterNot { it.id == id }
        _highlights.value = updated
        saveHighlights(updated)
    }

    fun toggleCetUnitCompleted(unitId: String) {
        val set = _completedCetUnits.value.toMutableSet()
        if (!set.add(unitId)) set.remove(unitId)
        _completedCetUnits.value = set
        prefs.edit().putStringSet(KEY_COMPLETED_CET_UNITS, set).apply()
    }

    fun logFocusSession(minutes: Int) {
        val todayKey = todayDateKey()
        val storedDate = prefs.getString(KEY_FOCUS_DATE, "")
        val newMin = (if (storedDate == todayKey) _focusMinutesToday.value else 0) + minutes
        val newCount = (if (storedDate == todayKey) _focusSessionsToday.value else 0) + 1
        _focusMinutesToday.value = newMin
        _focusSessionsToday.value = newCount
        prefs.edit()
            .putString(KEY_FOCUS_DATE, todayKey)
            .putInt(KEY_FOCUS_MINUTES, newMin)
            .putInt(KEY_FOCUS_SESSIONS, newCount)
            .apply()
    }

    fun saveCachedLiveCa(articles: List<LiveCaArticle>, timestampLabel: String) {
        _cachedLiveCa.value = articles
        _lastCaSyncLabel.value = timestampLabel
        val arr = JSONArray()
        articles.forEach { a ->
            arr.put(JSONObject().apply {
                put("id", a.id)
                put("title", a.title)
                put("summary", a.summary)
                put("dateLabel", a.dateLabel)
                put("url", a.url)
                put("category", a.category)
            })
        }
        prefs.edit()
            .putString(KEY_CA_CACHE_JSON, arr.toString())
            .putString(KEY_CA_LAST_SYNC, timestampLabel)
            .apply()
    }

    fun saveTargetMark(sectionKey: String, marks: Int) {
        val updated = _targetMarks.value.toMutableMap()
        updated[sectionKey] = marks
        _targetMarks.value = updated
        val obj = JSONObject()
        updated.forEach { (k, v) -> obj.put(k, v) }
        prefs.edit().putString(KEY_TARGET_MARKS_JSON, obj.toString()).apply()
    }

    fun saveCachedDailyNews(items: List<DailyNewsItem>, syncLabel: String) {
        _cachedDailyNews.value = items
        _lastDailyNewsSyncLabel.value = syncLabel
        val arr = JSONArray()
        items.forEach { n ->
            arr.put(JSONObject().apply {
                put("id", n.id)
                put("titleEn", n.titleEn)
                put("titleHi", n.titleHi)
                put("summaryEn", n.summaryEn)
                put("summaryHi", n.summaryHi)
                put("category", n.category.name)
                put("dateLabel", n.dateLabel)
                put("ageDaysHint", n.ageDaysHint)
                put("timestampMs", n.timestampMs)
                put("sourceName", n.sourceName)
                put("url", n.url)
                put("keyFact", n.keyFact)
                put("isLiveFetched", n.isLiveFetched)
            })
        }
        prefs.edit()
            .putString(KEY_DAILY_NEWS_CACHE_JSON, arr.toString())
            .putString(KEY_DAILY_NEWS_LAST_SYNC, syncLabel)
            .apply()
    }

    private fun loadWrongAnswers(): List<WrongAnswerRecord> {
        val raw = prefs.getString(KEY_WRONG_ANSWERS, null) ?: return emptyList()
        return runCatching {
            val arr = JSONArray(raw)
            (0 until arr.length()).map { i ->
                val o = arr.getJSONObject(i)
                val optsArr = o.getJSONArray("options")
                val opts = (0 until optsArr.length()).map { optsArr.getString(it) }
                WrongAnswerRecord(
                    id = o.getString("id"),
                    source = o.optString("source", "Practice"),
                    questionEn = o.getString("questionEn"),
                    questionHi = o.optString("questionHi", ""),
                    options = opts,
                    correctIndex = o.getInt("correctIndex"),
                    explanationEn = o.optString("explanationEn", ""),
                    explanationHi = o.optString("explanationHi", ""),
                    missedCount = o.optInt("missedCount", 1),
                    timestampMs = o.optLong("timestampMs", 0L)
                )
            }
        }.getOrDefault(emptyList())
    }

    private fun saveWrongAnswers(list: List<WrongAnswerRecord>) {
        val arr = JSONArray()
        list.forEach { r ->
            val opts = JSONArray()
            r.options.forEach { opts.put(it) }
            arr.put(JSONObject().apply {
                put("id", r.id)
                put("source", r.source)
                put("questionEn", r.questionEn)
                put("questionHi", r.questionHi)
                put("options", opts)
                put("correctIndex", r.correctIndex)
                put("explanationEn", r.explanationEn)
                put("explanationHi", r.explanationHi)
                put("missedCount", r.missedCount)
                put("timestampMs", r.timestampMs)
            })
        }
        prefs.edit().putString(KEY_WRONG_ANSWERS, arr.toString()).apply()
    }

    private fun loadHighlights(): List<StudyHighlight> {
        val raw = prefs.getString(KEY_HIGHLIGHTS, null) ?: return emptyList()
        return runCatching {
            val arr = JSONArray(raw)
            (0 until arr.length()).map { i ->
                val o = arr.getJSONObject(i)
                StudyHighlight(
                    id = o.getString("id"),
                    sourceTag = o.optString("sourceTag", "Notes"),
                    titleEn = o.getString("titleEn"),
                    textEn = o.getString("textEn"),
                    textHi = o.optString("textHi", ""),
                    createdAtMs = o.optLong("createdAtMs", 0L)
                )
            }
        }.getOrDefault(emptyList())
    }

    private fun saveHighlights(list: List<StudyHighlight>) {
        val arr = JSONArray()
        list.forEach { h ->
            arr.put(JSONObject().apply {
                put("id", h.id)
                put("sourceTag", h.sourceTag)
                put("titleEn", h.titleEn)
                put("textEn", h.textEn)
                put("textHi", h.textHi)
                put("createdAtMs", h.createdAtMs)
            })
        }
        prefs.edit().putString(KEY_HIGHLIGHTS, arr.toString()).apply()
    }

    private fun loadCompletedUnits(): Set<String> =
        prefs.getStringSet(KEY_COMPLETED_CET_UNITS, emptySet())?.toSet() ?: emptySet()

    private fun loadFocusMinutesToday(): Int {
        return if (prefs.getString(KEY_FOCUS_DATE, "") == todayDateKey()) {
            prefs.getInt(KEY_FOCUS_MINUTES, 0)
        } else 0
    }

    private fun loadFocusSessionsToday(): Int {
        return if (prefs.getString(KEY_FOCUS_DATE, "") == todayDateKey()) {
            prefs.getInt(KEY_FOCUS_SESSIONS, 0)
        } else 0
    }

    private fun loadCachedLiveCa(): List<LiveCaArticle> {
        val raw = prefs.getString(KEY_CA_CACHE_JSON, null) ?: return emptyList()
        return runCatching {
            val arr = JSONArray(raw)
            (0 until arr.length()).map { i ->
                val o = arr.getJSONObject(i)
                LiveCaArticle(
                    id = o.getString("id"),
                    title = o.getString("title"),
                    summary = o.optString("summary", ""),
                    dateLabel = o.optString("dateLabel", "Latest"),
                    url = o.optString("url", ""),
                    category = o.optString("category", "Current Affairs")
                )
            }
        }.getOrDefault(emptyList())
    }

    private fun loadTargetMarks(): Map<String, Int> {
        val defaults = mapOf(
            "history_culture" to 46,
            "geography" to 38,
            "polity_economy" to 42,
            "scitech_health" to 34,
            "reasoning_maths" to 48,
            "computer_ca" to 34,
            "hindi_english" to 36
        )
        val raw = prefs.getString(KEY_TARGET_MARKS_JSON, null) ?: return defaults
        return runCatching {
            val obj = JSONObject(raw)
            val map = defaults.toMutableMap()
            obj.keys().forEach { k -> map[k] = obj.getInt(k) }
            map
        }.getOrDefault(defaults)
    }

    private fun loadCachedDailyNews(): List<DailyNewsItem> {
        val raw = prefs.getString(KEY_DAILY_NEWS_CACHE_JSON, null) ?: return emptyList()
        return runCatching {
            val arr = JSONArray(raw)
            (0 until arr.length()).map { i ->
                val o = arr.getJSONObject(i)
                val catName = o.optString("category", NewsCategory.NATIONAL.name)
                val cat = runCatching { NewsCategory.valueOf(catName) }.getOrDefault(NewsCategory.NATIONAL)
                DailyNewsItem(
                    id = o.getString("id"),
                    titleEn = o.getString("titleEn"),
                    titleHi = o.optString("titleHi", ""),
                    summaryEn = o.optString("summaryEn", ""),
                    summaryHi = o.optString("summaryHi", ""),
                    category = cat,
                    dateLabel = o.optString("dateLabel", "Latest"),
                    ageDaysHint = o.optInt("ageDaysHint", 0),
                    timestampMs = o.optLong("timestampMs", System.currentTimeMillis()),
                    sourceName = o.optString("sourceName", "Live Feed"),
                    url = o.optString("url", ""),
                    keyFact = o.optString("keyFact", ""),
                    isLiveFetched = o.optBoolean("isLiveFetched", true)
                )
            }
        }.getOrDefault(emptyList())
    }

    private fun todayDateKey(): String =
        SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())

    companion object {
        private const val PREFS_NAME = "scholardesk_features_v1"
        private const val KEY_WRONG_ANSWERS = "wrong_answers_json"
        private const val KEY_HIGHLIGHTS = "highlights_json"
        private const val KEY_COMPLETED_CET_UNITS = "completed_cet_grad_units"
        private const val KEY_FOCUS_DATE = "focus_date_key"
        private const val KEY_FOCUS_MINUTES = "focus_minutes_today"
        private const val KEY_FOCUS_SESSIONS = "focus_sessions_today"
        private const val KEY_CA_CACHE_JSON = "bankersadda_ca_cache_json"
        private const val KEY_CA_LAST_SYNC = "bankersadda_ca_last_sync"
        private const val KEY_TARGET_MARKS_JSON = "cet_target_marks_json"
        private const val KEY_DAILY_NEWS_CACHE_JSON = "daily_news_cache_json"
        private const val KEY_DAILY_NEWS_LAST_SYNC = "daily_news_last_sync"
    }
}
