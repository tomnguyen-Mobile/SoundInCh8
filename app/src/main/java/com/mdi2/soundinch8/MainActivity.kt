package com.mdi2.soundinch8

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mdi2.soundinch8.ui.screens.LoginContent
import com.mdi2.soundinch8.ui.screens.LoginScreen
import com.mdi2.soundinch8.ui.theme.SoundInCh8Theme // see file theme.kt using the composable function SoundInCh8Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SoundInCh8Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background // using the information from theme.kt
                ){// navigation goes here
                    LoginScreen( onNavigateToRegister = {} )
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