package com.example.weatherapp

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val cityEditText = findViewById<EditText>(R.id.cityEditText)
        val searchButton = findViewById<Button>(R.id.searchButton)
        val resultTextView = findViewById<TextView>(R.id.resultTextView)

        searchButton.setOnClickListener {

            val city = cityEditText.text.toString()

            if (city.isEmpty()) {
                cityEditText.error = "Enter City"
                return@setOnClickListener
            }

            val apiKey = "e21b2487bc57bdcb958a855914c0d023" // 🔥 Replace with your key

            lifecycleScope.launch {

                try {

                    val weatherResponse =
                        RetrofitInstance.api.getWeather(city, apiKey)

                    resultTextView.text =
                        "🌡 Temperature: ${weatherResponse.main.temp}°C\n" +
                                "☁ Description: ${weatherResponse.weather[0].description}"
                    // ✅ Forecast API Call
                    val forecastResponse =
                        RetrofitInstance.api.getForecast(city, apiKey)

// ✅ Set Adapter
                    val recyclerView =
                        findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.forecastRecyclerView)

                    recyclerView.layoutManager =
                        androidx.recyclerview.widget.LinearLayoutManager(this@MainActivity)

                    recyclerView.adapter =
                        ForecastAdapter(forecastResponse.list.take(5))

                } catch (e: Exception) {

                    resultTextView.text = "Error: ${e.message}"
                }
            }
        }
    }
}
