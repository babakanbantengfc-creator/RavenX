package com.ravenx.turbo

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(60, 120, 60, 60)
            setBackgroundColor(Color.parseColor("#0B0F19"))
        }
        val title = TextView(this).apply {
            text = "RAVENX TURBO"
            textSize = 32f
            setTextColor(Color.parseColor("#00E5FF"))
        }
        val sub = TextView(this).apply {
            text = "Mode Turbo Siap"
            textSize = 18f
            setTextColor(Color.WHITE)
            setPadding(0, 30, 0, 60)
        }
        val btn = Button(this).apply {
            text = "AKTIFKAN TURBO"
            setOnClickListener {
                Toast.makeText(this@MainActivity, "Turbo Aktif!", Toast.LENGTH_SHORT).show()
                sub.text = "Turbo Aktif 🔥"
            }
        }
        layout.addView(title)
        layout.addView(sub)
        layout.addView(btn)
        setContentView(layout)
    }
}
