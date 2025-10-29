package com.nicolas.loginapp

data class ChangePasswordRequest(
    val user: String,
    val oldPassword: String,
    val newPassword: String
)
