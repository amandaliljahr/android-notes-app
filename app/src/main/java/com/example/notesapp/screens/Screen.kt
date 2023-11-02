package com.example.notesapp.screens

import android.health.connect.datatypes.ExerciseRoute

sealed class Screen(val route: String) {
    object Overview : Screen(route = "Overview")
    object Detail : Screen(route = "Detail")
    object AddNote : Screen(route = "AddNote")
    object EditNote : Screen(route = "EditNote")
}


