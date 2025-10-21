package com.nicolas.loginapp.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.nicolas.loginapp.model.User

class UserRepository {

    private val _user = MutableLiveData<User?>()
    val user: LiveData<User?> get() = _user

    //
    private val users = mutableListOf(
        User(1, "nicolas@test.com", "Nicolás", "Pérez", null, isFirstLogin = true),
        User(2, "maria@test.com", "María", "González", "https://i.pravatar.cc/150?u=maria@test.com", isFirstLogin = false)
    )

    // hacer la busqueda del usuario
    fun loginUser(email: String, pass: String): User? {
        // validar la contrasena y el mail
        val foundUser = users.find { it.username.equals(email, ignoreCase = true) }
        _user.postValue(foundUser)
        return foundUser
    }

    fun getUser(username: String) {
        val foundUser = users.find { it.username.equals(username, ignoreCase = true) }
        _user.postValue(foundUser)
    }

    fun registerUser(user: User, onResult: (Boolean) -> Unit) {
        if (users.any { it.username.equals(user.username, ignoreCase = true) }) {
            onResult(false) // El usuario ya existe
        } else {
            // Los nuevos usuarios siempre para el primer login y sin imagen
            users.add(user.copy(imageUrl = null, isFirstLogin = true))
            onResult(true)
        }
    }

    fun isFirstLogin(username: String): Boolean {
        val foundUser = users.find { it.username.equals(username, ignoreCase = true) }
        return foundUser?.isFirstLogin ?: true // Si no se encuentra, se asume que es nuevo
    }
}
