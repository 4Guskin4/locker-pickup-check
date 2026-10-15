package com.example.locker.verify

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("locker-pickup-check", "engine ready=$ok ($message)") }
    }
}
