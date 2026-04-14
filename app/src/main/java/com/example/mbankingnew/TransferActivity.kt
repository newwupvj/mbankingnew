package com.example.mbankingnew

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class TransferActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_transfer)

        val etDestination = findViewById<EditText>(R.id.etDestination)
        val etAmount = findViewById<EditText>(R.id.etAmount)
        val btnSubmit = findViewById<Button>(R.id.btnSubmitTransfer)

        btnSubmit.setOnClickListener {
            val dest = etDestination.text.toString()
            val amountStr = etAmount.text.toString()

            if (dest.isNotEmpty() && amountStr.isNotEmpty()) {
                val amount = amountStr.toInt()
                val currentSaldo = PrefHelper.getSaldo(this)

                if (currentSaldo >= amount) {
                    val newSaldo = currentSaldo - amount
                    PrefHelper.saveSaldo(this, newSaldo)
                    val formattedAmount = PrefHelper.formatRupiah(amount)
                    PrefHelper.addHistory(this, "Transfer ke $dest: $formattedAmount")
                    
                    Toast.makeText(this, "Transfer Berhasil", Toast.LENGTH_SHORT).show()
                    finish()
                } else {
                    Toast.makeText(this, "Saldo tidak cukup", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Harap isi semua bidang", Toast.LENGTH_SHORT).show()
            }
        }
    }
}