package com.bhavya.nammahomestay

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class BookingActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_booking)

        val nameField = findViewById<EditText>(R.id.etGuestName)
        val mobileField = findViewById<EditText>(R.id.etMobile)
        val checkInField = findViewById<EditText>(R.id.etCheckIn)
        val checkOutField = findViewById<EditText>(R.id.etCheckOut)
        val bookingList = findViewById<TextView>(R.id.tvBookingList)

        val btnBook = findViewById<Button>(R.id.btnConfirmBooking)
        val btnDashboard = findViewById<Button>(R.id.btnBackToDashboard)

        btnBook.setOnClickListener {
            val name = nameField.text.toString()
            val mobile = mobileField.text.toString()

            if (name.isNotEmpty() && mobile.isNotEmpty()) {
                val newEntry = "GUEST: $name\nPHONE: $mobile\nDATES: ${checkInField.text} to ${checkOutField.text}\n\n"

                // Add to the list
                if (bookingList.text == "No bookings yet.") {
                    bookingList.text = newEntry
                } else {
                    bookingList.append(newEntry)
                }

                Toast.makeText(this, "Booking Successful!", Toast.LENGTH_SHORT).show()

                // Clear fields
                nameField.text.clear()
                mobileField.text.clear()
            } else {
                Toast.makeText(this, "Please enter all details", Toast.LENGTH_SHORT).show()
            }
        }

        btnDashboard.setOnClickListener {
            finish() // Closes this page and goes back to Dashboard
        }
    }
}