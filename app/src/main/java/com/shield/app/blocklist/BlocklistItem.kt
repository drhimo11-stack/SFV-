package com.shield.app.blocklist

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "blocklist")
data class BlocklistItem(@PrimaryKey(autoGenerate = true) val id: Long = 0, val pattern: String, val whitelist: Boolean = false)
