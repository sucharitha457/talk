package com.example.talko.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.talko.ui.screens.HomeScreen
import com.example.talko.ui.screens.LoginScreen
import com.example.talko.ui.screens.RegisterScreen
import com.example.talko.util.firebaseAuth


@Composable
fun Navigation(){
    val navController = rememberNavController()
    val startDestination = if (firebaseAuth.currentUser != null) Screen.Home.route else Screen.Login.route

    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->

        NavHost(
            navController, startDestination = startDestination) {
            composable(Screen.Home.route) {
                HomeScreen(modifier = Modifier.padding(innerPadding))
            }

            composable(Screen.Login.route) {
                LoginScreen(modifier = Modifier.padding(innerPadding),navController)
            }

            composable(Screen.Register.route) {
                RegisterScreen(modifier = Modifier.padding(innerPadding),navController)
            }
        }
    }
}

sealed class Screen(val route : String){
    data object Login : Screen("login")
    data object Register : Screen("register")
    data object Home : Screen("home")
}