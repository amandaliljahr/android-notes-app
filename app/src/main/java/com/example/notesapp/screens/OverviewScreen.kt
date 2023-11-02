package com.example.notesapp.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController


@Composable
fun OverviewScreen(navController: NavController) {
    Column {
        Text("Overview")
        Button(onClick = {
            navController.navigate(Screen.Detail.route)
        }) {
            Text("Go to Detail Screen")
        }
    }

}