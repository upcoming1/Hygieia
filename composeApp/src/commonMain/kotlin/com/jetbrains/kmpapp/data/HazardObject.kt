package com.jetbrains.kmpapp.data

import kotlinx.serialization.Serializable

@Serializable
data class HazardObject(
    val hazardID: Int,
    val hazardType: String,
    val color: String,
    val xLoc: Float,
    val yLoc: Float,
)