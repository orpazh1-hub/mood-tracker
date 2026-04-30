package com.ogen.moodtracker

import android.app.Application
import com.google.android.gms.ads.MobileAds

class MoodApp : Application() {
    override fun onCreate() {
        super.onCreate()
        MobileAds.initialize(this) {}
    }
}
