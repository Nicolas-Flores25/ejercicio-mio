package com.nicolas.loginapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.nicolas.loginapp.LoginRequest
import com.nicolas.loginapp.LoginResponse
import com.nicolas.loginapp.RegisterRequest
import com.nicolas.loginapp.RegisterResponse
import com.nicolas.loginapp.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

// class para representar los estados de la operación de atencicaionn
sealed class AuthResult {
    object Loading : AuthResult()
    data class Success(val message: String) : AuthResult()
    data class Error(val errorMessage: String) : AuthResult()
}

class AuthViewModel : ViewModel() {

    private val _authResult = MutableLiveData<AuthResult>()
    val authResult: LiveData<AuthResult> get() = _authResult

    fun login(user: String, pass: String) {
        _authResult.value = AuthResult.Loading

        val request = LoginRequest(user, pass)
        RetrofitClient.instance.login(request).enqueue(object : Callback<LoginResponse> {
            override fun onResponse(call: Call<LoginResponse>, response: Response<LoginResponse>) {
                if (response.isSuccessful) {
                    _authResult.value = AuthResult.Success(response.body()?.message ?: "Login exitoso")
                } else {
                    _authResult.value = AuthResult.Error("Error en el login: ${response.code()}")
                }
            }

            override fun onFailure(call: Call<LoginResponse>, t: Throwable) {
                _authResult.value = AuthResult.Error("Error de conexión: ${t.message}")
            }
        })
    }

    fun register(user: String, pass: String) {
        _authResult.value = AuthResult.Loading

        val request = RegisterRequest(user, pass)
        RetrofitClient.instance.register(request).enqueue(object : Callback<RegisterResponse> {
            override fun onResponse(call: Call<RegisterResponse>, response: Response<RegisterResponse>) {
                if (response.isSuccessful) {
                    _authResult.value = AuthResult.Success(response.body()?.message ?: "Registro exitoso")
                } else {
                    _authResult.value = AuthResult.Error("Error en el registro: ${response.code()}")
                }
            }

            override fun onFailure(call: Call<RegisterResponse>, t: Throwable) {
                _authResult.value = AuthResult.Error("Error de conexión: ${t.message}")
            }
        })
    }
}
