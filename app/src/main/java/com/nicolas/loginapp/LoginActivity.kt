package com.nicolas.loginapp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LoginActivity : AppCompatActivity() {

    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button
    private lateinit var tvRegisterLink: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)
        tvRegisterLink = findViewById(R.id.tvRegisterLink)

        btnLogin.setOnClickListener {
            attemptLogin()
        }

        tvRegisterLink.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
    }

    private fun attemptLogin() {
        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString().trim()

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Por favor, completa todos los campos", Toast.LENGTH_SHORT).show()
            return
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(this, "Por favor, ingresa un email válido", Toast.LENGTH_SHORT).show()
            return
        }

        loginUser(email, password)
    }

    private fun loginUser(email: String, password: String) {
        // 🔄 MOSTRAR LOADING
        btnLogin.isEnabled = false
        btnLogin.text = "Iniciando sesión..."

        val loginRequest = LoginRequest(email, password)
        val call = ApiClient.service.login(loginRequest)

        call.enqueue(object : Callback<LoginResponse> {
            override fun onResponse(call: Call<LoginResponse>, response: Response<LoginResponse>) {
                // 🔄 QUITAR LOADING
                btnLogin.isEnabled = true
                btnLogin.text = "Iniciar Sesión"

                if (response.isSuccessful) {
                    val loginResponse = response.body()

                    // ✅ VERIFICAR SI HAY MENSAJE DE ÉXITO (tu backend envía "message" en éxito)
                    if (loginResponse?.message != null) {
                        Toast.makeText(this@LoginActivity, loginResponse.message, Toast.LENGTH_SHORT).show()

                        // 🎯 NAVEGAR AL DASHBOARD
                        val intent = Intent(this@LoginActivity, DashboardActivity::class.java)
                        startActivity(intent)
                        finish()
                    }
                    // ❌ VERIFICAR SI HAY ERROR (tu backend envía "error" en fallos)
                    else if (loginResponse?.error != null) {
                        Toast.makeText(this@LoginActivity, loginResponse.error, Toast.LENGTH_LONG).show()
                    }
                    // ❌ RESPUESTA INESPERADA
                    else {
                        Toast.makeText(this@LoginActivity, "Respuesta inesperada del servidor", Toast.LENGTH_LONG).show()
                    }
                } else {
                    // ❌ ERROR HTTP (400, 500, etc.)
                    val errorCode = response.code()
                    val errorMsg = "Error del servidor: $errorCode"
                    Toast.makeText(this@LoginActivity, errorMsg, Toast.LENGTH_LONG).show()
                }
            }

            override fun onFailure(call: Call<LoginResponse>, t: Throwable) {
                // 🔄 QUITAR LOADING
                btnLogin.isEnabled = true
                btnLogin.text = "Iniciar Sesión"

                // ❌ ERROR DE RED
                Toast.makeText(
                    this@LoginActivity,
                    "Error de conexión: ${t.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        })
    }
}