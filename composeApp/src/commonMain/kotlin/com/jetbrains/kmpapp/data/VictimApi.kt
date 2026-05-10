package com.jetbrains.kmpapp.data

import kmp_app_template.composeapp.generated.resources.Res // Note: prefix depends on your project name
import kotlinx.serialization.json.Json
import org.jetbrains.compose.resources.ExperimentalResourceApi

interface VictimApi {
    suspend fun getData(): List<VictimObject>
}

class LocalVictimApi : VictimApi {

    @OptIn(ExperimentalResourceApi::class)
    override suspend fun getData(): List<VictimObject> {
        return try {
            // 1. Read the file bytes from the resources folder
            val victimBytes = Res.readBytes("files/victimList.json")

            // 2. Convert bytes to String
            val victimjsonString = victimBytes.decodeToString()


            // 3. Parse the JSON string into your Kotlin objects
            Json { ignoreUnknownKeys = true }.decodeFromString<List<VictimObject>>(victimjsonString)

        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }
}