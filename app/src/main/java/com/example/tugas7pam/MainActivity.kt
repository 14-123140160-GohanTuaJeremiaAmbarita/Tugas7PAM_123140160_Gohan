package com.example.tugas7pam

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tugas7pam.ui.screens.*
import com.example.tugas7pam.ui.theme.Tugas7pamTheme
import com.example.tugas7pam.ui.viewmodel.NoteViewModel

enum class Screen {
    Splash, Home, AddEdit, Settings
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val app = application as NoteApplication
            val isDarkMode by app.settingsManager.isDarkMode.collectAsState(initial = false)

            Tugas7pamTheme(darkTheme = isDarkMode) {
                var currentScreen by remember { mutableStateOf(Screen.Splash) }
                var editingNoteId by remember { mutableStateOf<Long?>(null) }
                
                val noteViewModel: NoteViewModel = viewModel(
                    factory = NoteViewModel.Factory(app.repository)
                )

                when (currentScreen) {
                    Screen.Splash -> SplashScreen(onTimeout = { currentScreen = Screen.Home })
                    Screen.Home -> HomeScreen(
                        viewModel = noteViewModel,
                        onAddNote = {
                            editingNoteId = null
                            currentScreen = Screen.AddEdit
                        },
                        onEditNote = { id ->
                            editingNoteId = id
                            currentScreen = Screen.AddEdit
                        },
                        onSettings = { currentScreen = Screen.Settings }
                    )
                    Screen.AddEdit -> AddEditScreen(
                        viewModel = noteViewModel,
                        noteId = editingNoteId,
                        onBack = { currentScreen = Screen.Home }
                    )
                    Screen.Settings -> SettingsScreen(
                        settingsManager = app.settingsManager,
                        onBack = { currentScreen = Screen.Home }
                    )
                }
            }
        }
    }
}
