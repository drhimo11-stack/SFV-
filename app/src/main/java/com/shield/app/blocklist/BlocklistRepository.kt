package com.shield.app.blocklist

import android.content.Context
import kotlinx.coroutines.flow.Flow

class BlocklistRepository(context: Context) {
    private val dao = BlocklistDatabase.get(context).dao()
    val blocks: Flow<List<BlocklistItem>> = dao.blocks()
    val whitelists: Flow<List<BlocklistItem>> = dao.whitelists()
    suspend fun addBlock(p:String)=dao.insert(BlocklistItem(pattern=p.trim(),whitelist=false))
    suspend fun addWhitelist(p:String)=dao.insert(BlocklistItem(pattern=p.trim(),whitelist=true))
    suspend fun remove(i:BlocklistItem)=dao.delete(i)
    suspend fun all()=dao.all()
}
