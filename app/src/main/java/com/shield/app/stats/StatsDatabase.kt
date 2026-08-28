package com.shield.app.stats
import android.content.Context
import androidx.room.*
@Database(entities=[BlockedAttempt::class],version=1,exportSchema=false) abstract class StatsDatabase:RoomDatabase(){abstract fun dao():BlockedAttemptDao;companion object{@Volatile private var i:StatsDatabase?=null;fun get(c:Context)=i?:synchronized(this){i?:Room.databaseBuilder(c.applicationContext,StatsDatabase::class.java,"stats.db").build().also{i=it}}}}
