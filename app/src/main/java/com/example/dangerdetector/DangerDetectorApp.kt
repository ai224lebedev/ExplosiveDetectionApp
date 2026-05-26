package com.example.dangerdetector

import android.app.Application

class DangerDetectorApp : Application() {
    lateinit var appContainer: AppContainer
    override fun onCreate() { super.onCreate(); appContainer = AppContainer(this) }
}
