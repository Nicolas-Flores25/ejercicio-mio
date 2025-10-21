package com.nicolas.loginapp


import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val txtName = findViewById<TextView>(R.id.txtName)
        val txtLastname = findViewById<TextView>(R.id.txtLastname)
        val imgAvatar = findViewById<ImageView>(R.id.imgAvatar)

        // Recibir datos del usuario desde el Login
        val name = intent.getStringExtra("name")
        val email = intent.getStringExtra("email")

        // Asignar datos
        txtName.text = name
        txtLastname.text = email // temporal, luego puedes cambiarlo por apellido real

        // Imagen por defecto o cargada desde backend
        Glide.with(this)
            .load("https://cdn-icons-png.flaticon.com/512/149/149071.png") // temporal
            .into(imgAvatar)
    }
}
