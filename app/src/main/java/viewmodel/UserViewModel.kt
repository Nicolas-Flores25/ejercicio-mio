package com.nicolas.loginapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.nicolas.loginapp.model.User
import com.nicolas.loginapp.repository.UserRepository

class UserViewModel : ViewModel() {
    private val repository = UserRepository()

    fun getUser(username: String): LiveData<User?> {
        return repository.getUserData(username)
    }
}
