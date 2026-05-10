package com.jetbrains.kmpapp.data

import kotlinx.serialization.Serializable

@Serializable
data class VictimObject(
    val victimID: Int,
    val color: String,
    val status: String,
    val timesinceTagging: Double, //minutes
    val xLoc: Float,
    val yLoc: Float,
    val ageDemographic: String,
    val membersonSite: String

)
