package com.example.core

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import com.example.MainActivity
import com.example.R
import com.example.data.ExamFactsCatalog
import java.util.Calendar
import java.util.concurrent.TimeUnit

class ScholarDeskWidgetProvider : AppWidgetProvider() {

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        appWidgetIds.forEach { appWidgetId ->
            updateSingleWidget(context, appWidgetManager, appWidgetId)
        }
    }

    companion object {
        private const val PREFS = "scholardesk_widget_prefs"
        private const val KEY_EXAM_NAME = "next_exam_name"
        private const val KEY_EXAM_DATE = "next_exam_date_millis"

        fun updateWidgetExamCountdown(context: Context, examName: String, dateMillis: Long) {
            context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
                .putString(KEY_EXAM_NAME, examName)
                .putLong(KEY_EXAM_DATE, dateMillis)
                .apply()
            refreshAllWidgets(context)
        }

        fun refreshAllWidgets(context: Context) {
            runCatching {
                val manager = AppWidgetManager.getInstance(context)
                val component = ComponentName(context, ScholarDeskWidgetProvider::class.java)
                val ids = manager.getAppWidgetIds(component)
                ids.forEach { id -> updateSingleWidget(context, manager, id) }
            }
        }

        private fun updateSingleWidget(
            context: Context,
            manager: AppWidgetManager,
            widgetId: Int
        ) {
            val views = RemoteViews(context.packageName, R.layout.widget_scholar_desk)
            val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            val nextExam = prefs.getString(KEY_EXAM_NAME, null).orEmpty()
            val nextDate = prefs.getLong(KEY_EXAM_DATE, 0L)

            val countdownText = if (nextExam.isNotBlank() && nextDate > 0L) {
                val diffMs = nextDate - System.currentTimeMillis()
                val days = TimeUnit.MILLISECONDS.toDays(diffMs)
                when {
                    days > 0 -> "${nextExam.take(14)} • ${days}d left"
                    days == 0L -> "${nextExam.take(14)} • Today"
                    else -> "Add Next Exam"
                }
            } else {
                "Exam Tracker"
            }

            val hubPrefs = context.getSharedPreferences("cet_offline_hub_store", Context.MODE_PRIVATE)
            val todayDone = hubPrefs.getInt("today_qa_done", 0)
            val dailyGoal = hubPrefs.getInt("daily_qa_goal", 50)
            val streakDays = hubPrefs.getInt("study_streak_days", 0)
            val toolkitPrefs = context.getSharedPreferences("scholar_student_toolkit", Context.MODE_PRIVATE)
            val toolkitDue = runCatching {
                val arr = org.json.JSONArray(toolkitPrefs.getString("srs_queue_json", "[]") ?: "[]")
                val now = System.currentTimeMillis()
                (0 until arr.length()).count { i ->
                    (arr.optJSONObject(i)?.optLong("dueMillis", now) ?: now) <= now
                }
            }.getOrDefault(0)
            val hubDue = runCatching {
                val arr = org.json.JSONArray(hubPrefs.getString("sm2_queue_json", "[]") ?: "[]")
                val now = System.currentTimeMillis()
                (0 until arr.length()).count { i ->
                    (arr.optJSONObject(i)?.optLong("nextDueMillis", now) ?: now) <= now
                }
            }.getOrDefault(0)
            val dueCount = toolkitDue + hubDue

            val dayOfYear = Calendar.getInstance().get(Calendar.DAY_OF_YEAR)
            val slot = (dayOfYear + (System.currentTimeMillis() / (1000L * 60 * 60 * 4)).toInt()) % 3
            val oneLiners = com.example.data.CurrentAffairsOneLinerCatalog.items
            val vocabCards = com.example.data.BilingualVocabCatalog.cards
            val dailyItems = com.example.data.DailyNewsCatalog.baselineItems()
            val allTopics = ExamFactsCatalog.allTopics
            val topicTitle: String
            val factText: String
            when {
                slot == 0 && vocabCards.isNotEmpty() -> {
                    val v = vocabCards[dayOfYear % vocabCards.size]
                    topicTitle = "Word of the Day • ${streakDays}d streak"
                    factText = "${v.frontEn} (${v.frontHi}) — ${v.meaningEn}"
                }
                slot == 1 && dailyItems.isNotEmpty() -> {
                    val d = dailyItems[dayOfYear % dailyItems.size]
                    topicTitle = "Daily News • ${d.category.labelEn}"
                    factText = "${d.titleEn} — ${d.keyFact}"
                }
                oneLiners.isNotEmpty() -> {
                    val gk = oneLiners[dayOfYear % oneLiners.size]
                    topicTitle = "GK • ${gk.category} • $todayDone/$dailyGoal"
                    factText = "${gk.question} — ${gk.answer}"
                }
                else -> {
                    val topic = allTopics.takeIf { it.isNotEmpty() }?.let { it[dayOfYear % it.size] }
                    topicTitle = "Today $todayDone/$dailyGoal • ${topic?.topic ?: "Daily Study"}"
                    factText = topic?.facts?.takeIf { it.isNotEmpty() }?.let { it[dayOfYear % it.size] }
                        ?: "Open ScholarDesk for today's study target."
                }
            }

            views.setTextViewText(R.id.widget_countdown, "$countdownText • $dueCount due")
            views.setTextViewText(R.id.widget_topic, topicTitle)
            views.setTextViewText(R.id.widget_fact, factText)

            val openIntent = Intent(context, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
            }
            val pendingIntent = PendingIntent.getActivity(
                context,
                0,
                openIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            views.setOnClickPendingIntent(R.id.widget_root, pendingIntent)

            manager.updateAppWidget(widgetId, views)
        }
    }
}
