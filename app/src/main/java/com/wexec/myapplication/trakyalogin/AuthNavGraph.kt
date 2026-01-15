package com.wexec.myapplication.trakyalogin

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun SetupAuthNavGraph(navController: NavHostController){

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "login_screen"
        ) {
            composable(route = "login_screen") {
                LoginScreen(navController,innerPadding)
            }
            composable(route = "register_screen") {
                RegisterScreen(navController,innerPadding)
            }
        }
    }


}