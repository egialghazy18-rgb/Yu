package com.egiidev.myapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 96, 48, 48)
        }

        val title = TextView(this).apply {
            text = "PEGASUS APP"
            textSize = 22f
        }
        root.addView(title)

        val descView = TextView(this).apply {
            text = "Buatkan aplikasi kalkulator"
            textSize = 14f
            setPadding(0, 24, 0, 24)
        }
        root.addView(descView)

        val input = EditText(this).apply {
            hint = "Masukkan teks di sini"
        }
        root.addView(input)

        val button = Button(this).apply {
            text = "JALANKAN"
        }
        root.addView(button)

        val result = TextView(this).apply {
            text = "Hasil akan muncul di sini"
            textSize = 16f
            setPadding(0, 24, 0, 0)
        }
        root.addView(result)

        button.setOnClickListener {
            val v = input.text?.toString().orEmpty()
            if (v.isBlank()) {
                Toast.makeText(this, "Teks kosong", Toast.LENGTH_SHORT).show()
            } else {
                result.text = "Kamu mengetik: " + v
                Toast.makeText(this, "Berhasil diproses", Toast.LENGTH_SHORT).show()
            }
        }

        val scroll = ScrollView(this)
        scroll.addView(root)
        setContentView(scroll)
    }
}
