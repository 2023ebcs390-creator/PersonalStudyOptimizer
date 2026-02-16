package com.group125.personalizedstudyoptimizer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.group125.personalizedstudyoptimizer.data.StudySession

class MainActivity : ComponentActivity() {

    // This connects the UI to your ViewModel
    private val viewModel: StudyViewModel by viewModels {
        val database = (application as StudyApplication).database
        StudyViewModelFactory(database.studyDao())
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Refresh the list from the database when app opens
        viewModel.loadSessions()

        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val sessions by viewModel.sessions.collectAsState()

                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Study Optimizer",
                            style = MaterialTheme.typography.headlineMedium
                        )

                        // A button to add a test topic so your screen isn't empty
                        Button(
                            onClick = { viewModel.addDemoTopic("Exam Prep") },
                            modifier = Modifier.padding(vertical = 8.dp)
                        ) {
                            Text("Add New Topic")
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        LazyColumn {
                            items(sessions) { session ->
                                StudyCard(session) { confidence ->
                                    viewModel.onFeedbackProvided(session, confidence)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun StudyCard(session: StudySession, onFeedback: (String) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = session.topicName, style = MaterialTheme.typography.titleLarge)
            Text(text = "Current Interval: ${session.interval} days")

            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(onClick = { onFeedback("Hard") }) { Text("Hard") }
                Button(onClick = { onFeedback("Medium") }) { Text("Med") }
                Button(onClick = { onFeedback("Easy") }) { Text("Easy") }
            }
        }
    }
}