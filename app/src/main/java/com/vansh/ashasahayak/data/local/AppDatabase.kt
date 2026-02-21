package com.vansh.ashasahayak.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.vansh.ashasahayak.data.local.entities.*

@Database(
    entities = [
        UserEntity::class,
        ASHAWorkerEntity::class,
        VisitRecordEntity::class,
        AttendanceEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun ashaDao(): AshaDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "asha_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
