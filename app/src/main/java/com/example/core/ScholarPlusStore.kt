package com.example.core

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.json.JSONArray
import org.json.JSONObject

data class WatchlistExamItem(
    val id: String,
    val title: String,
    val board: String,
    val lastDate: String,
    val feeStatus: String = "Pending", // Pending, Paid, Exempt
    val admitCardStatus: String = "Awaited", // Awaited, Released, Appeared
    val url: String = ""
)

data class SectionAccuracyRecord(
    val sectionKey: String,
    val label: String,
    val correct: Int,
    val total: Int
) {
    val accuracyPct: Int get() = if (total > 0) (correct * 100) / total else 0
}

data class ReminderSettings(
    val morningEnabled: Boolean = false,
    val eveningEnabled: Boolean = false,
    val quietHoursEnabled: Boolean = true,
    val morningHour: Int = 7,
    val eveningHour: Int = 21
)

class ScholarPlusStore(context: Context) {
    private val prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    private val _hinduArticles = MutableStateFlow(loadHinduCache())
    val hinduArticles: StateFlow<List<TheHinduArticle>> = _hinduArticles.asStateFlow()

    private val _hinduSyncLabel = MutableStateFlow(prefs.getString(KEY_HINDU_SYNC, "Tap Refresh to fetch The Hindu live sections") ?: "")
    val hinduSyncLabel: StateFlow<String> = _hinduSyncLabel.asStateFlow()

    private val _jobAlerts = MutableStateFlow(loadJobCache())
    val jobAlerts: StateFlow<List<JobNotificationItem>> = _jobAlerts.asStateFlow()

    private val _jobSyncLabel = MutableStateFlow(prefs.getString(KEY_JOB_SYNC, "Tap Refresh to fetch FreeJobAlert.com") ?: "")
    val jobSyncLabel: StateFlow<String> = _jobSyncLabel.asStateFlow()

    private val _savedNewsIds = MutableStateFlow(prefs.getStringSet(KEY_SAVED_NEWS_IDS, emptySet())?.toSet() ?: emptySet())
    val savedNewsIds: StateFlow<Set<String>> = _savedNewsIds.asStateFlow()

    private val _watchlist = MutableStateFlow(loadWatchlist())
    val watchlist: StateFlow<List<WatchlistExamItem>> = _watchlist.asStateFlow()

    private val _sectionStats = MutableStateFlow(loadSectionStats())
    val sectionStats: StateFlow<List<SectionAccuracyRecord>> = _sectionStats.asStateFlow()

    private val _reminders = MutableStateFlow(loadReminders())
    val reminders: StateFlow<ReminderSettings> = _reminders.asStateFlow()

    fun saveHinduCache(list: List<TheHinduArticle>, label: String) {
        _hinduArticles.value = list
        _hinduSyncLabel.value = label
        val arr = JSONArray()
        list.forEach { a ->
            arr.put(JSONObject().apply {
                put("id", a.id); put("title", a.title); put("summary", a.summary)
                put("section", a.section.name); put("dateLabel", a.dateLabel); put("url", a.url)
            })
        }
        prefs.edit().putString(KEY_HINDU_JSON, arr.toString()).putString(KEY_HINDU_SYNC, label).apply()
    }

    fun saveJobCache(list: List<JobNotificationItem>, label: String) {
        _jobAlerts.value = list
        _jobSyncLabel.value = label
        val arr = JSONArray()
        list.forEach { j ->
            arr.put(JSONObject().apply {
                put("id", j.id); put("title", j.title); put("board", j.board)
                put("qualification", j.qualification); put("lastDate", j.lastDate)
                put("category", j.category.name); put("url", j.url)
            })
        }
        prefs.edit().putString(KEY_JOB_JSON, arr.toString()).putString(KEY_JOB_SYNC, label).apply()
    }

    fun toggleSavedNews(id: String): Boolean {
        val next = _savedNewsIds.value.toMutableSet()
        val added = if (id in next) { next.remove(id); false } else { next.add(id); true }
        _savedNewsIds.value = next
        prefs.edit().putStringSet(KEY_SAVED_NEWS_IDS, next).apply()
        return added
    }

    fun addToWatchlist(item: WatchlistExamItem): Boolean {
        val cur = _watchlist.value
        if (cur.any { it.id == item.id || it.title.equals(item.title, ignoreCase = true) }) return false
        val next = listOf(item) + cur
        _watchlist.value = next
        saveWatchlist(next)
        return true
    }

    fun updateWatchlistStatus(id: String, feeStatus: String, admitCardStatus: String) {
        val next = _watchlist.value.map {
            if (it.id == id) it.copy(feeStatus = feeStatus, admitCardStatus = admitCardStatus) else it
        }
        _watchlist.value = next
        saveWatchlist(next)
    }

    fun removeWatchlist(id: String) {
        val next = _watchlist.value.filterNot { it.id == id }
        _watchlist.value = next
        saveWatchlist(next)
    }

    fun recordSectionResult(sectionKey: String, isCorrect: Boolean) {
        val next = _sectionStats.value.map { rec ->
            if (rec.sectionKey == sectionKey) {
                rec.copy(correct = rec.correct + if (isCorrect) 1 else 0, total = rec.total + 1)
            } else rec
        }
        _sectionStats.value = next
        val arr = JSONArray()
        next.forEach {
            arr.put(JSONObject().apply {
                put("k", it.sectionKey); put("l", it.label); put("c", it.correct); put("t", it.total)
            })
        }
        prefs.edit().putString(KEY_SECTION_STATS, arr.toString()).apply()
    }

    fun saveReminders(settings: ReminderSettings) {
        _reminders.value = settings
        prefs.edit()
            .putBoolean(KEY_REM_MORNING, settings.morningEnabled)
            .putBoolean(KEY_REM_EVENING, settings.eveningEnabled)
            .putBoolean(KEY_REM_QUIET, settings.quietHoursEnabled)
            .putInt(KEY_REM_M_HOUR, settings.morningHour)
            .putInt(KEY_REM_E_HOUR, settings.eveningHour)
            .apply()
    }

    private fun loadHinduCache(): List<TheHinduArticle> {
        val raw = prefs.getString(KEY_HINDU_JSON, null) ?: return emptyList()
        return runCatching {
            val arr = JSONArray(raw)
            (0 until arr.length()).map { i ->
                val o = arr.getJSONObject(i)
                val sec = runCatching { HinduSection.valueOf(o.optString("section", "NATIONAL")) }.getOrDefault(HinduSection.NATIONAL)
                TheHinduArticle(o.getString("id"), o.getString("title"), o.optString("summary", ""), sec, o.optString("dateLabel", "Latest"), o.optString("url", ""))
            }
        }.getOrDefault(emptyList())
    }

    private fun loadJobCache(): List<JobNotificationItem> {
        val raw = prefs.getString(KEY_JOB_JSON, null) ?: return emptyList()
        return runCatching {
            val arr = JSONArray(raw)
            (0 until arr.length()).map { i ->
                val o = arr.getJSONObject(i)
                val cat = runCatching { JobAlertCategory.valueOf(o.optString("category", "LATEST")) }.getOrDefault(JobAlertCategory.LATEST)
                JobNotificationItem(
                    o.getString("id"), o.getString("title"), o.optString("board", "Govt Notification"),
                    o.optString("qualification", "See notice"), o.optString("lastDate", "Check notice"),
                    cat, o.optString("url", ""), isLiveFetched = true
                )
            }
        }.getOrDefault(emptyList())
    }

    private fun loadWatchlist(): List<WatchlistExamItem> {
        val defaults = listOf(
            WatchlistExamItem("wl_cet_grad", "RSSB CET (Graduation Level) 2026", "RSSB Rajasthan", "Check RSSB Portal", "Pending", "Awaited", "https://rssb.rajasthan.gov.in"),
            WatchlistExamItem("wl_cet_12", "RSSB CET (10+2) Exam", "RSSB Rajasthan", "Check RSSB Portal", "Pending", "Awaited", "https://rssb.rajasthan.gov.in"),
            WatchlistExamItem("wl_rrb_ntpc", "RRB NTPC Graduate CBT-1", "Railway (RRB)", "Check RRB Portal", "Pending", "Awaited", "https://www.rrbapply.gov.in"),
            WatchlistExamItem("wl_vmou_blis", "VMOU BLIS Term-End Exam", "VMOU Kota", "University Notice", "Pending", "Awaited", "https://www.vmou.ac.in"),
            WatchlistExamItem("wl_vgu_pgdca", "VGU PGDCA Semester Exam", "VGU Jaipur", "University Notice", "Pending", "Awaited", "https://vgu.ac.in")
        )
        val raw = prefs.getString(KEY_WATCHLIST_JSON, null) ?: return defaults
        return runCatching {
            val arr = JSONArray(raw)
            (0 until arr.length()).map { i ->
                val o = arr.getJSONObject(i)
                WatchlistExamItem(
                    o.getString("id"), o.getString("title"), o.optString("board", ""),
                    o.optString("lastDate", ""), o.optString("feeStatus", "Pending"),
                    o.optString("admitCardStatus", "Awaited"), o.optString("url", "")
                )
            }
        }.getOrDefault(defaults)
    }

    private fun saveWatchlist(items: List<WatchlistExamItem>) {
        val arr = JSONArray()
        items.forEach {
            arr.put(JSONObject().apply {
                put("id", it.id); put("title", it.title); put("board", it.board)
                put("lastDate", it.lastDate); put("feeStatus", it.feeStatus)
                put("admitCardStatus", it.admitCardStatus); put("url", it.url)
            })
        }
        prefs.edit().putString(KEY_WATCHLIST_JSON, arr.toString()).apply()
    }

    private fun loadSectionStats(): List<SectionAccuracyRecord> {
        val defaults = listOf(
            SectionAccuracyRecord("history_culture", "History & Art", 7, 10),
            SectionAccuracyRecord("geography", "Geography", 6, 10),
            SectionAccuracyRecord("polity_economy", "Polity & Econ", 5, 10),
            SectionAccuracyRecord("scitech_health", "Sci-Tech & Health", 6, 10),
            SectionAccuracyRecord("reasoning_maths", "Math & Reasoning", 8, 10),
            SectionAccuracyRecord("computer_ca", "Computer & CA", 7, 10),
            SectionAccuracyRecord("hindi_english", "Hindi & English", 7, 10)
        )
        val raw = prefs.getString(KEY_SECTION_STATS, null) ?: return defaults
        return runCatching {
            val arr = JSONArray(raw)
            if (arr.length() != 7) return@runCatching defaults
            (0 until arr.length()).map { i ->
                val o = arr.getJSONObject(i)
                SectionAccuracyRecord(o.getString("k"), o.getString("l"), o.getInt("c"), o.getInt("t"))
            }
        }.getOrDefault(defaults)
    }

    private fun loadReminders(): ReminderSettings = ReminderSettings(
        morningEnabled = prefs.getBoolean(KEY_REM_MORNING, false),
        eveningEnabled = prefs.getBoolean(KEY_REM_EVENING, false),
        quietHoursEnabled = prefs.getBoolean(KEY_REM_QUIET, true),
        morningHour = prefs.getInt(KEY_REM_M_HOUR, 7),
        eveningHour = prefs.getInt(KEY_REM_E_HOUR, 21)
    )

    companion object {
        private const val PREFS_NAME = "scholardesk_plus_v1"
        private const val KEY_HINDU_JSON = "hindu_cache_json"
        private const val KEY_HINDU_SYNC = "hindu_sync_label"
        private const val KEY_JOB_JSON = "fja_cache_json"
        private const val KEY_JOB_SYNC = "fja_sync_label"
        private const val KEY_SAVED_NEWS_IDS = "saved_news_ids"
        private const val KEY_WATCHLIST_JSON = "watchlist_json"
        private const val KEY_SECTION_STATS = "section_stats_json"
        private const val KEY_REM_MORNING = "rem_morning"
        private const val KEY_REM_EVENING = "rem_evening"
        private const val KEY_REM_QUIET = "rem_quiet"
        private const val KEY_REM_M_HOUR = "rem_m_hour"
        private const val KEY_REM_E_HOUR = "rem_e_hour"
    }
}
