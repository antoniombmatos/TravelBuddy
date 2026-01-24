package com.example.travelbuddy.data.remote

import com.example.travelbuddy.data.remote.model.BadgeDto
import com.example.travelbuddy.data.remote.model.CountryDto
import com.example.travelbuddy.data.remote.model.LoginRequest
import com.example.travelbuddy.data.remote.model.TokenResponse
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST

interface ApiService {

    @POST("auth/login")
    fun login(@Body request: LoginRequest): Call<TokenResponse>

    @POST("auth/register")
    fun register(@Body request: LoginRequest): Call<TokenResponse>

    // Nova rota para ir buscar a lista à tua BD
    @GET("countries")
    fun getCountries(): Call<List<CountryDto>>

    @GET("badges")
    fun getBadges(@Header("Authorization") token: String): Call<List<BadgeDto>>
}