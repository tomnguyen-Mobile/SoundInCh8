package com.mdi2.soundinch8.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.mdi2.soundinch8.ui.screens.LoginScreen
import com.mdi2.soundinch8.ui.screens.MainScreen

@Composable
fun SoundInNavGraph(
    navController: NavHostController,
) {
    NavHost(
        navController = navController,
        startDestination = SoundInRoutes.LOGIN
    ) {
        composable(route = SoundInRoutes.LOGIN) {
            LoginScreen(
                onNavigateToRegister = {},
                onLoginSuccess = {
                    navController.navigate(route = SoundInRoutes.MAIN) {
                        popUpTo(route = SoundInRoutes.LOGIN) {
                            inclusive = true // delete the stack
                        }// end to pop up to
                    }// end of nav controller
                } // end of loginsuccess
            )// end of loginscreen
        }// end of composable
        composable (route = SoundInRoutes.MAIN){
            MainScreen()
        }
    }// end of NavHost
} // end of fun