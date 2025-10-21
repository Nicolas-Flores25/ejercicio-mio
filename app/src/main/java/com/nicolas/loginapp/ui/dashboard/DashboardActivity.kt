package com.nicolas.loginapp.ui.dashboard

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.nicolas.loginapp.R
import com.nicolas.loginapp.ui.changepassword.ChangePasswordActivity
import com.nicolas.loginapp.ui.profile.ProfileActivity

class DashboardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        Toast.makeText(this, "¡Bienvenido al Dashboard!", Toast.LENGTH_SHORT).show()

        val btnGoToProfile = findViewById<Button>(R.id.btnGoToProfile)
        btnGoToProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            //  pasar el nombre de usuario/email para que el perfil sepa que datos cargar
            //
            startActivity(intent)
        }

        val btnChangePassword = findViewById<Button>(R.id.btnChangePassword)
        btnChangePassword.setOnClickListener {
            val intent = Intent(this, ChangePasswordActivity::class.java)
            startActivity(intent)
        }

    }
}
