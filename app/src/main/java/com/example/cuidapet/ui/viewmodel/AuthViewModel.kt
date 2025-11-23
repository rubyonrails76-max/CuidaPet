package com.example.cuidapet.ui.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.cuidapet.data.repository.AuthRepository

class AuthViewModel : ViewModel() {

    private val repo = AuthRepository()

    var errorMessage by mutableStateOf<String?>(null)

    fun login(email: String, password: String, onSuccess: () -> Unit) {
        repo.login(email, password) { success, error ->
            if (success) {
                errorMessage = null
                onSuccess()
            } else {
                errorMessage = error
            }
        }
    }

    fun register(email: String, password: String, onSuccess: () -> Unit) {
        repo.register(email, password) { success, error ->
            if (success) {
                errorMessage = null
                onSuccess()
            } else {
                errorMessage = error
            }
        }
    }
}
