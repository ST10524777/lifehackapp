package com.example.lifehackapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val tag = "MainActivity"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        Log.i(tag, "Welcome screen launched")

        val btnStart = findViewById<Button>(R.id.btnStart)

        btnStart.setOnClickListener {
            Log.d(tag, "Start button clicked — launching QuestionActivity")
            val intent = Intent(this, QuestionActivity::class.java)
            startActivity(intent)
        }
    }
}