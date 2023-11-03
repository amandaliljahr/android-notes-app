package com.example.notesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.notesapp.screens.AddNote
import com.example.notesapp.screens.DetailScreen
import com.example.notesapp.screens.EditNote
import com.example.notesapp.screens.OverviewScreen
import com.example.notesapp.screens.Screen
import com.example.notesapp.ui.theme.NotesAppTheme
import java.util.UUID

// https://chat.openai.com/share/82752e8e-661e-4881-806e-a669383be9ee how to navigate to the different notes using noteId

data class Note(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val text: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()
            val notes = remember {
                mutableStateListOf<Note>()
            }

            NotesAppTheme {
                // A surface container using the 'background' color from the theme
                Surface(modifier = Modifier.fillMaxSize(),
                        color = Color.Gray
                ) {
                    NavHost(navController = navController, startDestination = Screen.Overview.route) {
                        composable(route = Screen.Overview.route) {
                            OverviewScreen(
                                navController = navController,
                                notes = notes
                            )
                        }
                        composable(route = Screen.AddNote.route) {
                            AddNote(navController = navController) { newNote ->
                                notes.add(newNote)
                                navController.navigateUp()
                            }
                        }
                        composable(route = Screen.Detail.route + "/{noteId}") { backStackEntry ->
                            val noteId = backStackEntry.arguments?.getString("noteId")
                            val selectedNote = notes.find { it.id == noteId }
                            DetailScreen(
                                navController = navController,
                                note = selectedNote,
                                onDeleteNote = { noteToDelete ->
                                    notes.remove(noteToDelete)
                                }

                            )
                        }
                        composable(route = Screen.EditNote.route + "/{noteId}") { backStackEntry ->
                            val noteId = backStackEntry.arguments?.getString("noteId")
                            val selectedNote = notes.find { it.id == noteId }
                            selectedNote?.let { note ->
                                EditNote(
                                    navController = navController,
                                    note = note,
                                    onUpdateNote = { updatedTitle, updatedText ->
                                        val updatedNote = note.copy(title = updatedTitle, text = updatedText)
                                        notes[notes.indexOf(note)] = updatedNote
                                        navController.navigateUp()
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}





