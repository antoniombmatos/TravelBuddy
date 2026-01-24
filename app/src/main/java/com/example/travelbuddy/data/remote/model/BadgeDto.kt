package com.example.travelbuddy.data.remote.model

import com.google.gson.annotations.SerializedName

data class BadgeDto(
    val id: Int,
    val name: String,
    val description: String,
    @SerializedName("icon_type") val iconType: String,
    @SerializedName("is_unlocked") val isUnlocked: Boolean
)