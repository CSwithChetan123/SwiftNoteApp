package com.swiftnote.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.swiftnote.app.screenUI.HomeScreenUI
import com.swiftnote.app.screenUI.NoteScreenUI

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController,
        startDestination = NavigationRoutes.HomeScreen
    ) {
        composable<NavigationRoutes.HomeScreen> {
            HomeScreenUI(navController)
        }
        composable<NavigationRoutes.NoteScreen> { backStackEntry ->
            val data = backStackEntry.toRoute<NavigationRoutes.NoteScreen>()
            NoteScreenUI(navController, data.noteId, data.noteTitle, data.noteContent, data.noteTimestamp, data.reminderTime)
        }


    }


}