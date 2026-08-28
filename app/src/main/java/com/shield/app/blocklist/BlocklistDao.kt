package com.shield.app.blocklist

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao interface BlocklistDao {
    @Query("SELECT * FROM blocklist WHERE whitelist = 0 ORDER BY id DESC") fun blocks(): Flow<List<BlocklistItem>>
    @Query("SELECT * FROM blocklist WHERE whitelist = 1 ORDER BY id DESC") fun whitelists(): Flow<List<BlocklistItem>>
    @Query("SELECT * FROM blocklist") suspend fun all(): List<BlocklistItem>
    @Insert suspend fun insert(item: BlocklistItem)
    @Delete suspend fun delete(item: BlocklistItem)
}
