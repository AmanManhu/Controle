package com.example.controle.data

import android.content.Context

class Pref(context: Context) {

    private val prefs = context.getSharedPreferences("counter_prefs", Context.MODE_PRIVATE)

    fun getCounterValue(): Int {
        return prefs.getInt("key_counter", 0)
    }

    fun saveCounterValue(value: Int) {
        prefs.edit().putInt("key_counter", value).apply()
    }
}