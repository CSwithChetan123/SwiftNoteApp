package com.swiftnote.app.reminder

import android.Manifest
import android.annotation.SuppressLint
import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresPermission

@SuppressLint("ScheduleExactAlarm")
@RequiresPermission(Manifest.permission.SCHEDULE_EXACT_ALARM)
fun scheduleReminder(context: Context, reminderTime: Long, noteTitle: String, noteContent: String) {
    val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

    // Check permission on Android 12+
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        if (!alarmManager.canScheduleExactAlarms()) {
            Log.d("REMINDER", "Cannot schedule exact alarms!")
            return // silently skip if permission not granted
        }
    }

    val intent = Intent(context, ReminderReceiver::class.java).apply {
        putExtra("noteTitle", noteTitle)
        putExtra("noteContent", noteContent)
    }

    val pendingIntent = PendingIntent.getBroadcast(
        context,
        noteTitle.hashCode(),
        intent,
        PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
    )

    alarmManager.setExactAndAllowWhileIdle(
        AlarmManager.RTC_WAKEUP,
        reminderTime,
        pendingIntent
    )
}