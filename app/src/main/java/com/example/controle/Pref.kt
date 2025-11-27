package com.example.controle

import android.content.Context

class Pref(context: Context)  {
    val pref = context.getSharedPreferences("counter", Context.MODE_PRIVATE)

    fun save(num: Int){
        pref.edit().putInt("key_counter",num).apply()
    }
    fun get(): Int{
        return pref.getInt("key_counter",0)
    }
}