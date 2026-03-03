package com.example.weatherapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ForecastAdapter(private val forecastList: List<ForecastItem>) :
    RecyclerView.Adapter<ForecastAdapter.ForecastViewHolder>() {

    // ✅ ViewHolder
    class ForecastViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val dateText: TextView = itemView.findViewById(R.id.dateText)
        val tempText: TextView = itemView.findViewById(R.id.tempText)
    }

    // ✅ Inflate layout
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ForecastViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.forecast_item, parent, false)

        return ForecastViewHolder(view)
    }

    // ✅ Bind data
    override fun onBindViewHolder(holder: ForecastViewHolder, position: Int) {

        val item = forecastList[position]

        holder.dateText.text = item.dt_txt
        holder.tempText.text = "Temp: ${item.main.temp}°C"
    }

    // ✅ Item count
    override fun getItemCount(): Int {
        return forecastList.size
    }
}