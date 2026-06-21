package com.mdi2.soundinch8.ui.viewmodels

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class UserSessionViewModel: ViewModel(){
    private val _isLoggedIn = MutableStateFlow( value = false )
    private val _userName = MutableStateFlow( value = "" )
    private val _userEmail = MutableStateFlow( value = "" )
    private val _isDarkTheme = MutableStateFlow( value = false )

    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn.asStateFlow()
    val userName: StateFlow<String> = _userName.asStateFlow()
    val userEmail: StateFlow<String> = _userEmail.asStateFlow()
    val isDarkTheme: StateFlow<Boolean> = _isDarkTheme.asStateFlow()

    fun login(name: String, email: String){
        _userName.value = name
        _userEmail.value = email
        _isLoggedIn.value = true
    }// login end of function body

    fun logout(){
        _userName.value = ""
        _userEmail.value = ""
        _isLoggedIn.value = false
    }

    fun setDarkTheme( value:Boolean ) {
        _isDarkTheme.value = value
    }
} // end of function body