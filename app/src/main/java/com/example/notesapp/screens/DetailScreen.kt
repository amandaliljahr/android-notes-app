package com.example.notesapp.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.example.notesapp.Note


@Composable
fun DetailScreen(navController: NavController, note: Note?, onDeleteNote: (Note) -> Unit) {
    Column {
        Button(onClick = {
            navController.navigateUp()
        }) {
            Text("Go Back")
        }

        note?.let {
            Text("Title: ${it.title}")
            Text("Text: ${it.text}")
            Button(onClick = {
                onDeleteNote(it)
                navController.navigateUp()
            }) {
                Text("Delete")
            }
        Button(onClick = {
            navController.navigate(Screen.EditNote.route + "/${note.id}")
        }) {
            Text("Update")
        }
        }
    }
}