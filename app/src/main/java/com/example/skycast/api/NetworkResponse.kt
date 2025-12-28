package com.example.skycast.api

sealed class NetworkResponse <out T>{
    // T refers here for WeatherModel
    data class Success<out T>(val data:T): NetworkResponse<T>()
    data class Error(val message:String): NetworkResponse<Nothing>()
    object Loading:NetworkResponse<Nothing>()
}