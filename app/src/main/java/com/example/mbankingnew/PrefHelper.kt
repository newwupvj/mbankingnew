package com.example.mbankingnew

import android.content.Context
import java.text.NumberFormat
import java.util.*

object PrefHelper {
    private const val PREF_NAME = "mbanking_pref"

    fun formatRupiah(number: Int): String {
        val localeID = Locale("in", "ID")
        val numberFormat = NumberFormat.getCurrencyInstance(localeID)
        return numberFormat.format(number.toDouble()).replace("Rp", "Rp ")
    }

    fun saveSaldo(context: Context, saldo: Int) {
        val pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        pref.edit().putInt("saldo", saldo).apply()
    }

    fun getSaldo(context: Context): Int {
        val pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return pref.getInt("saldo", 1000000)
    }

    fun saveUser(context: Context, name: String) {
        val pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        pref.edit().putString("username", name).apply()
    }

    fun getUser(context: Context): String {
        val pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return pref.getString("username", "User") ?: "User"
    }

    fun addHistory(context: Context, text: String) {
        val pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val old = pref.getString("history", "") ?: ""
        pref.edit().putString("history", "$old\n$text").apply()
    }

    fun getHistory(context: Context): List<String> {
        val pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val data = pref.getString("history", "") ?: ""
        return data.split("\n").filter { it.isNotEmpty() }
    }
}