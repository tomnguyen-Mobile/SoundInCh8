package com.mdi2.soundinch8.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.mdi2.soundinch8.ui.screens.LoginScreen
import com.mdi2.soundinch8.ui.screens.MainScreen
import com.mdi2.soundinch8.ui.screens.PlaylistDetailScreen
import com.mdi2.soundinch8.ui.viewmodels.UserSessionViewModel

@Composable
fun SoundInNavGraph(
    navController: NavHostController,
    sessionViewModel: UserSessionViewModel,

) {
    NavHost(
        navController = navController,
        startDestination = SoundInRoutes.LOGIN
    ) {

        composable(route = SoundInRoutes.LOGIN) {
            LoginScreen(
                sessionViewModel = sessionViewModel,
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
            MainScreen(
                sessionViewModel = sessionViewModel,
                onLogout = {
                    navController.navigate( SoundInRoutes.LOGIN ){
                        popUpTo( route= SoundInRoutes.MAIN ){
                            inclusive = true
                        }
                    }// end of
                },
                onNavigateToPlaylistDetail = { playlist -> navController.navigate( route="playlistDetail/${playlist.id}")}
            ) // end of mainscreen parameter list
        }// end of composable main

        composable (
            route = SoundInRoutes.PLAYLIST_DETAILS,
            arguments = listOf(navArgument("playlistId"){
                type = NavType.IntType
                }) // end of argument
            ){ // composable end of parameter list
            backStackEntry ->
                val playlistId = backStackEntry.arguments?.getInt("playlistId") ?: 0 //elves signs if null then send 0
                PlaylistDetailScreen (
                  onNavigateBack = { navController.popBackStack() }
                    ) // PlaylistDetailScreen end of parameter list
            }// end of composable function body
    }// end of NavHost
} // end of fun