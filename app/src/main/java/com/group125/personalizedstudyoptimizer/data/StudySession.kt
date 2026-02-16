package com.group125.personalizedstudyoptimizer.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "study_sessions")
data class StudySession(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val subjectName: String,
    val topicName: String,
    val nextReviewDate: Long, // Stores the date as a number
    val interval: Int,        // Days until next review
    val easeFactor: Double = 2.5,
    val isCompleted: Boolean = false
)