package com.nicolas.loginapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.nicolas.loginapp.model.User
import com.nicolas.loginapp.repository.UserRepository

class UserViewModel : ViewModel() {
    private val repository = UserRepository()

    // Expone el LiveData del reepo para el UI
    val user: LiveData<User?> = repository.user

    fun fetchUser(username: String) {
        repository.getUser(username)
    }

    // flujo del login
    fun attemptLogin(email: String, pass: String): Boolean {
        val loggedInUser = repository.loginUser(email, pass)
        return loggedInUser != null
    }

    fun isFirstLogin(email: String): Boolean {
        return repository.isFirstLogin(email)
    }
}
