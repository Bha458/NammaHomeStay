package com.bhavya.nammahomestay

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SavedFeaturesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_saved_features)

        val tvDish = findViewById<TextView>(R.id.tvSavedDish)
        val tvClean = findViewById<TextView>(R.id.tvCleanStatus)
        val tvReady = findViewById<TextView>(R.id.tvReadyStatus)

        // Fetch data from the "NammaHomeStayPrefs" file
        val prefs = getSharedPreferences("NammaHomeStayPrefs", Context.MODE_PRIVATE)

        val savedDish = prefs.getString("dish_name", "No dish uploaded")
        val isClean = prefs.getBoolean("is_clean", false)
        val isReady = prefs.getBoolean("is_ready", false)

        // Update the UI text
        tvDish.text = savedDish
        tvClean.text = if (isClean) "✅ Home is Cleaned" else "❌ Cleaning Pending"
        tvReady.text = if (isReady) "✅ Guest Room Ready" else "❌ Setup Pending"
    }

    // This makes the "Back" button work
    fun finishActivity(view: View) {
        finish()
    }
}