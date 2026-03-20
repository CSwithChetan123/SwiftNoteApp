package com.swiftnote.app.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class NavigationRoutes {
    @Serializable
    object HomeScreen : NavigationRoutes()

    @Serializable
    data class NoteScreen(
        val noteId: Int = -1,
        val noteTitle: String = "",
        val noteContent: String = "",
        val noteTimestamp: Long = System.currentTimeMillis(),
        val reminderTime: Long = -1L
    ) : NavigationRoutes()
}