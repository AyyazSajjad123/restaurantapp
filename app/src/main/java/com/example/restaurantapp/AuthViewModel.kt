package com.example.restaurantapp.presentation.login

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.restaurantapp.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val repository: AuthRepository
) : ViewModel() {

    var loginState = mutableStateOf<Result<Boolean>?>(null)
        private set

    var signupState = mutableStateOf<Result<Boolean>?>(null)
        private set

    fun login(email: String, pass: String) {
        viewModelScope.launch {
            loginState.value = repository.login(email, pass)
        }
    }

    fun signup(email: String, pass: String) {
        viewModelScope.launch {
            signupState.value = repository.signup(email, pass)
        }
    }

    // 🔥 Logout Function
    fun logout() {
        repository.logout()
    }

    // 🔥 Current User Email lene ke liye
    fun getUserEmail(): String? {
        return repository.getCurrentUser()?.email
    }
}