package com.nicolas.loginapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class RegisterActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnRegister: Button
    private lateinit var tvLoginLink: TextView  // ← NUEVA VARIABLE

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        // INICIALIZAR TODAS LAS VISTAS
        etName = findViewById(R.id.etName)
        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        btnRegister = findViewById(R.id.btnRegister)
        tvLoginLink = findViewById(R.id.tvLoginLink)  // ← INICIALIZAR EL NUEVO TEXTVIEW

        // CONFIGURAR EL BOTÓN DE REGISTRO
        btnRegister.setOnClickListener {
            attemptRegistration()
        }

        // CONFIGURAR EL CLIC EN "¿Ya tienes cuenta? Inicia sesión" ← NUEVO CÓDIGO
        tvLoginLink.setOnClickListener {
            // Navegar a la pantalla de Login
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            // Opcional: si quieres cerrar esta actividad:
            // finish()
        }
    }

    private fun attemptRegistration() {
        val name = etName.text.toString().trim()
        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString().trim()

        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Por favor, completa todos los campos", Toast.LENGTH_SHORT).show()
            return
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(this, "Por favor, ingresa un email válido", Toast.LENGTH_SHORT).show()
            return
        }

        if (password.length < 6) {
            Toast.makeText(this, "La contraseña debe tener al menos 6 caracteres", Toast.LENGTH_SHORT).show()
            return
        }

        registerUser(name, email, password)
    }

    private fun registerUser(name: String, email: String, password: String) {
        // 🔄 MOSTRAR LOADING
        btnRegister.isEnabled = false
        btnRegister.text = "Registrando..."

        val registerRequest = RegisterRequest(
            name = name,
            email = email,
            password = password
        )

        val call = ApiClient.service.register(registerRequest)

        call.enqueue(object : Callback<RegisterResponse> {
            override fun onResponse(call: Call<RegisterResponse>, response: Response<RegisterResponse>) {
                // 🔄 QUITAR LOADING
                btnRegister.isEnabled = true
                btnRegister.text = "Registrarse"

                if (response.isSuccessful) {
                    val registerResponse = response.body()

                    if (registerResponse?.message != null) {
                        Toast.makeText(this@RegisterActivity, registerResponse.message, Toast.LENGTH_SHORT).show()

                        // 🎯 NAVEGAR AL LOGIN DESPUÉS DE REGISTRO EXITOSO
                        val intent = Intent(this@RegisterActivity, LoginActivity::class.java)
                        startActivity(intent)
                        finish()
                    } else if (registerResponse?.error != null) {
                        Toast.makeText(this@RegisterActivity, registerResponse.error, Toast.LENGTH_LONG).show()
                    } else {
                        Toast.makeText(this@RegisterActivity, "Respuesta inesperada del servidor", Toast.LENGTH_LONG).show()
                    }
                } else {
                    val errorCode = response.code()
                    val errorMsg = "Error del servidor: $errorCode"
                    Toast.makeText(this@RegisterActivity, errorMsg, Toast.LENGTH_LONG).show()
                }
            }

            override fun onFailure(call: Call<RegisterResponse>, t: Throwable) {
                // 🔄 QUITAR LOADING
                btnRegister.isEnabled = true
                btnRegister.text = "Registrarse"

                Toast.makeText(
                    this@RegisterActivity,
                    "Error de conexión: ${t.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        })
    }
}