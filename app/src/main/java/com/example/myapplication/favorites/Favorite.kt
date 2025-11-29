package com.example.myapplication.favorites

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.myapplication.Greeting
import kotlinx.serialization.Serializable

@Serializable
object Favorite

@Composable
fun FavoriteScreen() {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Greeting(
            name = "Favorites",
            modifier = Modifier.padding(innerPadding)
        )
    }
}