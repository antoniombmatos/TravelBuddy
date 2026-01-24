package com.example.travelbuddy.data.remote.model

import com.google.gson.annotations.SerializedName

data class CountryDto(
    val id: Int,
    val name: String,
    @SerializedName("flag_url") val flagUrl: String,
    val description: String?,
    @SerializedName("is_visited") val isVisited: Boolean? = false // Novo campo
) {
    override fun toString(): String {
        // Mostra um visto se já foi visitado
        return if (isVisited == true) "✅ $name (Visitado)" else "✈️ $name"
    }
}