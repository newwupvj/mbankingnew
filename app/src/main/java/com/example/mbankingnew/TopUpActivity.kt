package com.example.mbankingnew

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class TopUpActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_top_up)

        val etAmount = findViewById<EditText>(R.id.etTopUpAmount)
        val btnSubmit = findViewById<Button>(R.id.btnSubmitTopUp)

        btnSubmit.setOnClickListener {
            val amountStr = etAmount.text.toString()

            if (amountStr.isNotEmpty()) {
                val amount = amountStr.toInt()
                val currentSaldo = PrefHelper.getSaldo(this)
                val newSaldo = currentSaldo + amount

                PrefHelper.saveSaldo(this, newSaldo)
                val formattedAmount = PrefHelper.formatRupiah(amount)
                PrefHelper.addHistory(this, "Top Up: $formattedAmount")

                Toast.makeText(this, "Top Up Berhasil", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Harap isi jumlah top up", Toast.LENGTH_SHORT).show()
            }
        }
    }
}