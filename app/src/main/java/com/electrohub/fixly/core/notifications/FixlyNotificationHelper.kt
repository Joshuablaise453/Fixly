package com.electrohub.fixly.core.notifications

import android.annotation.SuppressLint
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.electrohub.fixly.MainActivity
import com.electrohub.fixly.R

object FixlyNotificationHelper {

    const val CHANNEL_BOOKING_UPDATES = "channel_booking_updates"
    const val CHANNEL_MESSAGES = "channel_messages"
    const val CHANNEL_REMINDERS = "channel_reminders"

    fun createNotificationChannels(context: Context) {
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        val bookingChannel = NotificationChannel(
            CHANNEL_BOOKING_UPDATES,
            "Fixly Booking Updates",
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description = "Notifications for booking status changes, confirmations, and cancellations."
        }

        val messagesChannel = NotificationChannel(
            CHANNEL_MESSAGES,
            "Fixly Messages",
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description = "Real-time chat messages between customers and service providers."
        }

        val remindersChannel = NotificationChannel(
            CHANNEL_REMINDERS,
            "Fixly Appointment Reminders",
            NotificationManager.IMPORTANCE_DEFAULT
        ).apply {
            description = "Reminders for upcoming booked appointments."
        }

        manager.createNotificationChannel(bookingChannel)
        manager.createNotificationChannel(messagesChannel)
        manager.createNotificationChannel(remindersChannel)
    }

    @SuppressLint("MissingPermission")
    fun showSystemNotification(
        context: Context,
        channelId: String,
        title: String,
        message: String,
        targetScreen: String? = null,
        providerId: String? = null
    ) {
        createNotificationChannels(context)

        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
            putExtra("target_screen", targetScreen)
            putExtra("provider_id", providerId)
        }

        val pendingIntent = PendingIntent.getActivity(
            context,
            System.currentTimeMillis().toInt(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val builder = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(R.mipmap.fixly)
            .setContentTitle(title)
            .setContentText(message)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)

        try {
            val manager = NotificationManagerCompat.from(context)
            manager.notify(System.currentTimeMillis().toInt(), builder.build())
        } catch (_: SecurityException) {
            // Permission denied or missing
        }
    }
}
