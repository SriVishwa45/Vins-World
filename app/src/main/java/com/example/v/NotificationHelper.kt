package com.example.v

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat

object NotificationHelper {
    private const val CHANNEL_ID = "order_notifications"
    private const val CHANNEL_NAME = "Order Notifications"
    private const val CHANNEL_DESC = "Notifications about your orders"

    fun createNotificationChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val importance = NotificationManager.IMPORTANCE_DEFAULT
            val channel = NotificationChannel(CHANNEL_ID, CHANNEL_NAME, importance).apply {
                description = CHANNEL_DESC
            }
            val notificationManager: NotificationManager =
                context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }

    fun sendOrderPlacedNotification(context: Context) {
        val builder = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.tick)
            .setContentTitle("Order Placed Successfully!")
            .setContentText("Thank you for shopping at Vins World. Your order is being processed.")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)

        with(NotificationManagerCompat.from(context)) {
            // Check for permission if on API 33+
            // In a real app, you'd handle the permission request in the Activity
            try {
                notify(1, builder.build())
            } catch (e: SecurityException) {
                // Permission not granted
            }
        }
    }
}