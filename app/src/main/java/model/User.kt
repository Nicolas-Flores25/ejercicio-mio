package com.nicolas.loginapp.model

data class User(
    val id: Int,
    val username: String,
    val name: String,
    val lastname: String,
    val imageUrl: String? = null,
    val isFirstLogin: Boolean = true // valor por defecto
)
