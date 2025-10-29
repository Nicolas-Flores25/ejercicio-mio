package com.nicolas.loginapp

/**
 * Data class que representa la solicitud de login
 * Contiene las credenciales del usuario (usuario y password)
 * Se envía al backend para autenticación
 */
data class LoginRequest(
    val user: String,
    val password: String
)
