package com.shield.app.blocklist

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities=[BlocklistItem::class], version=1, exportSchema=false)
abstract class BlocklistDatabase : RoomDatabase() {
    abstract fun dao(): BlocklistDao
    companion object { @Volatile private var instance: BlocklistDatabase? = null; fun get(c: Context)=instance ?: synchronized(this){instance ?: Room.databaseBuilder(c.applicationContext,BlocklistDatabase::class.java,"blocklist.db").build().also{instance=it}} }
}
