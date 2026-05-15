package com.bhavya.nammahomestay

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class HomeProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home_profile)

        // Find the views - These match the red IDs in your screenshot
        val checkboxClean = findViewById<CheckBox>(R.id.cbCleanliness)
        val checkboxReady = findViewById<CheckBox>(R.id.cbGuestReady)
        val btnVerify = findViewById<Button>(R.id.btnVerifySave)

        btnVerify.setOnClickListener {
            // Save verification status to SharedPreferences
            val prefs = getSharedPreferences("NammaHomeStayPrefs", Context.MODE_PRIVATE)
            prefs.edit()
                .putBoolean("is_clean", checkboxClean.isChecked)
                .putBoolean("is_ready", checkboxReady.isChecked)
                .apply()

            Toast.makeText(this, "Home Verification Saved!", Toast.LENGTH_SHORT).show()

            // Returns to the Dashboard
            finish()
        }
    }
}