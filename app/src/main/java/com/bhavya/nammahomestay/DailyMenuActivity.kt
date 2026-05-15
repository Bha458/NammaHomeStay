package com.bhavya.nammahomestay

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class DailyMenuActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_daily_menu)

        // Linking the UI elements to the IDs defined in the XML above
        val editTextDish = findViewById<EditText>(R.id.etDishName)
        val btnSave = findViewById<Button>(R.id.btnSaveMenu)

        btnSave.setOnClickListener {
            val dishName = editTextDish.text.toString()

            if (dishName.isNotEmpty()) {
                // Storing the data locally using SharedPreferences
                val prefs = getSharedPreferences("NammaHomeStayPrefs", Context.MODE_PRIVATE)
                prefs.edit().putString("dish_name", dishName).apply()

                Toast.makeText(this, "Dish Saved: $dishName", Toast.LENGTH_SHORT).show()

                // Return to the DashboardActivity after saving
                finish()
            } else {
                // Validation to ensure the user entered a name
                Toast.makeText(this, "Please enter a dish name", Toast.LENGTH_SHORT).show()
            }
        }
    }
}