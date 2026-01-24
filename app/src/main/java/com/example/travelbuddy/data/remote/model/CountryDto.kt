package com.example.travelbuddy.data.remote.model

import com.google.gson.annotations.SerializedName

data class CountryDto(
    val id: Int,
    val name: String,
    @SerializedName("flag_url") val flagUrl: String, // O SerializedName mapeia o snake_case do Python para camelCase do Kotlin
    val description: String?
) {
    // Para facilitar mostrar na lista simples, se usares ArrayAdapter padrão
    override fun toString(): String {
        return name
    }
}