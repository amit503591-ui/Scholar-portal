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

class ExamReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val title = intent.getStringExtra("exam_title") ?: "Upcoming Exam Milestone"
        val message = intent.getStringExtra("exam_message") ?: "Check your Exam Calendar in ScholarDesk."
        val notifId = intent.getIntExtra("notif_id", title.hashCode())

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

        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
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
}
