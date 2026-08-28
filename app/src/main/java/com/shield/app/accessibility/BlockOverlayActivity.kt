package com.shield.app.accessibility
import android.app.*
import android.content.*
import android.net.Uri
import android.os.*
import android.widget.*
import com.shield.app.R
import com.shield.app.lock.SettingsRepository
import com.shield.app.quote.DailyQuoteProvider
class BlockOverlayActivity:Activity(){private val h=Handler(Looper.getMainLooper());override fun onCreate(b:Bundle?){super.onCreate(b);setContentView(R.layout.block_overlay);val s=SettingsRepository.get(this).get();val msg=findViewById<TextView>(R.id.overlayMessage);val reason=findViewById<TextView>(R.id.overlayReason);val quote=findViewById<TextView>(R.id.overlayQuote);val count=findViewById<TextView>(R.id.overlayCountdown);val close=findViewById<Button>(R.id.overlayClose);msg.text=s.customMessage;reason.text=intent.getStringExtra("reason")?:getString(R.string.reason_porn);quote.text=if(s.quotes)DailyQuoteProvider.next() else "";var left=s.countdown;close.isEnabled=left==0;count.text=if(left>0)"Please wait ${left}s" else "";val tick=object:Runnable{override fun run(){left--;if(left<=0){count.text="";close.isEnabled=true}else{count.text="Please wait ${left}s";h.postDelayed(this,1000)}}};if(left>0)h.postDelayed(tick,1000);close.setOnClickListener{if(s.redirect.isNotBlank())runCatching{startActivity(Intent(Intent.ACTION_VIEW,Uri.parse(s.redirect)))} else {startActivity(Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_HOME).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))};finish()}}override fun onDestroy(){h.removeCallbacksAndMessages(null);super.onDestroy()}}
