package com.group125.personalizedstudyoptimizer.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [StudySession::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun studyDao(): StudyDao
}