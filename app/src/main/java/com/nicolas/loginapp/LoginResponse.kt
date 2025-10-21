package com.nicolas.loginapp

data class LoginResponse(
    val message: String? = null,
    val error: String? = null,
    val user: UserData? = null
)

data class UserData(
    val id: Int? = null,
    val name: String? = null,
    val email: String? = null
)