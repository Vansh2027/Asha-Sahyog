package com.vansh.ashasahayak.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val id: String, // MongoDB ObjectId as String
    val name: String,
    val facilityName: String,
    val mappedAshasCount: Int = 0,
    val villagesCount: Int = 0,
    val totalPopulation: Int = 0,
    val createdAt: Long = System.currentTimeMillis()
)
