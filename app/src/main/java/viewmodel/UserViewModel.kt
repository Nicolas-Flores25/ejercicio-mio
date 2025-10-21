package com.nicolas.loginapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.nicolas.loginapp.model.User
import com.nicolas.loginapp.repository.UserRepository

class UserViewModel : ViewModel() {
    private val repository = UserRepository()

    // exponer el live data la el UI
    val user: LiveData<User?> = repository.user

    // llamar al repo para buscar los datos del usuaroi
    fun fetchUser(username: String) {
        repository.getUser(username)
    }
}
