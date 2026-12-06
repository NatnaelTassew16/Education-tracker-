package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.local.StudyDatabase
import com.example.data.repository.StudyRepository
import com.example.ui.StudyApp
import com.example.ui.StudyViewModel
import com.example.ui.theme.Study30Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = StudyDatabase.getInstance(applicationContext)
        val repository = StudyRepository(database.studyDao())

        setContent {
            Study30Theme {
                val studyViewModel: StudyViewModel = viewModel(
                    factory = StudyViewModel.factory(repository)
                )
                StudyApp(viewModel = studyViewModel)
            }
        }
    }
}
