package com.vansh.ashasahayak.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "asha_workers")
data class ASHAWorkerEntity(
    @PrimaryKey val id: String, // MongoDB ObjectId
    val name: String,
    val phone: String,
    val village: String,
    val bankDetails: String,
    val status: String, // Active, Inactive
    val createdAt: Long = System.currentTimeMillis(),
    val syncStatus: SyncStatus = SyncStatus.SYNCED
)
