package com.shield.app

import android.app.Application
import com.shield.app.blocklist.BlocklistManager
import com.shield.app.lock.SettingsRepository

class ShieldApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        BlocklistManager.get(this)
        SettingsRepository.initialize(this)
    }
}
