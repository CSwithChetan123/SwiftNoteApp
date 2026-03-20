package com.swiftnote.app.reminder

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresPermission
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.swiftnote.app.MainActivity
import com.swiftnote.app.R

class ReminderReceiver: BroadcastReceiver() {
    val channelId = "reminder_channel"
    val notificationId = 1

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    override fun onReceive(p0: Context?, p1: Intent?) {
        Log.d("REMINDER", "Receiver triggered!")
        val context = p0 ?: return

        val noteTitle = p1?.getStringExtra("noteTitle") ?: ""
        val noteContent = p1?.getStringExtra("noteContent") ?: ""

        createNotificationChannel(context)
        showNoteReminder(context, noteTitle, noteContent)

    }


        fun createNotificationChannel(context: Context) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val channel = NotificationChannel(
                    channelId,
                    "Reminder Channel",
                    NotificationManager.IMPORTANCE_DEFAULT
                )

                val notificationManager = context.getSystemService(NotificationManager::class.java)
                notificationManager.createNotificationChannel(channel)
            }
        }

        @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
        fun showNoteReminder(context: Context, noteTitle: String, noteContent: String) {
            val intent = Intent(context, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            }

            val pendingIntent = PendingIntent.getActivity(
                context,
                0,
                intent,
                PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
            )

            val notification = NotificationCompat.Builder(context, channelId)
                .setSmallIcon(R.drawable.outline_circle_notifications_24)
                .setContentTitle(noteTitle)
                .setContentText(noteContent)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setContentIntent(pendingIntent)
                .setAutoCancel(true)
                .build()


            if (ActivityCompat.checkSelfPermission(
                    context,
                    Manifest.permission.POST_NOTIFICATIONS
                ) == PackageManager.PERMISSION_GRANTED
            ) {
                NotificationManagerCompat.from(context).notify(notificationId, notification)

            }

        }
}