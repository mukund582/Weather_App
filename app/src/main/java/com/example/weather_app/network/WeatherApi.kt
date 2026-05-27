package com.example.weather_app.network

import com.example.weather_app.model.WeatherResponse
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApi {

    @GET("weather")
    fun getWeather(

        @Query("q")
        city: String,

        @Query("appid")
        apiKey: String,

        @Query("units")
        units: String

    ): Call<WeatherResponse>
}