package com.bhavya.nammahomestay

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class HomestayAdapter(
    private var list: List<Triple<String, String, String>>,
    private val onMapClick: (String, String) -> Unit
) : RecyclerView.Adapter<HomestayAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tvPlaceName)
        val tvRate: TextView = view.findViewById(R.id.tvRate)
        val btnMap: Button = view.findViewById(R.id.btnViewMap)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_homestay, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val (name, rate, coords) = list[position]

        holder.tvName.text = name
        holder.tvName.setTextColor(Color.parseColor("#2E7D32")) // GREEN

        holder.tvRate.text = "Rate: $rate / night"
        holder.tvRate.setTextColor(Color.parseColor("#E91E63")) // PINK

        holder.btnMap.setBackgroundColor(Color.parseColor("#673AB7")) // PURPLE
        holder.btnMap.setOnClickListener { onMapClick(coords, name) }
    }

    override fun getItemCount() = list.size

    fun updateList(newList: List<Triple<String, String, String>>) {
        list = newList
        notifyDataSetChanged()
    }
}