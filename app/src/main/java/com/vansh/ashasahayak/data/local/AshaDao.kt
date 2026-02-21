package com.vansh.ashasahayak.data.local

import androidx.room.*
import com.vansh.ashasahayak.data.local.entities.*
import kotlinx.coroutines.flow.Flow

@Dao
interface AshaDao {
    // User Operations
    @Query("SELECT * FROM users LIMIT 1")
    fun getUser(): Flow<UserEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity)

    // ASHA Worker Operations
    @Query("SELECT * FROM asha_workers")
    fun getAllWorkers(): Flow<List<ASHAWorkerEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWorkers(workers: List<ASHAWorkerEntity>)

    // Visit Record Operations
    @Query("SELECT * FROM visit_records ORDER BY visitDate DESC")
    fun getAllVisits(): Flow<List<VisitRecordEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVisit(visit: VisitRecordEntity)

    @Query("SELECT * FROM visit_records WHERE syncStatus = 'PENDING'")
    suspend fun getUnsyncedVisits(): List<VisitRecordEntity>

    // Attendance Operations
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAttendance(attendance: AttendanceEntity)

    @Query("SELECT * FROM attendance WHERE syncStatus = 'PENDING'")
    suspend fun getUnsyncedAttendance(): List<AttendanceEntity>
}
