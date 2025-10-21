package com.nicolas.loginapp

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {
    /**
     * Endpoint para registrar un nuevo usuario en el sistema
     * @param request Contiene name, email, password del usuario
     * @return Call<RegisterResponse> con success, message, userId
     */
    @POST("register")
    fun register(@Body request: RegisterRequest): Call<RegisterResponse>

    /**
     * Endpoint para autenticar un usuario existente
     * @param request Contiene email y password para login
     * @return Call<LoginResponse> con success, message, userId
     */
    @POST("login")
    fun login(@Body request: LoginRequest): Call<LoginResponse>
}