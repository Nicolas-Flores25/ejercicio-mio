package com.nicolas.loginapp

/**
 * Data class que representa la solicitud de login
 * Contiene las credenciales del usuario (email y password)
 * Se envía al backend para autenticación
 */
data class LoginRequest(
    val email: String,
    val password: String
)