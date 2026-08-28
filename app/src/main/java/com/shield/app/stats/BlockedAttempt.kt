package com.shield.app.stats
import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity(tableName="blocked_attempts") data class BlockedAttempt(@PrimaryKey(autoGenerate=true) val id:Long=0,val host:String,val reason:String,val timestamp:Long)
