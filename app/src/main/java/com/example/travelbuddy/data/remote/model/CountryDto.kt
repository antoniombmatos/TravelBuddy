package com.example.travelbuddy.data.remote.model

import com.google.gson.annotations.SerializedName

/**
 * CountryDto
 * Modelo de dados para os países.
 * * @param isVisited Campo calculado na API que indica se o utilizador já visitou este país.
 */
data class CountryDto(
    val id: Int,
    val name: String,
    @SerializedName("flag_url") val flagUrl: String,
    val description: String?,
    @SerializedName("is_visited") val isVisited: Boolean? = false
) {
    // Formatação para exibição simples em listas (Debugging ou ArrayAdapter simples)
    override fun toString(): String {
        return if (isVisited == true) "✅ $name (Visitado)" else "✈️ $name"
    }
}