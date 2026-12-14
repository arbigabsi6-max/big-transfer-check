package com.example.wallet.stepup

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("big-transfer-check", "engine ready=$ok ($message)") }
    }
}
