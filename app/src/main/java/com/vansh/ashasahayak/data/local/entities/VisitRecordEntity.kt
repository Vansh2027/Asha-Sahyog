package com.vansh.ashasahayak.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "visit_records")
data class VisitRecordEntity(
    @PrimaryKey(autoGenerate = true) val localId: Long = 0,
    val remoteId: String? = null,
    val ashaId: String,
    val visitDate: Long,
    val remarks: String,
    val indicatorsJson: String, // Store JSON string for flexibility
    val latitude: Double,
    val longitude: Double,
    val createdAt: Long = System.currentTimeMillis(),
    val syncStatus: SyncStatus = SyncStatus.PENDING
)
