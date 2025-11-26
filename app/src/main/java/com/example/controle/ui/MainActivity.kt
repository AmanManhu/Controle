package com.example.controle.ui

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.controle.data.Pref
import com.example.controle.R

class MainActivity : AppCompatActivity() {

    private lateinit var button: Button
    private lateinit var delete: Button
    private lateinit var textView: TextView
    private lateinit var pref: Pref
    private var counter = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        pref = Pref(this)

        button = findViewById(R.id.button)
        textView = findViewById(R.id.counterTextView)
        delete = findViewById(R.id.button_delete)

        loadCounterValue()
        setupClickListeners()
    }

    private fun loadCounterValue() {
        counter = pref.getCounterValue()
        textView.text = counter.toString()
    }

    private fun setupClickListeners() {
        button.setOnClickListener {
            counter++
            textView.text = counter.toString()
            pref.saveCounterValue(counter)
        }

        delete.setOnClickListener {
            counter = 0
            textView.text = counter.toString()
            pref.saveCounterValue(counter)
        }
    }
}