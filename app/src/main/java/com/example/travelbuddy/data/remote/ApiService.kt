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

/**
 * ApiService
 * Interface que define os endpoints da API REST.
 * O Retrofit usa esta interface para gerar o código de rede.
 */
interface ApiService {

    // Autenticação: Login
    @POST("auth/login")
    fun login(@Body request: LoginRequest): Call<TokenResponse>

    // Autenticação: Registo de nova conta
    @POST("auth/register")
    fun register(@Body request: LoginRequest): Call<TokenResponse>

    // Obter lista de países (com indicação de visitado se o token for enviado)
    @GET("countries")
    fun getCountries(@Header("Authorization") token: String?): Call<List<CountryDto>>

    // Marcar um país como visitado (Check-in)
    @POST("countries/visit")
    fun visitCountry(@Header("Authorization") token: String, @Body body: Map<String, Int>): Call<Void>

    // Obter conquistas (badges) do utilizador
    @GET("badges")
    fun getBadges(@Header("Authorization") token: String): Call<List<BadgeDto>>
}