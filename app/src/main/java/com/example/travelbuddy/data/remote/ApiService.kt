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

    // Atualizado: Aceita token (opcional) para ver visitados
    @GET("countries")
    fun getCountries(@Header("Authorization") token: String?): Call<List<CountryDto>>

    // Novo: Marcar país como visitado
    @POST("countries/visit")
    fun visitCountry(@Header("Authorization") token: String, @Body body: Map<String, Int>): Call<Void>

    @GET("badges")
    fun getBadges(@Header("Authorization") token: String): Call<List<BadgeDto>>
}