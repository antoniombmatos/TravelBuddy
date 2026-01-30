package com.example.travelbuddy.data.remote.model

import com.google.gson.annotations.SerializedName

/**
 * BadgeDto
 * Representa uma medalha/conquista vinda da API.
 * * @param isUnlocked Recebe 'Any' para lidar com variações da API (0/1 ou true/false).
 */
data class BadgeDto(
    val id: Int,
    val name: String?,
    val description: String?,
    @SerializedName("icon_type") val iconType: String?,
    @SerializedName("is_unlocked") val isUnlocked: Any?
) {
    /**
     * Helper para converter o campo isUnlocked num Boolean seguro.
     * Resolve problemas de compatibilidade entre Python (0/1) e Kotlin (Boolean).
     */
    fun isUnlockedSafe(): Boolean {
        return when (isUnlocked) {
            is Boolean -> isUnlocked
            is Number -> isUnlocked.toInt() == 1
            else -> false
        }
    }
}