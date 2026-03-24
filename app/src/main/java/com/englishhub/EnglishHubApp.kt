package com.englishhub

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

import android.util.Log


@HiltAndroidApp
class EnglishHubApp : Application() {
    override fun onCreate() {
        super.onCreate()
        
        Thread.setDefaultUncaughtExceptionHandler { thread, throwable ->
            Log.e("EnglishHubError", "CRASH DETECTADO en ${thread.name}: ${throwable.message}")
            throwable.printStackTrace()
            // El proceso morirá después de esto, pero el log quedará en Logcat
        }
    }
}
