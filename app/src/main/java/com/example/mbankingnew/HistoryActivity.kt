package com.example.mbankingnew

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HistoryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)

        val historyList = PrefHelper.getHistory(this)
        val data = historyList.map { historyStr ->
            // Assuming history string format is "Type: Detail" or similar
            // For simplicity, let's put the whole string in 'item' or split it
            val parts = historyStr.split(": ")
            if (parts.size == 2) {
                HistoryModel(parts[0], parts[1])
            } else {
                HistoryModel("Transaksi", historyStr)
            }
        }.reversed() // Show newest first

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = HistoryAdapter(data)
    }
}