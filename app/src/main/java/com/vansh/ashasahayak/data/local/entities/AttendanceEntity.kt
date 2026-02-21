package com.vansh.ashasahayak.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "attendance")
data class AttendanceEntity(
    @PrimaryKey(autoGenerate = true) val localId: Long = 0,
    val userId: String,
    val loginTime: Long,
    val logoutTime: Long? = null,
    val latitude: Double,
    val longitude: Double,
    val syncStatus: SyncStatus = SyncStatus.PENDING
)
