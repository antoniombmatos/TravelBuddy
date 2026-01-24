package com.example.travelbuddy.data.remote.model

import com.google.gson.annotations.SerializedName

data class BadgeDto(
    val id: Int,
    val name: String?,        // ? significa que pode vir null
    val description: String?, // ? significa que pode vir null
    @SerializedName("icon_type") val iconType: String?,
    @SerializedName("is_unlocked") val isUnlocked: Any? // Truque: Recebe Qualquer coisa (0, 1, true, false)
) {
    // Função auxiliar para converter o "Any" num Boolean seguro
    fun isUnlockedSafe(): Boolean {
        return when (isUnlocked) {
            is Boolean -> isUnlocked
            is Number -> isUnlocked.toInt() == 1 // Se for 1 é true, 0 é false
            else -> false
        }
    }
}