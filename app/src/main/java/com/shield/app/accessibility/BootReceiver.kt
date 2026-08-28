package com.shield.app.accessibility
import android.content.*
import androidx.core.content.ContextCompat
class BootReceiver:BroadcastReceiver(){override fun onReceive(c:Context,i:Intent){if(c.getSharedPreferences("shield_state",0).getBoolean("was_active",false))ContextCompat.startForegroundService(c,Intent(c,ShieldKeepAliveService::class.java))}}
