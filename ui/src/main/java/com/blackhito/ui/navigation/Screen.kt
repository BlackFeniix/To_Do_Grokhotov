package com.blackhito.ui.navigation

import androidx.compose.runtime.Stable
import kotlinx.serialization.Serializable
import kotlinx.serialization.Serializer

@Serializable
sealed class Screen {
    @Serializable
    data object ListScreen: Screen()

    @Serializable
    data class DetailScreen(val noteId: Long): Screen()
}