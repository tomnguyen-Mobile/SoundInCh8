package com.mdi2.soundinch8.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mdi2.soundinch8.ui.LoginViewModel
import com.mdi2.soundinch8.ui.viewmodels.UserSessionViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    viewModel: LoginViewModel = viewModel(),
    onNavigateToRegister: () -> Unit,
    onLoginSuccess: () -> Unit,
    sessionViewModel: UserSessionViewModel,
){
    // Snackbar state lives here, not inside the LoginContent
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    // collect each state flow and convert it to a compose state
    val email by viewModel.email.collectAsStateWithLifecycle()
    val password by viewModel.password.collectAsStateWithLifecycle()
    val rememberSession by viewModel.rememberSession.collectAsStateWithLifecycle()

    val emailError by viewModel.emailError.collectAsStateWithLifecycle()
    val passwordError by viewModel.passwordError.collectAsStateWithLifecycle()
    val isDarkTheme by sessionViewModel.isDarkTheme.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("SoundIn")},
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                )
            )
        },
        snackbarHost = { SnackbarHost( hostState = snackbarHostState ) }
    ){
        paddingValues -> LoginContent(
            paddingValues = paddingValues,
            snackbarHostState = snackbarHostState,
            scope = scope,
            email = email,
            password = password,
            rememberSession = rememberSession,
            emailError =  emailError,
            passwordError = passwordError,
            isDarkTheme = isDarkTheme,
            onEmailChange = { viewModel.onEmailChange(it) }, // without the curly brackets the function will be called immediately
            onPasswordChange = viewModel::onPasswordChange, // same as the line above, looks better because it doesn't need explicit lambda
            onRememberSessionChange = viewModel::onRememberSessionChange, // Kotlin guarantees the function signature matches exactly
                                                                            // can only take one function never a chain or nested calls
            setDarkTheme = sessionViewModel::setDarkTheme,
            onLoginClick = {
                val isValid = viewModel.validateAndLogin()
                scope.launch { // create another thread in the background
                    if (!isValid) {
                        snackbarHostState.showSnackbar(
                            message = "Please review the marked fields",
                            duration = SnackbarDuration.Short,
                            actionLabel = "Ok"
                        )
                                } else {
                                    sessionViewModel.login(
                                        name = "Tom Nguyen",
                                        email = email,
                                    )
                                    snackbarHostState.showSnackbar(message = "Welcome to SoundIn",)
                                    onLoginSuccess()
                            }
                }},
            onNavigateToRegister = onNavigateToRegister, // does not return anything
        )
    }// end of scaffold
}

@Composable
fun LoginContent(
    paddingValues: PaddingValues,
    snackbarHostState: SnackbarHostState,
    scope: CoroutineScope,

    // from the ViewModel
    email : String,
    password: String,
    rememberSession: Boolean,
    emailError: Boolean,
    passwordError: Boolean,
    isDarkTheme: Boolean,

    // Functions to update state
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onRememberSessionChange: (Boolean) -> Unit,
    setDarkTheme: (Boolean) -> Unit,


    // Actions
    onLoginClick: () -> Unit,
    onNavigateToRegister: () -> Unit, // does not return anything
){
    // local state -- will move to viewModel later
//    var email by remember { mutableStateOf(value="") }
//    var password by remember { mutableStateOf(value="") }
//    var rememberSession by remember { mutableStateOf(value=false) }
//    var emailError by remember { mutableStateOf(value=false) }
//    var passwordError by remember { mutableStateOf(value=false) }
    var passwordVisible by remember { mutableStateOf(value=false) }
    val focusManager = LocalFocusManager.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.background)
            .padding(paddingValues) // Required: avoids TopAppBar overlap
            .verticalScroll(rememberScrollState()) // allows scrolling on small screen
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
//            onValueChange = { email = it; emailError = false },
            onValueChange = {onEmailChange(it)},
            label = { Text("Email Address") },
            isError = emailError,
            supportingText = {
                if ( emailError ){
                    Text("Enter a valid email address")
                }
            }, // end of lambda for supportText
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next, // when the user finish enter their email automatically take them to the next field
            ), // end of keyboardOptions
            modifier = Modifier
                .fillMaxWidth()
                .onKeyEvent { event -> // allows us to press tab to move to next field
                    if (event.key == Key.Tab && event.type == KeyEventType.KeyDown) {
                        focusManager.moveFocus(FocusDirection.Down)
                        true
                    } else false
                }
        )// end for outline text field

        OutlinedTextField(
            value = password,
//            onValueChange = { password = it; passwordError = false },
            onValueChange = { onPasswordChange(it) },
            label = { Text("Password") },
            isError = passwordError,
            supportingText = {
                if ( passwordError ){
                    Text("Minimum of 6 characters")
                }
            }, // end of lambda for supportText
            visualTransformation  = if (passwordVisible) {
                VisualTransformation.None
            }else {
                PasswordVisualTransformation()
            } ,
            trailingIcon = {
                IconButton(onClick = {passwordVisible = !passwordVisible}){ // flip the value of passwordVisible
                    Icon(
                        imageVector = if ( passwordVisible ){
                            Icons.Default.Visibility
                        }else{
                            Icons.Default.VisibilityOff
                        },
                        contentDescription = if (passwordVisible) "Hide password" else "Show Password"
                    )
                }
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Done, // when the user finish enter their password, enter will complete it
            ),
            modifier = Modifier.fillMaxWidth()
        )// end for outline text field

        // Remember session switch
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ){
            Text(
                text = "Remember Session",
                style = MaterialTheme.typography.bodyMedium
            )
            Switch(
                checked = rememberSession,
//                onCheckedChange = { rememberSession = it },
                onCheckedChange = { onRememberSessionChange(it) },
            )
        } // end of row for remember session switch
        // end of remember session switch

        // toggle dark mode
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ){
            Text(
                text = "Dark Mode",
                style = MaterialTheme.typography.bodyMedium
            )
            Switch(
                checked = isDarkTheme,
                onCheckedChange = setDarkTheme , // a function reference
            )
        } // end of row for dark mode

        // Login Button
        Button(
            onClick = {
                onLoginClick()
//                emailError = !email.contains("@") || !email.contains(".")
//                passwordError = password.length < 6
//                if ( emailError || passwordError ){
//                    scope.launch { // sending another thread in the background
//                        snackbarHostState.showSnackbar(
//                            message = "Please review the marked fields",
//                            actionLabel = "Dismiss"
//                            )
//                        }
//                } else {
//                    scope.launch{
//                        snackbarHostState.showSnackbar(
//                            message = "Welcome to SoundIn",
//                        )
//                    }
//                }// end of if statement
            }, // end onClick
            modifier = Modifier.fillMaxWidth()
        ){ Text("Log in") }
        // end of login button

        // Link to Registration
        TextButton(onClick = onNavigateToRegister) {
            Text(
                text="Don't have an account? Register"
            )
        }
    }// end of column
}

//@Preview(showBackground = true)
//@Composable
//fun LoginContentPreview(){
//    LoginContent(
//        paddingValues = PaddingValues(0.dp),
//        snackbarHostState = remember { SnackbarHostState() },
//        scope = rememberCoroutineScope(),
//        onNavigateToRegister = {}
//    )
//}