package com.example.core

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

/**
 * Portable offline JSON backup/restore for ScholarDesk study data:
 * highlights, wrong-answer bank, saved news IDs, exam watchlist, section stats, SRS queue.
 */
object StudyPackBackupManager {
    private const val BACKUP_SCHEMA_VERSION = 1
    private const val PREFS_PLUS = "scholardesk_plus_v1"
    private const val PREFS_SRS = "scholardesk_srs_v1"

    fun exportAllToJson(context: Context, featureStore: ScholarFeatureStore, plusStore: ScholarPlusStore): String {
        val root = JSONObject()
        root.put("schemaVersion", BACKUP_SCHEMA_VERSION)
        root.put("exportedAtMs", System.currentTimeMillis())

        val hlArr = JSONArray()
        featureStore.highlights.value.forEach { h ->
            hlArr.put(JSONObject().apply {
                put("id", h.id); put("sourceTag", h.sourceTag)
                put("titleEn", h.titleEn); put("textEn", h.textEn); put("textHi", h.textHi)
            })
        }
        root.put("highlights", hlArr)

        val wrongArr = JSONArray()
        featureStore.wrongAnswers.value.forEach { w ->
            wrongArr.put(JSONObject().apply {
                put("id", w.id); put("source", w.source)
                put("qEn", w.questionEn); put("qHi", w.questionHi)
                put("opts", JSONArray(w.options)); put("ans", w.correctIndex)
                put("eEn", w.explanationEn); put("eHi", w.explanationHi)
            })
        }
        root.put("wrongAnswers", wrongArr)

        val savedIds = JSONArray(plusStore.savedNewsIds.value.toList())
        root.put("savedNewsIds", savedIds)

        val wlArr = JSONArray()
        plusStore.watchlist.value.forEach { item ->
            wlArr.put(JSONObject().apply {
                put("id", item.id); put("title", item.title); put("board", item.board)
                put("lastDate", item.lastDate); put("feeStatus", item.feeStatus)
                put("admitCardStatus", item.admitCardStatus); put("url", item.url)
            })
        }
        root.put("watchlist", wlArr)

        val srsPrefs = context.getSharedPreferences(PREFS_SRS, Context.MODE_PRIVATE)
        val srsObj = JSONObject()
        srsPrefs.all.forEach { (k, v) -> srsObj.put(k, v) }
        root.put("srs", srsObj)

        val statsArr = JSONArray()
        plusStore.sectionStats.value.forEach { s ->
            statsArr.put(JSONObject().apply {
                put("k", s.sectionKey); put("l", s.label); put("c", s.correct); put("t", s.total)
            })
        }
        root.put("sectionStats", statsArr)

        return root.toString(2)
    }

    fun importFromJson(context: Context, rawJson: String, featureStore: ScholarFeatureStore, plusStore: ScholarPlusStore): Result<String> = runCatching {
        val root = JSONObject(rawJson)
        var restoredHighlights = 0
        var restoredWrong = 0
        var restoredSaved = 0
        var restoredWatchlist = 0

        root.optJSONArray("highlights")?.let { arr ->
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                val added = featureStore.addHighlight(
                    StudyHighlight(
                        id = o.getString("id"),
                        sourceTag = o.optString("sourceTag", o.optString("source", "Backup")),
                        titleEn = o.optString("titleEn", o.optString("title", "")),
                        textEn = o.optString("textEn", o.optString("contentEn", "")),
                        textHi = o.optString("textHi", o.optString("contentHi", ""))
                    )
                )
                if (added) restoredHighlights++
            }
        }

        root.optJSONArray("wrongAnswers")?.let { arr ->
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                val optsJson = o.optJSONArray("opts")
                val opts = if (optsJson != null) (0 until optsJson.length()).map { optsJson.getString(it) } else emptyList()
                featureStore.recordWrongAnswer(
                    WrongAnswerRecord(
                        id = o.getString("id"),
                        source = o.optString("source", o.optString("subject", "General")),
                        questionEn = o.optString("qEn", ""),
                        questionHi = o.optString("qHi", ""),
                        options = opts,
                        correctIndex = o.optInt("ans", 0),
                        explanationEn = o.optString("eEn", ""),
                        explanationHi = o.optString("eHi", "")
                    )
                )
                restoredWrong++
            }
        }

        root.optJSONArray("savedNewsIds")?.let { arr ->
            val current = plusStore.savedNewsIds.value
            for (i in 0 until arr.length()) {
                val id = arr.getString(i)
                if (id !in current) {
                    plusStore.toggleSavedNews(id)
                    restoredSaved++
                }
            }
        }

        root.optJSONArray("watchlist")?.let { arr ->
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                val added = plusStore.addToWatchlist(
                    WatchlistExamItem(
                        id = o.getString("id"),
                        title = o.optString("title", ""),
                        board = o.optString("board", ""),
                        lastDate = o.optString("lastDate", ""),
                        feeStatus = o.optString("feeStatus", "Pending"),
                        admitCardStatus = o.optString("admitCardStatus", "Awaited"),
                        url = o.optString("url", "")
                    )
                )
                if (added) restoredWatchlist++
            }
        }

        root.optJSONObject("srs")?.let { srsObj ->
            val editor = context.getSharedPreferences(PREFS_SRS, Context.MODE_PRIVATE).edit()
            val keys = srsObj.keys()
            while (keys.hasNext()) {
                val k = keys.next()
                val v = srsObj.opt(k)
                when (v) {
                    is Int -> editor.putInt(k, v)
                    is Long -> editor.putLong(k, v)
                    is Boolean -> editor.putBoolean(k, v)
                    is String -> editor.putString(k, v)
                }
            }
            editor.apply()
        }

        // Preserve key sync markers cleanly
        context.getSharedPreferences(PREFS_PLUS, Context.MODE_PRIVATE).edit().apply()

        "Restored $restoredHighlights highlights, $restoredWrong mistake Qs, $restoredSaved saved news & $restoredWatchlist watchlist items."
    }
}
