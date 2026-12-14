package com.example.trial.gate

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("site-visit-scan", "engine ready=$ok ($message)") }
    }
}
