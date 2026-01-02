package com.example.structure.navigation

import kotlinx.serialization.Serializable

sealed interface Screens {
    @Serializable
    data object BookListScreen : Screens

    @Serializable
    data class DashboardScreen(val userId: Int) : Screens
}