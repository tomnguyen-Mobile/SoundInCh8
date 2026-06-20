package com.mdi2.soundinch8.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.mdi2.soundinch8.ui.navigation.SoundInRoutes
import com.mdi2.soundinch8.ui.components.BottomNavigationBar
import com.mdi2.soundinch8.ui.models.Playlist
import com.mdi2.soundinch8.ui.viewmodels.UserSessionViewModel


@Composable
fun MainScreen(
    sessionViewModel: UserSessionViewModel,
    onLogout: () -> Unit,
    onNavigateToPlaylistDetail: (Playlist) -> Unit,
){
    val navController = rememberNavController() // keep the same instance so it doesn't reset
    val currentBackStackEntry by navController.currentBackStackEntryAsState() // using 'by' will use the library getValue or setValue
    val currentRoute = currentBackStackEntry?.destination?.route
    Scaffold(
        bottomBar = {
            BottomNavigationBar(
                currentRoute = currentRoute,
                onNavigate = { route ->
                    navController.navigate(route){
                        popUpTo(navController.graph.startDestinationId){
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
    ) {
        paddingValues ->
        NavHost(
            navController = navController,
            startDestination = SoundInRoutes.LIBRARY,
            modifier = Modifier.padding(paddingValues),

        ){
            composable (SoundInRoutes.LIBRARY){ LibraryScreen(
                onNavigateToPlaylistDetail = onNavigateToPlaylistDetail
//                onNavigateToPlaylistDetail = { playlist -> //a placeholder for the line above
//                    navController.navigate(route="playlistDetail/${playlist.id}")
//                }
            )  }// end of composable for library screen
            composable (SoundInRoutes.SEARCH){ SearchScreen()  }
            composable (SoundInRoutes.PROFILE){
                ProfileScreen(
                    sessionViewModel = sessionViewModel,
                    onLogout = onLogout
                ) // end of paramter profile screen
            }// end of compsable profile function body
        }
    }
//    Box(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(MaterialTheme.colorScheme.background),
//        contentAlignment = Alignment.Center
//    ){
//        Text(
//            text = "Welcome to SoundIn",
//            style = MaterialTheme.typography.headlineLarge,
//            color = MaterialTheme.colorScheme.primary
//        )
//    }// end of Box
} // end of main screen