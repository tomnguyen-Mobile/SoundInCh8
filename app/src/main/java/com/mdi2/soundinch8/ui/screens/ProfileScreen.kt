package com.mdi2.soundinch8.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mdi2.soundinch8.ui.viewmodels.UserSessionViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    sessionViewModel: UserSessionViewModel,
    onLogout: () -> Unit,
    ){ // end of parameter list
        val userName by sessionViewModel.userName.collectAsStateWithLifecycle()
        val userEmail by sessionViewModel.userEmail.collectAsStateWithLifecycle()
        var showLogoutDialog by remember { mutableStateOf(false ) }

    // Assignment 01
    //    Box(
//        modifier = Modifier.fillMaxSize(),
//        contentAlignment = Alignment.Center
//    ){
//        Text(
//            text = "Profile",
//            style = MaterialTheme.typography.headlineLarge,
//            color = MaterialTheme.colorScheme.primary
//        )
//    }


    if (showLogoutDialog){
            AlertDialog(
                onDismissRequest = { showLogoutDialog = false },
                title = { Text(text="Logout") },
                text = { Text("Are you sure you want to logout?") },
                confirmButton = {
                    TextButton(
                        onClick = {
                            showLogoutDialog = false
                            onLogout()
                            }
                        // end of onclick
                        ){
                            Text(
                                text = "Log Out",
                                color = MaterialTheme.colorScheme.error
                                )// end of text
                        } // end of  text button
                    },// end of confirm button
                dismissButton = {
                    TextButton(
                        onClick =  {
                            showLogoutDialog = false
                        }
                        ){
                          Text("Cancel")
                        } // end of TextButton

                    } // end of dismissButton
                )// end of alert dialog
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
            ){
                // Avatar circle with the user's first initial
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .background(
                            color = MaterialTheme.colorScheme.primary,
                            shape = CircleShape,
                            ),
                        contentAlignment = Alignment.Center
                    ){
                        Text(
                            text = userName.firstOrNull()?.uppercaseChar()?.toString() ?: "?",
                            // text = userName.take(1).uppercase().ifEmpty { "?" }
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onPrimary
                            )
                        }
                    // end of box

                    Spacer( modifier = Modifier.height(16.dp) )

                    Text(
                        text = userName,
                        style = MaterialTheme.typography.titleLarge
                        )
                    // end of text for username

                    Text(
                        text = userEmail,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    // end of text for user email

                    Spacer(modifier = Modifier.height(32.dp))

                    Button(
                        onClick = {
                            showLogoutDialog = true
                            },
                        modifier = Modifier.fillMaxWidth()
                        ){
                        Text("Log Out")
                        } // end of button
            }
        // end of column
    }
