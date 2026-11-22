package com.electrohub.fixly.core.notifications

import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

class FixlyFirebaseMessagingService : FirebaseMessagingService() {

    override fun onNewToken(token: String) {
        super.onNewToken(token)
    }

    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        super.onMessageReceived(remoteMessage)

        val title = remoteMessage.notification?.title ?: remoteMessage.data["title"] ?: "Fixly Notification"
        val body = remoteMessage.notification?.body ?: remoteMessage.data["message"] ?: "You have a new update."
        val type = remoteMessage.data["type"]

        val channelId = when (type) {
            "Message" -> FixlyNotificationHelper.CHANNEL_MESSAGES
            "Reminder" -> FixlyNotificationHelper.CHANNEL_REMINDERS
            else -> FixlyNotificationHelper.CHANNEL_BOOKING_UPDATES
        }

        val targetScreen = remoteMessage.data["target_screen"]
        val providerId = remoteMessage.data["provider_id"]

        FixlyNotificationHelper.showSystemNotification(
            context = applicationContext,
            channelId = channelId,
            title = title,
            message = body,
            targetScreen = targetScreen,
            providerId = providerId
        )
    }
}
