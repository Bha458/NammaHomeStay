package com.bhavya.nammahomestay

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.card.MaterialCardView

class DashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        // Setup all cards shown in your screenshot
        setupCard(R.id.cardMenu, DailyMenuActivity::class.java)
        setupCard(R.id.cardProfile, HomeProfileActivity::class.java)
        setupCard(R.id.cardInquiry, InquiryActivity::class.java)
        setupCard(R.id.cardGuide, GuideActivity::class.java)
        setupCard(R.id.cardEarnings, EarningsActivity::class.java)
        setupCard(R.id.cardBooking, BookingActivity::class.java)

        // Don't forget your new features!
        setupCard(R.id.cardAI, AIAssistantActivity::class.java)
        setupCard(R.id.cardSaved, SavedFeaturesActivity::class.java)
    }

    private fun <T> setupCard(id: Int, activityClass: Class<T>) {
        findViewById<MaterialCardView>(id).setOnClickListener {
            startActivity(Intent(this, activityClass))
        }
    }
}