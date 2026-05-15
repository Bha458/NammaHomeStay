package com.bhavya.nammahomestay

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class GuideActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: HomestayAdapter

    // The master list of Karnataka Homestays
    private val allHomestays = listOf(
        Triple("Mangalore - Panambur Village", "₹1,500", "12.9141,74.8560"),
        Triple("Bangalore - Nandi Hills", "₹2,200", "13.3702,77.6835"),
        Triple("Udupi - Malpe Beach", "₹1,800", "13.3422,74.7032"),
        Triple("Dakshina Kannada - Puttur", "₹1,200", "12.7150,75.2100"),
        Triple("Gokarna - Om Beach", "₹2,000", "14.5320,74.3160"),
        Triple("Mysore - Chamundi Hill Base", "₹1,400", "12.2737,76.6713"),
        Triple("Madikeri - Coorg Estate", "₹2,500", "12.4244,75.7382"),
        Triple("Chikmagalur - Mullayanagiri", "₹2,300", "13.3907,75.7210")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_guide)

        val searchView = findViewById<SearchView>(R.id.searchLocation)
        recyclerView = findViewById(R.id.recyclerViewHomestays)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Initialize adapter with map click logic
        adapter = HomestayAdapter(allHomestays) { coords, name ->
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("geo:$coords?q=$name"))
            intent.setPackage("com.google.android.apps.maps")
            startActivity(intent)
        }
        recyclerView.adapter = adapter

        // Search filtering logic
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?) = false
            override fun onQueryTextChange(newText: String?): Boolean {
                val filtered = allHomestays.filter {
                    it.first.lowercase().contains(newText?.lowercase() ?: "")
                }
                adapter.updateList(filtered)
                return true
            }
        })
    }
}