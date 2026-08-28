package com.shield.app.newapps
import android.content.*
import kotlinx.coroutines.*
import com.shield.app.blocklist.BlocklistManager
class NewAppInstallReceiver:BroadcastReceiver(){override fun onReceive(c:Context,i:Intent){val pkg=i.data?.schemeSpecificPart ?:return;goAsync().let{pending->CoroutineScope(Dispatchers.IO).launch{try{val prefs=c.getSharedPreferences("shield_state",0);if(!prefs.getBoolean("auto_apps",false))return@launch;val excluded=setOf("com.android.phone","com.android.settings","com.android.dialer","com.google.android.dialer","com.android.systemui");if(pkg in excluded)return@launch;BlocklistManager.get(c).repository().addBlock(pkg);BlocklistManager.get(c).refresh()}finally{pending.finish()}}}}}
