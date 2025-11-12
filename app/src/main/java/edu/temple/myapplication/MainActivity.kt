package edu.temple.myapplication

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val input = findViewById<EditText>(R.id.editTextNumber)
        val button = findViewById<Button>(R.id.button)

        button.setOnClickListener {
            val text = input.text?.toString()
            val seconds = text.toIntOrNull()

            if (seconds == null || seconds < 0){
                Log.i("MainActivity","Invalid Text")
                input.error = "Please Enter a non-negative Int"
                return@setOnClickListener
            }

            val intent = Intent(this, CountDownService::class.java)
                .putExtra(CountDownService.EXTRA_SECONDS,seconds)
            startService(intent)
        }

    }
}