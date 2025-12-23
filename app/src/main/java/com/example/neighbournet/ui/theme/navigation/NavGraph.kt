package com.example.neighbournet.ui.theme.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.neighbournet.ui.theme.*

@Composable
fun NavGraph() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "welcome"
    ) {

        /* ---------------- Welcome ---------------- */
        composable("welcome") {
            WelcomeScreen(
                onLoginClick = {
                    navController.navigate("login")
                },
                onRegisterClick = {
                    navController.navigate("register")
                }
            )
        }

        /* ---------------- Login ---------------- */
        composable("login") {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate("dashboard") {
                        // Remove Welcome + Login from back stack
                        popUpTo("welcome") { inclusive = true }
                        launchSingleTop = true
                    }
                },
                onRegisterClick = {
                    navController.navigate("register")
                }
            )
        }

        /* ---------------- Register ---------------- */
        composable("register") {
            RegisterScreen(
                onRegisterSuccess = {
                    // After register → go to login
                    navController.navigate("login") {
                        popUpTo("register") { inclusive = true }
                    }
                },
                onLoginClick = {
                    navController.popBackStack()
                }
            )
        }

        /* ---------------- Dashboard ---------------- */
        composable("dashboard") {
            DashboardScreen(
                onProfileClick = {
                    navController.navigate("profile")
                }
            )
        }

        /* ---------------- Profile ---------------- */
        composable("profile") {
            ProfileScreen()
        }
    }
}
