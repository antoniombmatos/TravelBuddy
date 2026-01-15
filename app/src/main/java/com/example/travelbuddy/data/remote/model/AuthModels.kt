package com.example.travelbuddy.data.remote.model

import com.google.gson.annotations.SerializedName

// O pacote que enviamos para o servidor (Login ou Registo)
data class LoginRequest(
    val email: String,
    val password: String
)

// O pacote que recebemos de volta (com o Token)
data class TokenResponse(
    @SerializedName("token") val token: String?,
    @SerializedName("msg") val message: String?
)