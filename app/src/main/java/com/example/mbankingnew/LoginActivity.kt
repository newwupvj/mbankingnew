package com.example.mbankingnew

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private var attempt = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPin = findViewById<EditText>(R.id.etPin)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        btnLogin.setOnClickListener {
            val username = etUsername.text.toString()
            val pin = etPin.text.toString()

            if (username.isEmpty()) {
                Toast.makeText(this, "Harap isi nama pengguna", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (pin == "1234") {
                PrefHelper.saveUser(this, username)
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            } else {
                attempt++
                if (attempt >= 3) {
                    btnLogin.isEnabled = false
                    Toast.makeText(this, "Akun diblokir!", Toast.LENGTH_LONG).show()
                } else {
                    Toast.makeText(this, "PIN salah ($attempt/3)", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}