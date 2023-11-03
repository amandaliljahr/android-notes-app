package com.example.notesapp.screens


sealed class Screen(val route: String) {
    object Overview : Screen(route = "Overview")
    object Detail : Screen(route = "Detail")
    object AddNote : Screen(route = "AddNote")
    object EditNote : Screen(route = "EditNote")
}


