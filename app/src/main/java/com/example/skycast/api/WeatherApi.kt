package com.example.skycast.api

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApi {

    // this is MODEL layer
    
    @GET("/v1/current.json")
    suspend fun getWeather(
        @Query("key")apiKey: String,
        @Query("q")city: String
    ): Response<WeatherModel>
}