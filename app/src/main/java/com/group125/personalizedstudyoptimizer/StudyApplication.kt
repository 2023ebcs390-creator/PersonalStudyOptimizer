package com.group125.personalizedstudyoptimizer

import android.app.Application
import androidx.room.Room
import com.group125.personalizedstudyoptimizer.data.AppDatabase

class StudyApplication : Application() {
    // This creates the database instance lazily (only when needed)
    val database: AppDatabase by lazy {
        Room.databaseBuilder(
            this,
            AppDatabase::class.java,
            "study_optimizer_db"
        )
            // This allows the app to survive if you change the database structure later
            .fallbackToDestructiveMigration()
            .build()
    }
}