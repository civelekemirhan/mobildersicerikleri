package com.wexec.myapplication.xox

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun SetupXoxNavGraph(navController: NavHostController) {

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

        NavHost(navController = navController, startDestination = "menu_screen") {
            composable("menu_screen") {
                MenuScreen(navController = navController, innerPadding = innerPadding)
            }
            composable("game_screen/{mode}") {
                val gameMode = it.arguments?.getString("mode") ?: "single"
                GameScreen(navController = navController, innerPadding = innerPadding, gameMode = gameMode)
            }
            composable("result_screen/{winner}") {
                val winner = it.arguments?.getString("winner") ?: ""
                ResultScreen(navController = navController, innerPadding = innerPadding,winner)
            }
        }


    }

}