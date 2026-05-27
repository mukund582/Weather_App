package com.example.weather_app

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.weather_app.databinding.ActivityMainBinding
import com.example.weather_app.model.WeatherResponse
import com.example.weather_app.network.RetrofitInstance
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val apiKey = "22069b2f4212200a2d75f8b5e9f49f69"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSearch.setOnClickListener {

            val city = binding.etCity.text.toString()

            if(city.isNotEmpty()){
                getWeather(city)
            }
        }
    }

    private fun getWeather(city: String){

        RetrofitInstance.api.getWeather(
            city,
            apiKey,
            "metric"
        ).enqueue(object : Callback<WeatherResponse>{

            override fun onResponse(
                call: Call<WeatherResponse>,
                response: Response<WeatherResponse>
            ) {

                if(response.isSuccessful){

                    val data = response.body()

                    binding.tvCity.text = data?.name
                    binding.tvTemp.text =
                        "Temperature: ${data?.main?.temp}°C"

                    binding.tvHumidity.text =
                        "Humidity: ${data?.main?.humidity}%"

                    binding.tvWind.text =
                        "Wind Speed: ${data?.wind?.speed} m/s"

                    binding.tvCondition.text =
                        data?.weather?.get(0)?.description

                }else{
                    Toast.makeText(
                        this@MainActivity,
                        "City not found",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }

            override fun onFailure(
                call: Call<WeatherResponse>,
                t: Throwable
            ) {

                Toast.makeText(
                    this@MainActivity,
                    t.message,
                    Toast.LENGTH_SHORT
                ).show()
            }
        })
    }
}