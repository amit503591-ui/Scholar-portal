package com.example.core

import android.app.AlarmManager
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import com.example.MainActivity
import com.example.R

const val EXAM_CHANNEL_ID = "scholardesk_exam_reminders"

const val ACTION_FLASHCARD_SHOW = "com.example.ACTION_FLASHCARD_SHOW"
const val ACTION_FLASHCARD_GOT_IT = "com.example.ACTION_FLASHCARD_GOT_IT"
const val ACTION_FLASHCARD_FORGOT = "com.example.ACTION_FLASHCARD_FORGOT"

class ExamReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        val action = intent.action
        val cardId = intent.getStringExtra("card_id")
        val notifId = intent.getIntExtra("notif_id", (cardId ?: "exam").hashCode())

        if (action == ACTION_FLASHCARD_GOT_IT || action == ACTION_FLASHCARD_FORGOT) {
            if (!cardId.isNullOrBlank()) {
                CetOfflineHubStore(context.applicationContext).reviewItem(
                    id = cardId,
                    remembered = action == ACTION_FLASHCARD_GOT_IT
                )
            }
            manager.cancel(notifId)
            return
        }

        if (action == ACTION_FLASHCARD_SHOW) {
            val q = intent.getStringExtra("fc_q").orEmpty()
            val a = intent.getStringExtra("fc_a").orEmpty()
            ReminderScheduler.postFlashcardNotification(
                context = context,
                cardId = cardId.orEmpty(),
                question = q,
                answer = a,
                revealAnswer = true,
                notifId = notifId
            )
            return
        }

        val title = intent.getStringExtra("exam_title") ?: "Upcoming Exam Milestone"
        val message = intent.getStringExtra("exam_message") ?: "Check your Exam Calendar in ScholarDesk."

        ensureChannel(context)
        val openIntent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        val contentPending = PendingIntent.getActivity(
            context,
            notifId,
            openIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(context, EXAM_CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle(title)
            .setContentText(message)
            .setStyle(NotificationCompat.BigTextStyle().bigText(message))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setContentIntent(contentPending)
            .setAutoCancel(true)
            .build()

        manager.notify(notifId, notification)
    }

    companion object {
        fun ensureChannel(context: Context) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
                if (manager.getNotificationChannel(EXAM_CHANNEL_ID) == null) {
                    val channel = NotificationChannel(
                        EXAM_CHANNEL_ID,
                        "Exam Deadlines & Reminders",
                        NotificationManager.IMPORTANCE_HIGH
                    ).apply {
                        description = "Reminders for government exam forms, admit cards, and exam dates."
                    }
                    manager.createNotificationChannel(channel)
                }
            }
        }
    }
}

object ReminderScheduler {
    fun scheduleReminder(
        context: Context,
        eventId: Long,
        examName: String,
        eventType: String,
        eventDateMillis: Long
    ) {
        ExamReminderReceiver.ensureChannel(context)
        val now = System.currentTimeMillis()
        // Remind 1 day before event (or 1 min from now if event is within next 24h but still future)
        val triggerAt = (eventDateMillis - 86_400_000L).let { proposed ->
            when {
                proposed > now -> proposed
                eventDateMillis > now + 60_000L -> now + 60_000L
                else -> return
            }
        }

        val intent = Intent(context, ExamReminderReceiver::class.java).apply {
            putExtra("exam_title", "Tomorrow — $eventType: $examName")
            putExtra("exam_message", "Reminder (1 day before): Your $eventType for $examName is scheduled tomorrow. Open ScholarDesk to review your checklist.")
            putExtra("notif_id", eventId.toInt())
        }
        val pending = PendingIntent.getBroadcast(
            context,
            eventId.toInt(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        try {
            alarmManager.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, triggerAt, pending)
        } catch (_: SecurityException) {
            alarmManager.set(AlarmManager.RTC_WAKEUP, triggerAt, pending)
        }
    }

    fun cancelReminder(context: Context, eventId: Long) {
        val intent = Intent(context, ExamReminderReceiver::class.java)
        val pending = PendingIntent.getBroadcast(
            context,
            eventId.toInt(),
            intent,
            PendingIntent.FLAG_NO_CREATE or PendingIntent.FLAG_IMMUTABLE
        ) ?: return
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        alarmManager.cancel(pending)
    }

    fun postFlashcardNotification(
        context: Context,
        cardId: String,
        question: String,
        answer: String,
        revealAnswer: Boolean = false,
        notifId: Int = cardId.hashCode()
    ) {
        ExamReminderReceiver.ensureChannel(context)
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        val builder = NotificationCompat.Builder(context, EXAM_CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle(if (revealAnswer) "Answer • ScholarDesk Card" else "Quick Flashcard • ScholarDesk")
            .setContentText(if (revealAnswer) answer else question)
            .setStyle(NotificationCompat.BigTextStyle().bigText(if (revealAnswer) "Q: $question\n\nA: $answer" else question))
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)

        if (!revealAnswer) {
            val showIntent = Intent(context, ExamReminderReceiver::class.java).apply {
                action = ACTION_FLASHCARD_SHOW
                putExtra("card_id", cardId)
                putExtra("fc_q", question)
                putExtra("fc_a", answer)
                putExtra("notif_id", notifId)
            }
            val showPi = PendingIntent.getBroadcast(context, notifId + 1, showIntent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
            builder.addAction(0, "Show Answer", showPi)
        } else {
            val gotIntent = Intent(context, ExamReminderReceiver::class.java).apply {
                action = ACTION_FLASHCARD_GOT_IT
                putExtra("card_id", cardId)
                putExtra("notif_id", notifId)
            }
            val forgotIntent = Intent(context, ExamReminderReceiver::class.java).apply {
                action = ACTION_FLASHCARD_FORGOT
                putExtra("card_id", cardId)
                putExtra("notif_id", notifId)
            }
            val gotPi = PendingIntent.getBroadcast(context, notifId + 2, gotIntent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
            val forgotPi = PendingIntent.getBroadcast(context, notifId + 3, forgotIntent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
            builder.addAction(0, "Forgot (1d)", forgotPi)
            builder.addAction(0, "Got It", gotPi)
        }
        try {
            manager.notify(notifId, builder.build())
        } catch (_: SecurityException) {
            // Ignored if POST_NOTIFICATIONS is revoked at runtime
        }
    }

    fun scheduleDailyRoutine(
        context: Context,
        morningEnabled: Boolean,
        eveningEnabled: Boolean,
        morningHour: Int = 7,
        eveningHour: Int = 21
    ) {
        ExamReminderReceiver.ensureChannel(context)
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

        fun configure(reqCode: Int, enabled: Boolean, hour: Int, title: String, message: String) {
            val intent = Intent(context, ExamReminderReceiver::class.java).apply {
                putExtra("exam_title", title)
                putExtra("exam_message", message)
                putExtra("notif_id", reqCode)
            }
            val pi = PendingIntent.getBroadcast(
                context, reqCode, intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            alarmManager.cancel(pi)
            if (enabled) {
                val cal = java.util.Calendar.getInstance().apply {
                    set(java.util.Calendar.HOUR_OF_DAY, hour)
                    set(java.util.Calendar.MINUTE, 0)
                    set(java.util.Calendar.SECOND, 0)
                    if (timeInMillis <= System.currentTimeMillis()) {
                        add(java.util.Calendar.DAY_OF_YEAR, 1)
                    }
                }
                alarmManager.setInexactRepeating(
                    AlarmManager.RTC_WAKEUP,
                    cal.timeInMillis,
                    AlarmManager.INTERVAL_DAY,
                    pi
                )
            }
        }

        configure(
            reqCode = 9101,
            enabled = morningEnabled,
            hour = morningHour,
            title = "Morning Brief • ScholarDesk",
            message = "Check today's Daily News (Awards, Schemes, Sports) + 5 bilingual Vocab words."
        )
        configure(
            reqCode = 9102,
            enabled = eveningEnabled,
            hour = eveningHour,
            title = "Nightly Recap • ScholarDesk",
            message = "Keep your streak alive! Retry your saved Wrong Answers before sleep."
        )
    }
}

