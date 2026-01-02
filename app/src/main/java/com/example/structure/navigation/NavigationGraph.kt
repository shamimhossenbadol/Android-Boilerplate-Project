package com.example.structure.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.example.structure.screens.books.BookListScreen
import com.example.structure.screens.dashboard.DashboardScreen

@Composable
fun NavigationGraph(
    paddingValues: PaddingValues,
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = Screens.BookListScreen
    ) {
        composable<Screens.BookListScreen> {
            BookListScreen(paddingValues, hiltViewModel(), navController)
        }
        composable<Screens.DashboardScreen> {
            val userId = it.toRoute<Screens.DashboardScreen>().userId
            DashboardScreen(paddingValues, hiltViewModel(), navController, userId)
        }
    }
}