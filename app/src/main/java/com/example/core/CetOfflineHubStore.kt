package com.example.core

import android.content.Context
import com.example.data.ContentDeduplicator
import com.example.data.model.ExamFactTopic
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class Sm2QueueItem(
    val id: String,
    val titleEn: String,
    val titleHi: String,
    val answerEn: String,
    val answerHi: String,
    val sourceTag: String,
    val intervalDays: Int = 1,
    val nextDueMillis: Long = System.currentTimeMillis(),
    val reviews: Int = 0
)

data class CetGoalsState(
    val dailyQaGoal: Int = 50,
    val todayQaDone: Int = 0,
    val todayDateKey: String = todayKey(),
    val lastMockScorePct: Int = 0,
    val lastMockSummary: String = "",
    val bestSpeedScore: Int = 0,
    val bestTypingWpm: Int = 0,
    val targetExamName: String = "RSSB CET",
    val targetExamDateMillis: Long = 0L
) {
    companion object {
        fun todayKey(): String = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
    }
}

data class TrickyNote(
    val id: String,
    val tag: String,
    val text: String,
    val createdAt: Long = System.currentTimeMillis()
)

data class CategoryStat(
    val correct: Int = 0,
    val attempted: Int = 0
) {
    val accuracyPct: Int get() = if (attempted > 0) (correct * 100) / attempted else 0
}

class CetOfflineHubStore(private val context: Context) {
    private val prefs = context.getSharedPreferences("cet_offline_hub_store", Context.MODE_PRIVATE)

    private val _queue = MutableStateFlow(loadQueue())
    val queue: StateFlow<List<Sm2QueueItem>> = _queue.asStateFlow()

    private val _goals = MutableStateFlow(loadGoals())
    val goals: StateFlow<CetGoalsState> = _goals.asStateFlow()

    private val _savedTopics = MutableStateFlow(loadSavedTopics())
    val savedTopics: StateFlow<List<ExamFactTopic>> = _savedTopics.asStateFlow()

    private val _heatmap = MutableStateFlow(loadHeatmap())
    val heatmap: StateFlow<Map<String, Int>> = _heatmap.asStateFlow()

    private val _categoryStats = MutableStateFlow(loadCategoryStats())
    val categoryStats: StateFlow<Map<String, CategoryStat>> = _categoryStats.asStateFlow()

    private val _trickyNotes = MutableStateFlow(loadTrickyNotes())
    val trickyNotes: StateFlow<List<TrickyNote>> = _trickyNotes.asStateFlow()

    private val _bookHighlights = MutableStateFlow(loadBookHighlights())
    val bookHighlights: StateFlow<Map<String, List<String>>> = _bookHighlights.asStateFlow()

    private val _plannerDone = MutableStateFlow(loadPlannerDone())
    val plannerDone: StateFlow<Set<String>> = _plannerDone.asStateFlow()

    fun addOrBumpMistake(
        id: String,
        titleEn: String,
        titleHi: String,
        answerEn: String,
        answerHi: String,
        sourceTag: String
    ) {
        val current = _queue.value.toMutableList()
        val existingIdx = current.indexOfFirst { it.id == id }
        val item = Sm2QueueItem(
            id = id,
            titleEn = titleEn,
            titleHi = titleHi,
            answerEn = answerEn,
            answerHi = answerHi,
            sourceTag = sourceTag,
            intervalDays = 1,
            nextDueMillis = System.currentTimeMillis(),
            reviews = if (existingIdx >= 0) current[existingIdx].reviews else 0
        )
        if (existingIdx >= 0) current[existingIdx] = item else current.add(0, item)
        saveQueue(current.take(250))
        ScholarDeskWidgetProvider.refreshAllWidgets(context)
    }

    fun reviewItem(id: String, remembered: Boolean) {
        val nextList = _queue.value.map { item ->
            if (item.id != id) item
            else {
                val nextInterval = if (!remembered) 1 else when (item.intervalDays) {
                    1 -> 3
                    3 -> 7
                    7 -> 21
                    else -> 21
                }
                item.copy(
                    intervalDays = nextInterval,
                    nextDueMillis = System.currentTimeMillis() + nextInterval * 86_400_000L,
                    reviews = item.reviews + 1
                )
            }
        }
        saveQueue(nextList)
        ScholarDeskWidgetProvider.refreshAllWidgets(context)
    }

    fun removeFromQueue(id: String) {
        saveQueue(_queue.value.filterNot { it.id == id })
        ScholarDeskWidgetProvider.refreshAllWidgets(context)
    }

    fun setDailyGoal(goal: Int) {
        saveGoals(_goals.value.copy(dailyQaGoal = goal.coerceIn(10, 300)))
    }

    fun setTargetExam(name: String, dateMillis: Long) {
        val g = _goals.value.copy(targetExamName = name.trim().ifBlank { "RSSB CET" }, targetExamDateMillis = dateMillis)
        saveGoals(g)
        ScholarDeskWidgetProvider.updateWidgetExamCountdown(context, g.targetExamName, g.targetExamDateMillis)
    }

    fun recordQaSolved(delta: Int = 1, categoryId: String? = null, isCorrect: Boolean? = null) {
        val today = CetGoalsState.todayKey()
        val cur = _goals.value
        val base = if (cur.todayDateKey == today) cur.todayQaDone else 0
        saveGoals(cur.copy(todayDateKey = today, todayQaDone = base + delta))

        val hm = _heatmap.value.toMutableMap()
        hm[today] = (hm[today] ?: 0) + delta
        saveHeatmap(hm)

        if (categoryId != null && isCorrect != null) {
            val stats = _categoryStats.value.toMutableMap()
            val prev = stats[categoryId] ?: CategoryStat()
            stats[categoryId] = CategoryStat(
                correct = prev.correct + if (isCorrect) 1 else 0,
                attempted = prev.attempted + 1
            )
            saveCategoryStats(stats)
        }
        ScholarDeskWidgetProvider.refreshAllWidgets(context)
    }

    fun recordMockScore(scorePct: Int, summary: String) {
        saveGoals(_goals.value.copy(lastMockScorePct = scorePct.coerceIn(0, 100), lastMockSummary = summary))
    }

    fun recordSpeedBest(score: Int) {
        if (score > _goals.value.bestSpeedScore) saveGoals(_goals.value.copy(bestSpeedScore = score))
    }

    fun recordTypingBest(wpm: Int) {
        if (wpm > _goals.value.bestTypingWpm) saveGoals(_goals.value.copy(bestTypingWpm = wpm))
    }

    fun addTrickyNote(tag: String, text: String) {
        val clean = text.trim()
        if (clean.isBlank()) return
        val note = TrickyNote(id = "tn_${System.currentTimeMillis()}", tag = tag.ifBlank { "Trick" }, text = clean)
        saveTrickyNotes((listOf(note) + _trickyNotes.value).take(200))
    }

    fun deleteTrickyNote(id: String) {
        saveTrickyNotes(_trickyNotes.value.filterNot { it.id == id })
    }

    fun addBookHighlight(bookId: String, snippet: String) {
        val clean = snippet.trim()
        if (clean.isBlank()) return
        val map = _bookHighlights.value.toMutableMap()
        val list = (map[bookId] ?: emptyList()).toMutableList()
        if (clean !in list) list.add(0, clean.take(400))
        map[bookId] = list.take(80)
        saveBookHighlights(map)
    }

    fun removeBookHighlight(bookId: String, snippet: String) {
        val map = _bookHighlights.value.toMutableMap()
        map[bookId] = (map[bookId] ?: emptyList()).filterNot { it == snippet }
        saveBookHighlights(map)
    }

    fun getBookScrollPos(bookId: String): Int = prefs.getInt("book_scroll_$bookId", 0)

    fun saveBookScrollPos(bookId: String, scrollY: Int) {
        prefs.edit().putInt("book_scroll_$bookId", scrollY.coerceAtLeast(0)).apply()
    }

    fun togglePlannerTask(taskId: String) {
        val next = _plannerDone.value.toMutableSet()
        if (!next.add(taskId)) next.remove(taskId)
        prefs.edit().putStringSet("planner_done_set", next).apply()
        _plannerDone.value = next
    }

    fun mergeAndSaveTopics(incoming: List<ExamFactTopic>, existingCatalog: List<ExamFactTopic>): Pair<Int, Int> {
        val (uniq, dupSkipped) = ContentDeduplicator.deduplicateTopics(incoming, existingCatalog + _savedTopics.value)
        if (uniq.isNotEmpty()) {
            saveTopics((uniq + _savedTopics.value).take(120))
        }
        return uniq.size to dupSkipped
    }

    fun cleanSavedDuplicates(): Int {
        val cur = _savedTopics.value
        val (uniq, removed) = ContentDeduplicator.deduplicateTopics(cur, emptyList())
        if (removed > 0) saveTopics(uniq)
        return removed
    }

    fun exportBackupJson(): String {
        val root = JSONObject()
        root.put("version", 2)
        root.put("exportedAt", System.currentTimeMillis())
        root.put("goals", JSONObject()
            .put("dailyQaGoal", _goals.value.dailyQaGoal)
            .put("todayQaDone", _goals.value.todayQaDone)
            .put("todayDateKey", _goals.value.todayDateKey)
            .put("lastMockScorePct", _goals.value.lastMockScorePct)
            .put("lastMockSummary", _goals.value.lastMockSummary)
            .put("bestSpeedScore", _goals.value.bestSpeedScore)
            .put("bestTypingWpm", _goals.value.bestTypingWpm)
            .put("targetExamName", _goals.value.targetExamName)
            .put("targetExamDateMillis", _goals.value.targetExamDateMillis)
        )
        root.put("queue", prefs.getString("sm2_queue_json", "[]"))
        root.put("heatmap", prefs.getString("heatmap_json", "{}"))
        root.put("catStats", prefs.getString("cat_stats_json", "{}"))
        root.put("trickyNotes", prefs.getString("tricky_notes_json", "[]"))
        root.put("bookHighlights", prefs.getString("book_highlights_json", "{}"))
        root.put("plannerDone", JSONArray(_plannerDone.value.toList()))
        return root.toString(2)
    }

    fun importBackupJson(raw: String): Result<String> = runCatching {
        val root = JSONObject(raw)
        val g = root.optJSONObject("goals")
        if (g != null) {
            saveGoals(CetGoalsState(
                dailyQaGoal = g.optInt("dailyQaGoal", 50),
                todayQaDone = g.optInt("todayQaDone", 0),
                todayDateKey = g.optString("todayDateKey", CetGoalsState.todayKey()),
                lastMockScorePct = g.optInt("lastMockScorePct", 0),
                lastMockSummary = g.optString("lastMockSummary", ""),
                bestSpeedScore = g.optInt("bestSpeedScore", 0),
                bestTypingWpm = g.optInt("bestTypingWpm", 0),
                targetExamName = g.optString("targetExamName", "RSSB CET"),
                targetExamDateMillis = g.optLong("targetExamDateMillis", 0L)
            ))
        }
        val editor = prefs.edit()
        if (root.has("queue")) editor.putString("sm2_queue_json", root.getString("queue"))
        if (root.has("heatmap")) editor.putString("heatmap_json", root.getString("heatmap"))
        if (root.has("catStats")) editor.putString("cat_stats_json", root.getString("catStats"))
        if (root.has("trickyNotes")) editor.putString("tricky_notes_json", root.getString("trickyNotes"))
        if (root.has("bookHighlights")) editor.putString("book_highlights_json", root.getString("bookHighlights"))
        val pArr = root.optJSONArray("plannerDone")
        if (pArr != null) {
            val set = (0 until pArr.length()).mapNotNull { pArr.optString(it).takeIf(String::isNotBlank) }.toSet()
            editor.putStringSet("planner_done_set", set)
            _plannerDone.value = set
        }
        editor.apply()
        _queue.value = loadQueue()
        _heatmap.value = loadHeatmap()
        _categoryStats.value = loadCategoryStats()
        _trickyNotes.value = loadTrickyNotes()
        _bookHighlights.value = loadBookHighlights()
        ScholarDeskWidgetProvider.refreshAllWidgets(context)
        "Restored ${_queue.value.size} SM-2 cards, ${_trickyNotes.value.size} notes & study stats"
    }

    private fun saveQueue(list: List<Sm2QueueItem>) {
        val arr = JSONArray()
        list.forEach {
            arr.put(JSONObject()
                .put("id", it.id)
                .put("titleEn", it.titleEn)
                .put("titleHi", it.titleHi)
                .put("answerEn", it.answerEn)
                .put("answerHi", it.answerHi)
                .put("sourceTag", it.sourceTag)
                .put("intervalDays", it.intervalDays)
                .put("nextDueMillis", it.nextDueMillis)
                .put("reviews", it.reviews))
        }
        prefs.edit().putString("sm2_queue_json", arr.toString()).apply()
        _queue.value = list
    }

    private fun loadQueue(): List<Sm2QueueItem> = runCatching {
        val raw = prefs.getString("sm2_queue_json", null) ?: return emptyList()
        val arr = JSONArray(raw)
        (0 until arr.length()).mapNotNull { i ->
            val o = arr.optJSONObject(i) ?: return@mapNotNull null
            Sm2QueueItem(
                id = o.optString("id"),
                titleEn = o.optString("titleEn"),
                titleHi = o.optString("titleHi"),
                answerEn = o.optString("answerEn"),
                answerHi = o.optString("answerHi"),
                sourceTag = o.optString("sourceTag"),
                intervalDays = o.optInt("intervalDays", 1),
                nextDueMillis = o.optLong("nextDueMillis", System.currentTimeMillis()),
                reviews = o.optInt("reviews", 0)
            )
        }
    }.getOrDefault(emptyList())

    private fun saveGoals(g: CetGoalsState) {
        prefs.edit()
            .putInt("daily_qa_goal", g.dailyQaGoal)
            .putInt("today_qa_done", g.todayQaDone)
            .putString("today_date_key", g.todayDateKey)
            .putInt("last_mock_pct", g.lastMockScorePct)
            .putString("last_mock_summary", g.lastMockSummary)
            .putInt("best_speed_score", g.bestSpeedScore)
            .putInt("best_typing_wpm", g.bestTypingWpm)
            .putString("target_exam_name", g.targetExamName)
            .putLong("target_exam_date_ms", g.targetExamDateMillis)
            .apply()
        _goals.value = g
    }

    private fun loadGoals(): CetGoalsState {
        val today = CetGoalsState.todayKey()
        val savedKey = prefs.getString("today_date_key", today) ?: today
        return CetGoalsState(
            dailyQaGoal = prefs.getInt("daily_qa_goal", 50),
            todayQaDone = if (savedKey == today) prefs.getInt("today_qa_done", 0) else 0,
            todayDateKey = today,
            lastMockScorePct = prefs.getInt("last_mock_pct", 0),
            lastMockSummary = prefs.getString("last_mock_summary", "").orEmpty(),
            bestSpeedScore = prefs.getInt("best_speed_score", 0),
            bestTypingWpm = prefs.getInt("best_typing_wpm", 0),
            targetExamName = prefs.getString("target_exam_name", "RSSB CET").orEmpty(),
            targetExamDateMillis = prefs.getLong("target_exam_date_ms", 0L)
        )
    }

    private fun saveHeatmap(map: Map<String, Int>) {
        val obj = JSONObject()
        map.entries.toList().takeLast(120).forEach { (k, v) -> obj.put(k, v) }
        prefs.edit().putString("heatmap_json", obj.toString()).apply()
        _heatmap.value = map
    }

    private fun loadHeatmap(): Map<String, Int> = runCatching {
        val raw = prefs.getString("heatmap_json", null) ?: return emptyMap()
        val obj = JSONObject(raw)
        obj.keys().asSequence().associateWith { obj.optInt(it, 0) }
    }.getOrDefault(emptyMap())

    private fun saveCategoryStats(map: Map<String, CategoryStat>) {
        val obj = JSONObject()
        map.forEach { (k, v) -> obj.put(k, JSONObject().put("c", v.correct).put("a", v.attempted)) }
        prefs.edit().putString("cat_stats_json", obj.toString()).apply()
        _categoryStats.value = map
    }

    private fun loadCategoryStats(): Map<String, CategoryStat> = runCatching {
        val raw = prefs.getString("cat_stats_json", null) ?: return emptyMap()
        val obj = JSONObject(raw)
        obj.keys().asSequence().associateWith { k ->
            val o = obj.optJSONObject(k)
            CategoryStat(o?.optInt("c", 0) ?: 0, o?.optInt("a", 0) ?: 0)
        }
    }.getOrDefault(emptyMap())

    private fun saveTrickyNotes(list: List<TrickyNote>) {
        val arr = JSONArray()
        list.forEach { arr.put(JSONObject().put("id", it.id).put("tag", it.tag).put("text", it.text).put("createdAt", it.createdAt)) }
        prefs.edit().putString("tricky_notes_json", arr.toString()).apply()
        _trickyNotes.value = list
    }

    private fun loadTrickyNotes(): List<TrickyNote> = runCatching {
        val raw = prefs.getString("tricky_notes_json", null) ?: return emptyList()
        val arr = JSONArray(raw)
        (0 until arr.length()).mapNotNull { i ->
            val o = arr.optJSONObject(i) ?: return@mapNotNull null
            TrickyNote(o.optString("id"), o.optString("tag"), o.optString("text"), o.optLong("createdAt"))
        }
    }.getOrDefault(emptyList())

    private fun saveBookHighlights(map: Map<String, List<String>>) {
        val obj = JSONObject()
        map.forEach { (k, list) ->
            val arr = JSONArray()
            list.forEach { arr.put(it) }
            obj.put(k, arr)
        }
        prefs.edit().putString("book_highlights_json", obj.toString()).apply()
        _bookHighlights.value = map
    }

    private fun loadBookHighlights(): Map<String, List<String>> = runCatching {
        val raw = prefs.getString("book_highlights_json", null) ?: return emptyMap()
        val obj = JSONObject(raw)
        obj.keys().asSequence().associateWith { k ->
            val arr = obj.optJSONArray(k) ?: JSONArray()
            (0 until arr.length()).mapNotNull { arr.optString(it).takeIf(String::isNotBlank) }
        }
    }.getOrDefault(emptyMap())

    private fun loadPlannerDone(): Set<String> =
        prefs.getStringSet("planner_done_set", emptySet())?.toSet() ?: emptySet()

    private fun saveTopics(list: List<ExamFactTopic>) {
        val arr = JSONArray()
        list.forEach { t ->
            val factsArr = JSONArray().apply { t.facts.forEach { put(it) } }
            val tagsArr = JSONArray().apply { t.examTags.forEach { put(it) } }
            arr.put(JSONObject().put("id", t.id).put("subject", t.subject).put("topic", t.topic).put("level", t.level).put("tags", tagsArr).put("facts", factsArr))
        }
        prefs.edit().putString("saved_fetched_topics_json", arr.toString()).apply()
        _savedTopics.value = list
    }

    private fun loadSavedTopics(): List<ExamFactTopic> = runCatching {
        val raw = prefs.getString("saved_fetched_topics_json", null) ?: return emptyList()
        val arr = JSONArray(raw)
        (0 until arr.length()).mapNotNull { i ->
            val o = arr.optJSONObject(i) ?: return@mapNotNull null
            val fArr = o.optJSONArray("facts") ?: JSONArray()
            val tArr = o.optJSONArray("tags") ?: JSONArray()
            ExamFactTopic(
                id = o.optString("id"),
                subject = o.optString("subject", "Static GK"),
                topic = o.optString("topic"),
                level = o.optString("level", "Both"),
                examTags = (0 until tArr.length()).mapNotNull { tArr.optString(it).takeIf(String::isNotBlank) },
                facts = (0 until fArr.length()).mapNotNull { fArr.optString(it).takeIf(String::isNotBlank) }
            )
        }
    }.getOrDefault(emptyList())
}
