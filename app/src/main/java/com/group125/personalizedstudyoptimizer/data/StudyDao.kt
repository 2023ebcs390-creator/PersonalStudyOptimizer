package com.group125.personalizedstudyoptimizer.data

import androidx.room.*

@Dao
interface StudyDao {
    // This loads topics that need to be studied today or were missed
    @Query("SELECT * FROM study_sessions WHERE nextReviewDate <= :todayDate AND isCompleted = 0")
    suspend fun getDueSessions(todayDate: Long): List<StudySession>

    // This saves a new study session or updates an existing one
    @Upsert
    suspend fun saveSession(session: StudySession)

    // This gets all sessions so we can see the full plan
    @Query("SELECT * FROM study_sessions")
    suspend fun getAllSessions(): List<StudySession>
}