package com.jetbrains.kmpapp.data

import kotlinx.serialization.Serializable

@Serializable
data class KitObject(
    val kitID: Int,
    val type: String, // "First Aid" or "AED"
    val xLoc: Float,
    val yLoc: Float,
    val color: String = "Red"
)
