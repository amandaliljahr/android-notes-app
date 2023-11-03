package com.example.notesapp.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.notesapp.Note


@Composable
fun OverviewScreen(navController: NavController, notes: List<Note>) {
    Column {
        Text("Overview of Notes")

        LazyColumn {
            items(notes) {note ->
                Text(text = note.title,
                    style = TextStyle(fontSize = 24.sp), // https://chat.openai.com/share/a98b4949-2268-4726-8aa4-5dec633f7171
                    modifier = Modifier.clickable {  // https://developer.android.com/jetpack/compose/touch-input/pointer-input/tap-and-press
                        navController.navigate(Screen.Detail.route + "/${note.id}")
                    }
                )
            }
        }

        Button(onClick = {
            navController.navigate(Screen.AddNote.route)
        }) {
            Text("Create New Note")
        }
    }

}