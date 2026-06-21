package com.mdi2.soundinch8.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class LoginViewModel: ViewModel() {
    // private state only this class can write
    private val _email = MutableStateFlow(value="") // allow others to read only
    private val _password = MutableStateFlow(value="")
    private val _rememberSession = MutableStateFlow(value=false)
    private val _emailError = MutableStateFlow(value=false)
    private val _passwordError = MutableStateFlow(value=false)

    // Public State - The UI observes these, read-only
    val email: StateFlow<String> = _email.asStateFlow()
    val password: StateFlow<String> = _password.asStateFlow()
    val rememberSession: StateFlow<Boolean> = _rememberSession.asStateFlow()
    val emailError: StateFlow<Boolean> = _emailError.asStateFlow()
    val passwordError: StateFlow<Boolean> = _passwordError.asStateFlow()


    fun onEmailChange( value: String ){
        _email.value = value
        _emailError.value = false
    }

    fun onPasswordChange( value: String ){
        _password.value = value
        _passwordError.value = false
    }

    fun onRememberSessionChange( value: Boolean ){
        _rememberSession.value = value
    }

    fun validateAndLogin() : Boolean {
        val isEmailValid = _email.value.contains("@") && _email.value.contains(".")
        val isPasswordValid = _password.value.length >= 6

        _emailError.value = !isEmailValid // if email is valid  then there is no error
        _passwordError.value = !isPasswordValid // if password is valid then there is no error

        return isEmailValid && isPasswordValid
    }

}