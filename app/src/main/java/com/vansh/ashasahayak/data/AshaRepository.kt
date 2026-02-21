package com.vansh.ashasahayak.data

import com.vansh.ashasahayak.data.local.AshaDao
import com.vansh.ashasahayak.data.local.entities.*
import kotlinx.coroutines.flow.Flow

class AshaRepository(private val ashaDao: AshaDao) {

    val user: Flow<UserEntity?> = ashaDao.getUser()
    val allWorkers: Flow<List<ASHAWorkerEntity>> = ashaDao.getAllWorkers()
    val allVisits: Flow<List<VisitRecordEntity>> = ashaDao.getAllVisits()

    suspend fun saveUser(user: UserEntity) {
        ashaDao.insertUser(user)
    }

    suspend fun saveWorker(worker: ASHAWorkerEntity) {
        ashaDao.insertWorkers(listOf(worker))
    }

    suspend fun saveVisit(visit: VisitRecordEntity) {
        ashaDao.insertVisit(visit)
    }

    suspend fun markAttendance(attendance: AttendanceEntity) {
        ashaDao.insertAttendance(attendance)
    }

    suspend fun getUnsyncedVisits(): List<VisitRecordEntity> {
        return ashaDao.getUnsyncedVisits()
    }

    suspend fun getUnsyncedAttendance(): List<AttendanceEntity> {
        return ashaDao.getUnsyncedAttendance()
    }
}
