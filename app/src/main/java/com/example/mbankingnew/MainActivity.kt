package com.example.mbankingnew

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onResume() {
        super.onResume()
        val tvNama = findViewById<android.widget.TextView>(R.id.tvNama)
        val tvSaldo = findViewById<android.widget.TextView>(R.id.tvSaldo)
        
        val username = PrefHelper.getUser(this)
        val saldo = PrefHelper.getSaldo(this)
        
        tvNama.text = "Halo, $username"
        tvSaldo.text = PrefHelper.formatRupiah(saldo)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnTransfer = findViewById<Button>(R.id.btnTransfer)
        val btnTopUp = findViewById<Button>(R.id.btnTopUp)
        val btnHistory = findViewById<Button>(R.id.btnHistory)

        btnTransfer.setOnClickListener {
            startActivity(Intent(this, TransferActivity::class.java))
        }

        btnTopUp.setOnClickListener {
            startActivity(Intent(this, TopUpActivity::class.java))
        }

        btnHistory.setOnClickListener {
            startActivity(Intent(this, HistoryActivity::class.java))
        }
    }
}