package com.nicolas.loginapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast

class DashboardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Conectar con el layout del dashboard
        setContentView(R.layout.activity_dashboard)

        // Mostrar mensaje de bienvenida
        Toast.makeText(this, "¡Bienvenido al Dashboard!", Toast.LENGTH_SHORT).show()
    }
}