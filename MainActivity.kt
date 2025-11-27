package com.example.ca

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val btn = findViewById<Button>(R.id.btn)
        val etCC = findViewById<EditText>(R.id.etCC)
        val etCA = findViewById<EditText>(R.id.etCA)

        btn.setOnClickListener {
            val ccText = etCC.text.toString()
            val caText = etCA.text.toString()

            val cc = ccText.toInt()
            val ca = caText.toInt()

            if ((ca.toFloat() / cc.toFloat()) * 100 >= 75) {
                Toast.makeText(
                    this,
                    "Eligible!  ",
                    Toast.LENGTH_LONG
                ).show()
            } else {
                Toast.makeText(
                    this,
                    "Not Eligible! ",
                    Toast.LENGTH_LONG
                ).show()
            }

        }
    }
}
