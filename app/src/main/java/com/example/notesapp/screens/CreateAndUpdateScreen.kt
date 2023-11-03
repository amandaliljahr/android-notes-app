package com.example.notesapp.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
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
import androidx.navigation.NavController
import com.example.notesapp.Note

// https://medium.com/@rzmeneghelo/how-to-validate-fields-using-jetpack-compose-in-android-43be70597e82 used for implementing validation error logic
@Composable
fun AddNote(navController: NavController, onNoteAdded: (Note) -> Unit) {
    var title by rememberSaveable {
        mutableStateOf("")
    }
    var text by rememberSaveable {
        mutableStateOf("")
    }
    val validationErrors = remember {
        mutableStateListOf<String>()
    }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Title") }
        )
        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("Text") }
        )

        Button(onClick = {
            validationErrors.clear()
            if (title.length < 3) {
                validationErrors.add("Title must contain at least 3 characters.")
            }
            if (title.length > 50) {
                validationErrors.add("Title must contain at most 50 characters.")
            }
            if (text.length > 120) {
                validationErrors.add("Text must not exceed 120 characters.")
            }

            if (validationErrors.isEmpty()) {
                val newNote = Note(title = title, text = text)
                onNoteAdded(newNote)
                navController.navigateUp()
            }
        }) {
            Text("Add")
        }
        if (validationErrors.isNotEmpty()) {
            validationErrors.forEach { error ->
                Text(text = error, color = Color.Red)
            }
        }
    }
}


@Composable
fun EditNote(navController: NavController, note: Note, onUpdateNote: (String, String) -> Unit) {
    var title by rememberSaveable {
        mutableStateOf(note.title)
    }
    var text by rememberSaveable {
        mutableStateOf(note.text)
    }
    val validationErrors = remember {
        mutableStateListOf<String>()
    }
    Column (
        modifier = Modifier
            .fillMaxSize()
    ){
        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Title") }
        )
        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("Text") }
        )

        Button(onClick = {
            validationErrors.clear()
            if (title.length < 3) {
                validationErrors.add("Title must contain at least 3 characters.")
            }
            if (title.length > 50) {
                validationErrors.add("Title must contain at most 50 characters.")
            }
            if (text.length > 120) {
                validationErrors.add("Text must not exceed 120 characters.")
            }

            if (validationErrors.isEmpty()) {
                onUpdateNote(title, text)
                navController.navigateUp()
            }
        }) {
            Text("Update")
        }
        if (validationErrors.isNotEmpty()) {
            validationErrors.forEach { error ->
                Text(text = error, color = Color.Red)
            }
        }
    }
}