package com.example.travelbuddy.data.remote

import com.example.travelbuddy.data.remote.model.LoginRequest
import com.example.travelbuddy.data.remote.model.TokenResponse
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {

    // Pedido de Login
    @POST("auth/login")
    fun login(@Body request: LoginRequest): Call<TokenResponse>

    // Pedido de Registo
    @POST("auth/register")
    fun register(@Body request: LoginRequest): Call<TokenResponse>
}