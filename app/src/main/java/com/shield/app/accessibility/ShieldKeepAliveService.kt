package com.shield.app.accessibility
import android.app.*
import android.content.*
import android.content.pm.ServiceInfo
import android.os.*
import androidx.core.app.NotificationCompat
import com.shield.app.R
class ShieldKeepAliveService:Service(){override fun onCreate(){super.onCreate();val ch=NotificationChannel("shield_protection","Shield Protection",NotificationManager.IMPORTANCE_LOW);getSystemService(NotificationManager::class.java).createNotificationChannel(ch);val n=NotificationCompat.Builder(this,"shield_protection").setSmallIcon(R.drawable.ic_shield).setContentTitle(getString(R.string.notification_title)).setContentText(getString(R.string.notification_text)).setOngoing(true).build();if(Build.VERSION.SDK_INT>=34)startForeground(10,n,ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE)else startForeground(10,n);getSharedPreferences("shield_state",0).edit().putBoolean("was_active",true).apply()}override fun onStartCommand(i:Intent?,flags:Int,startId:Int)=START_STICKY;override fun onDestroy(){getSharedPreferences("shield_state",0).edit().putBoolean("was_active",false).apply();super.onDestroy()};override fun onBind(i:Intent?)=null}
