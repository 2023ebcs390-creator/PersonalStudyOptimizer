package com.group125.personalizedstudyoptimizer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.group125.personalizedstudyoptimizer.data.StudyDao

class StudyViewModelFactory(private val studyDao: StudyDao) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(StudyViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return StudyViewModel(studyDao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}