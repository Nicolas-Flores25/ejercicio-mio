package com.nicolas.loginapp.ui.login

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.nicolas.loginapp.R
import com.nicolas.loginapp.ui.dashboard.DashboardActivity
import com.nicolas.loginapp.ui.profile.ProfileActivity
import com.nicolas.loginapp.ui.register.RegisterActivity
import com.nicolas.loginapp.viewmodel.UserViewModel

class LoginActivity : AppCompatActivity() {

    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button
    private lateinit var tvRegisterLink: TextView

    // Inyectar el ViewModel
    private val viewModel: UserViewModel by viewModels()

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

        // Usar el ViewModel para la loginca de login
        if (viewModel.attemptLogin(email, password)) {
            // Login exitoso, ahora verificar si es el primero
            if (viewModel.isFirstLogin(email)) {
                // Es el primer login, ir a ProfileActivity
                Toast.makeText(this, "Bienvenido, por favor completa tu perfil", Toast.LENGTH_LONG).show()
                val intent = Intent(this, ProfileActivity::class.java)
                intent.putExtra("username", email) // Pasar el email al perfil
                startActivity(intent)
            } else {
                // No es el primer login, ir al Dashboard
                Toast.makeText(this, "Bienvenido de nuevo", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, DashboardActivity::class.java)
                startActivity(intent)
            }
            finish() // Cierra la actividad de login
        } else {
            // Falla el login
            Toast.makeText(this, "Email o contraseña incorrectos", Toast.LENGTH_LONG).show()
        }
    }
}
