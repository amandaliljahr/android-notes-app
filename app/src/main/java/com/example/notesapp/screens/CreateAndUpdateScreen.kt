package com.example.notesapp.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.notesapp.Note


@Composable
fun AddNote(navController: NavController, onNoteAdded: (Note) -> Unit) {
    var title by rememberSaveable {
        mutableStateOf("")
    }
    var text by rememberSaveable {
        mutableStateOf("")
    }
    Column (
        modifier = Modifier
            .fillMaxSize()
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
            if (title.isNotEmpty() && text.isNotEmpty()) {
                val newNote = Note(title = title, text = text)
                onNoteAdded(newNote)
                navController.navigateUp()
            }
        }) {
            Text("Add")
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
            if (title.isNotEmpty() && text.isNotEmpty()) {
                onUpdateNote(title, text)
                navController.navigateUp()
            }
        }) {
            Text("Update")
        }
    }
}