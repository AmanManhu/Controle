package com.example.controle

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.controle.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var counter = 0
    private var isIncrementMode = true
    private lateinit var pref: Pref

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        pref = Pref(this)
        counter = pref.get()

        with(binding) {
            counterTextView.text = counter.toString()
            button.text = "+"

            button.setOnClickListener {
                if (isIncrementMode) {
                    if (counter < 10) {
                        counter++
                       counterTextView.text = counter.toString()
                     button.text = "+"

                    }
                    if (counter == 10) {
                        isIncrementMode = false
                            button.text = "-"

                    }
                } else {
                    if (counter > 0) {
                        counter--
                        counterTextView.text = counter.toString()
                    }
                    if (counter == 0) {
                        isIncrementMode = true
                        button.text = "+"

                    }
                }
                    counterTextView.text = counter.toString()
                    pref.save(counter)


            }
        }
    }

}