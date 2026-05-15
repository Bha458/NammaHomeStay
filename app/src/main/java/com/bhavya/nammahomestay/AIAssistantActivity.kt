package com.bhavya.nammahomestay

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AIAssistantActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ai_assistant)

        val input = findViewById<EditText>(R.id.etAIInput)
        val output = findViewById<TextView>(R.id.tvAIOutput)
        val btnGenerate = findViewById<Button>(R.id.btnGenerateAI)
        val btnBack = findViewById<Button>(R.id.btnBackFromAI)

        btnGenerate.setOnClickListener {
            val userText = input.text.toString()
            if (userText.isNotEmpty()) {
                // This simulates a Gen AI response for your internship project demo
                output.text = "✨ AI Generated Reply: \n\n\"Namaste! Thank you for your inquiry about our homestay. We would be happy to host you. Our check-in time is flexible, and we can arrange traditional Karnataka meals upon request. Looking forward to your visit!\""
            } else {
                Toast.makeText(this, "Please paste a guest query first", Toast.LENGTH_SHORT).show()
            }
        }

        btnBack.setOnClickListener {
            finish() // Goes back to the Dashboard
        }
    }
}