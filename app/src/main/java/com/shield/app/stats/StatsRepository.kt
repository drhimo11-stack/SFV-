package com.shield.app.stats
import android.content.Context
import kotlinx.coroutines.flow.Flow
import java.util.Calendar
class StatsRepository(c:Context){private val d=StatsDatabase.get(c).dao();private fun start(days:Int):Long{val cal=Calendar.getInstance();cal.set(Calendar.HOUR_OF_DAY,0);cal.set(Calendar.MINUTE,0);cal.set(Calendar.SECOND,0);cal.set(Calendar.MILLISECOND,0);cal.add(Calendar.DAY_OF_YEAR,-(days-1));return cal.timeInMillis};val today:Flow<Int> = d.countSince(start(1));val week:Flow<Int> = d.countSince(start(7));val total:Flow<Int> = d.countSince(0);val top:Flow<List<HostCount>> = d.topHosts();suspend fun record(host:String,reason:String)=d.insert(BlockedAttempt(host=host,reason=reason,timestamp=System.currentTimeMillis()))}
