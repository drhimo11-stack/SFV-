package com.shield.app.stats
import androidx.room.*
import kotlinx.coroutines.flow.Flow
@Dao interface BlockedAttemptDao { @Insert suspend fun insert(a:BlockedAttempt); @Query("SELECT COUNT(*) FROM blocked_attempts WHERE timestamp >= :since") fun countSince(since:Long):Flow<Int>; @Query("SELECT COUNT(*) FROM blocked_attempts") fun total():Flow<Int>; @Query("SELECT host, COUNT(*) AS count FROM blocked_attempts GROUP BY host ORDER BY count DESC LIMIT 10") fun topHosts():Flow<List<HostCount>> }
data class HostCount(val host:String,val count:Int)
