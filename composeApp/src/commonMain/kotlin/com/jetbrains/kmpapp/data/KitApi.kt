package com.jetbrains.kmpapp.data

import kmp_app_template.composeapp.generated.resources.Res
import kotlinx.serialization.json.Json
import org.jetbrains.compose.resources.ExperimentalResourceApi

interface KitApi {
    suspend fun getData(): List<KitObject>
}

class LocalKitApi : KitApi {

    @OptIn(ExperimentalResourceApi::class)
    override suspend fun getData(): List<KitObject> {
        return try {
            val kitBytes = Res.readBytes("files/kitList.json")
            val kitJsonString = kitBytes.decodeToString()
            Json { ignoreUnknownKeys = true }.decodeFromString<List<KitObject>>(kitJsonString)
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }
}
