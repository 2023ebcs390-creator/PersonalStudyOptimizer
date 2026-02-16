package com.group125.personalizedstudyoptimizer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.group125.personalizedstudyoptimizer.data.StudyDao
import com.group125.personalizedstudyoptimizer.data.StudySession
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class StudyViewModel(private val studyDao: StudyDao) : ViewModel() {

    private val _sessions = MutableStateFlow<List<StudySession>>(emptyList())
    val sessions: StateFlow<List<StudySession>> = _sessions

    // Loads all study topics from the database
    fun loadSessions() {
        viewModelScope.launch {
            _sessions.value = studyDao.getAllSessions()
        }
    }

    // When user clicks Easy/Medium/Hard, this updates the database
    fun onFeedbackProvided(session: StudySession, confidence: String) {
        viewModelScope.launch {
            val updated = StudyEngine.updateSession(session, confidence)
            studyDao.saveSession(updated)
            loadSessions() // Refresh the list on screen
        }
    }

    // Helper to add a dummy topic so you have something to see in the PoC
    fun addDemoTopic(name: String) {
        viewModelScope.launch {
            studyDao.saveSession(
                StudySession(
                    subjectName = "Demo Subject",
                    topicName = name,
                    nextReviewDate = System.currentTimeMillis(),
                    interval = 1
                )
            )
            loadSessions()
        }
    }
}