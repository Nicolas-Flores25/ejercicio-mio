package com.nicolas.loginapp

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {
    /**
     * Endpint para registrar unusuario.
     * @param request Contiene el usuario y la contraseña.
     */
    @POST("api/auth/register")
    fun register(@Body request: RegisterRequest): Call<RegisterResponse>

    /**
     * Endpoint para inicar sesion de un usuriaro.
     * @param request Contiene el usuario y la contraseña.
     */
    @POST("api/auth/login")
    fun login(@Body request: LoginRequest): Call<LoginResponse>

    /**
     * Endpoint para cambiar la contrasena de usuario.
     * @param request Contiene el usuario, la contraseña anterior y la nueva.
     */
    @POST("api/auth/change-password")
    fun changePassword(@Body request: ChangePasswordRequest): Call<ChangePasswordResponse>
}
