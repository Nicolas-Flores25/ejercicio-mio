package com.nicolas.loginapp.ui.profile

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import com.bumptech.glide.Glide
import com.nicolas.loginapp.R
import com.nicolas.loginapp.viewmodel.UserViewModel

class ProfileActivity : AppCompatActivity() {

    private val userViewModel: UserViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val txtName = findViewById<TextView>(R.id.txtName)
        val txtLastname = findViewById<TextView>(R.id.txtLastname)
        val imgAvatar = findViewById<ImageView>(R.id.imgAvatar)

        val username = intent.getStringExtra("username") ?: ""

        // Inicia la carga de datos del usuario
        userViewModel.fetchUser(username)

        // Observa el LiveData para recibir el resultado
        userViewModel.user.observe(this, Observer { user ->
            if (user != null) {
                txtName.text = user.name
                txtLastname.text = user.lastname

                if (!user.imageUrl.isNullOrEmpty()) {
                    Glide.with(this)
                        .load(user.imageUrl)
                        .into(imgAvatar)
                }
            } else {
                txtName.text = "Usuario no encontrado"
                txtLastname.text = ""
            }
        })
    }
}
