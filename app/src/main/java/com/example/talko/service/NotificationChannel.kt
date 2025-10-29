package com.example.talko.service

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build

fun  createFirebaseNotificationChannel(context: Context) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O){
        val channel = NotificationChannel(
            "Fire_base",
            "Firebase Project",
            NotificationManager.IMPORTANCE_DEFAULT
        ).apply {
            description = "Used for general notification"
        }

        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        manager.createNotificationChannel(channel)
    }
}