package com.nicolas.loginapp.network

import com.nicolas.loginapp.model.User
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {
    @GET("users/{username}")
    fun getUser(@Path("username") username: String): Call<User>

    @POST("users")
    fun registerUser(@Body user: User): Call<User>
}
