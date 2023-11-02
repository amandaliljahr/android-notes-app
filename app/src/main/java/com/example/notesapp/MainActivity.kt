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
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.notesapp.screens.AddNote
import com.example.notesapp.screens.DetailScreen
import com.example.notesapp.screens.OverviewScreen
import com.example.notesapp.screens.Screen
import com.example.notesapp.ui.theme.NotesAppTheme
import java.util.UUID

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
                mutableStateListOf(Note(title = "Note 1", text = "This is the first note"), Note(title = "Note 2", text = "This is the second note"))
            }

            NotesAppTheme {
                // A surface container using the 'background' color from the theme
                Surface(modifier = Modifier.fillMaxSize(),
                        color = MaterialTheme.colorScheme.background
                ) {
                    NavHost(navController = navController, startDestination = Screen.Overview.route) {
                        composable(route = Screen.Overview.route) {
                            OverviewScreen(navController = navController, notes = notes)
                        }
                        composable(route = Screen.Detail.route) {
                            DetailScreen(navController = navController)
                        }
                        composable(route = Screen.AddNote.route) {
                            AddNote(navController = navController) { newNote ->
                                notes.add(newNote)
                                navController.navigateUp()
                            }
                        }
                    }

                    //MainScreen(notes = notes)
                    //OverviewScreen()
                }
            }
        }
    }
}



@Composable
fun MainScreen(notes: MutableList<Note>, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
    ) {
        TextInputView(notes = notes)
        ListView(notes = notes)
    }

}

@Composable
fun TextInputView(notes: MutableList<Note>) {
    var title by rememberSaveable {
        mutableStateOf("")
    }
    var text by rememberSaveable {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        OutlinedTextField(
            value = title,
            onValueChange = {
                title = it
            },
            label = { Text("Title") }
        )
        OutlinedTextField(
            value = text,
            onValueChange = {
                text = it
            },
            label = { Text("Text") }
        )
        Button(onClick = {
            if (title.isNotEmpty() && text.isNotEmpty()) {
                notes.add(Note(title = title, text = text))
                title = ""
                text = ""
            }
        }) {
            Text("Add")
        }
    }
}

@Composable
fun ListView(notes: List<Note>) {
    LazyColumn {
        items(notes) {note ->
            NoteItem(note = note)
        }
    }
}

@Composable
fun NoteItem(note: Note) {
    Column (
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Text(text = note.title, style = MaterialTheme.typography.titleMedium) //styling the text with help from chatgpt
        Text(text = note.text, style = MaterialTheme.typography.bodyMedium)
    }
}

