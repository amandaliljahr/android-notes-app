package com.example.notesapp.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.notesapp.Note


// https://chat.openai.com/share/24ab7a2e-79a7-4d2b-a2d4-d82b2d54ef62 design tips
// https://developer.android.com/jetpack/compose/touch-input/pointer-input/tap-and-press how to make text clickable
@Composable
fun OverviewScreen(navController: NavController, notes: List<Note>) {
    Column (
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text("Overview of Notes", fontWeight = FontWeight.Bold)

        Button(onClick = {
            navController.navigate(Screen.AddNote.route)
        }) {
            Text("Create New Note", fontWeight = FontWeight.Bold)
        }

        LazyColumn {
            items(notes) { note ->
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    color = Color.LightGray
                ) {
                    Text(
                        text = note.title,
                        style = TextStyle(fontSize = 24.sp),
                        modifier = Modifier.clickable {
                            navController.navigate(Screen.Detail.route + "/${note.id}")
                        }
                    )
                }
            }
        }
    }
}