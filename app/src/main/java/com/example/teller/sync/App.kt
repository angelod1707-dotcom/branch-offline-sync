package com.example.teller.sync

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("branch-offline-sync", "engine ready=$ok ($message)") }
    }
}
