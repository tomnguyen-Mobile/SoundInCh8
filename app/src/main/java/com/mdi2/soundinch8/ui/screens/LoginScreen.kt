package com.mdi2.soundinch8.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.CoroutineScope

@Composable
fun LoginScreen(){}

@Composable
fun LoginContent(
    paddingValues: PaddingValues,
    snackbarHostState: SnackbarHostState,
    scope: CoroutineScope
){
    // local state -- will move to viewModel later
    var email by remember { mutableStateOf(value="") }
    var password by remember { mutableStateOf(value="") }
    var rememberSession by remember { mutableStateOf(value=false) }
    var emailError by remember { mutableStateOf(value=true) }
    var passwordError by remember { mutableStateOf(value=true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.background)
            .padding(paddingValues) // Required: avoids TopAppBar overlap
            .verticalScroll( rememberScrollState() ) // allows scrolling on small screen
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Spacer( modifier = Modifier.height(32.dp) )

        Text(
            text="S",
            style = MaterialTheme.typography.displayLarge,
            color = MaterialTheme.colorScheme.primary
        ) // end of text

        Text(
            text = "SoundIn",
            style = MaterialTheme.typography.headlineMedium
        )// end of text

        Spacer( modifier = Modifier.height(32.dp) )

        OutlinedTextField(
            value = email,
            onValueChange = { email = it; emailError = false },
            label = { Text("Email Address") },
            isError = emailError,
            supportingText = {
                if ( emailError ){
                    Text("Enter a valid email address")
                }
            } // end of lambda for supportText
        )

    }// end of column
}