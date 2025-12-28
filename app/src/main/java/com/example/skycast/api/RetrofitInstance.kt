package com.example.skycast.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {


    /* RetrofitInstance is responsible for creating and configuring Retrofit,
    which knows how to call the Weather API and convert JSON into Kotlin objects using Gson.        */

    private const val baseUrl="https://api.weatherapi.com"

    private fun getInstance(): Retrofit{
        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val weatherApi: WeatherApi= getInstance().create(WeatherApi::class.java)
}