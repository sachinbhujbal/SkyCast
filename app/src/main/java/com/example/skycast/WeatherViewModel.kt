package com.example.skycast

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.skycast.api.Constant
import com.example.skycast.api.NetworkResponse
import com.example.skycast.api.RetrofitInstance
import com.example.skycast.api.WeatherModel
import kotlinx.coroutines.launch

class WeatherViewModel: ViewModel() {

    private val weatherApi= RetrofitInstance.weatherApi
    private val _weatherResult = MutableLiveData<NetworkResponse<WeatherModel>>()
    // means UI can only read the data by LiveData but not write
    val weatherResult:LiveData<NetworkResponse<WeatherModel>>get()=_weatherResult


    fun getData(city: String){

        viewModelScope.launch {
            _weatherResult.value= NetworkResponse.Loading
            try {
                val response=weatherApi.getWeather(Constant.apiKey,city)
                if(response.isSuccessful){
                    response.body()?.let {
                        _weatherResult.value= NetworkResponse.Success(it)
                    }
                }else{
                    _weatherResult.value= NetworkResponse.Error("Failed to load data")
                }
            }catch (e: Exception){
                _weatherResult.value= NetworkResponse.Error(e.message ?: "Unknown error")
            }
        }
    }
}