package com.group125.personalizedstudyoptimizer

import com.group125.personalizedstudyoptimizer.data.StudySession
import java.util.concurrent.TimeUnit

object StudyEngine {
    /**
     * This is the "Brain" logic that calculates spaced repetition intervals.
     * It maps user confidence levels (FR7) to future review dates.
     */
    fun updateSession(session: StudySession, confidence: String): StudySession {
        // Core Logic: Decide the next interval based on confidence level
        val newInterval = when (confidence) {
            "Easy" -> (session.interval * 2.5).toInt()
            "Medium" -> (session.interval * 1.4).toInt()
            "Hard" -> 1 // Review again tomorrow
            else -> session.interval
        }

        // Calculate next date: Today's time + (interval in days converted to milliseconds)
        val nextDate = System.currentTimeMillis() + TimeUnit.DAYS.toMillis(newInterval.toLong())

        // Returns a copy of the session with the updated data
        return session.copy(
            interval = newInterval,
            nextReviewDate = nextDate
        )
    }
}