package com.jetbrains.kmpapp.data

import kmp_app_template.composeapp.generated.resources.Res // Note: prefix depends on your project name
import kotlinx.serialization.json.Json
import org.jetbrains.compose.resources.ExperimentalResourceApi

interface HazardApi {
    suspend fun getData(): List<HazardObject>
}

class LocalHazardApi : HazardApi {

    @OptIn(ExperimentalResourceApi::class)
    override suspend fun getData(): List<HazardObject> {
        return try {
            // 1. Read the file bytes from the resources folder
            val hazardBytes = Res.readBytes("files/envHazard.json")

            // 2. Convert bytes to String
            val hazardjsonString = hazardBytes.decodeToString()


            // 3. Parse the JSON string into your Kotlin objects
            Json { ignoreUnknownKeys = true }.decodeFromString<List<HazardObject>>(hazardjsonString)

        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }
}