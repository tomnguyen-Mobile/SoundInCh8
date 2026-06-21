package com.mdi2.soundinch8

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.view.WindowInsetsControllerCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.mdi2.soundinch8.ui.navigation.SoundInNavGraph
import com.mdi2.soundinch8.ui.screens.LoginScreen
import com.mdi2.soundinch8.ui.theme.SoundInCh8Theme
import com.mdi2.soundinch8.ui.theme.SoundInPrimary
import com.mdi2.soundinch8.ui.viewmodels.UserSessionViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val sessionViewModel : UserSessionViewModel = viewModel()
            val isDarkTheme by sessionViewModel.isDarkTheme.collectAsStateWithLifecycle()
            SoundInCh8Theme (
                darkTheme = isDarkTheme
            ){
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background // using the information from theme.kt
                ){// navigation goes here
                    val navController = rememberNavController()
                    SoundInNavGraph(
                        navController = navController ,
                        sessionViewModel = sessionViewModel
                    ) // end of SoundInNavGraph parameter list
//                    LoginScreen( onNavigateToRegister = {} )
//                    LoginContent(
//                        paddingValues = PaddingValues(0.dp),
//                        snackbarHostState = remember { SnackbarHostState() },
//                        scope = rememberCoroutineScope(),
//                        onNavigateToRegister = {}
//                    )
                }// end of surface
            }
        }
    }
}



@Preview(showBackground = true)
@Composable
fun SoundInPreview() {
    SoundInCh8Theme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ){}
    }
}