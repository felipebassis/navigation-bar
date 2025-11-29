package com.example.myapplication.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.myapplication.AppDestinations
import com.example.myapplication.Greeting
import com.example.myapplication.favorites.FavoriteScreen
import com.example.myapplication.profile.ProfileScreen

@Composable
fun AppNavHost(
    navController: NavHostController,
    startDestination: AppDestinations,
    modifier: Modifier
) {
    NavHost(
        navController = navController,
        startDestination = startDestination.route,
    ) {
        AppDestinations.entries.forEach { destination ->
            composable(destination.route) {
                when (destination) {
                    AppDestinations.HOME -> Greeting("Home", modifier)
                    AppDestinations.FAVORITES -> FavoriteScreen()
                    AppDestinations.PROFILE -> ProfileScreen()
                }
            }
        }
    }
}