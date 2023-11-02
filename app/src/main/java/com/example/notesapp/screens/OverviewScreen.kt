package com.example.notesapp.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.example.notesapp.Note


@Composable
fun OverviewScreen(navController: NavController, notes: List<Note>) {
    Column {
        Text("Overview of Notes")
        Button(onClick = {
            navController.navigate(Screen.Detail.route)
        }) {
            Text("Go to Detail Screen")
        }

        LazyColumn {
            items(notes) {note ->
                Text(text = note.title, style = MaterialTheme.typography.titleMedium)
            }
        }

        Button(onClick = {
            navController.navigate(Screen.AddNote.route)
        }) {
            Text("Create New Note")
        }
    }

}