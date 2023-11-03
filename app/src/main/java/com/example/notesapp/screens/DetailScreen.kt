package com.example.notesapp.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.example.notesapp.Note
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DetailScreen(navController: NavController, note: Note?, onDeleteNote: (Note) -> Unit) {
    val backgroundColor = remember { Color.LightGray }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Button(onClick = {
            navController.navigateUp()
        }) {
            Text("Go Back")
        }

        note?.let {
            Text(
                text = "Title: ${it.title}",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Text(
                text = "Text: ${it.text}",
                fontSize = 16.sp,
                modifier = Modifier
                    .background(backgroundColor)
                    .padding(8.dp)
            )
            Row {
                Button(onClick = {
                    navController.navigate(Screen.EditNote.route + "/${note.id}")
                }) {
                    Text("Update")
                }
                Spacer(modifier = Modifier.width(16.dp))
                Button(onClick = {
                    onDeleteNote(it)
                    navController.navigateUp()
                }) {
                    Text("Delete")
                }
            }
        }
    }
}