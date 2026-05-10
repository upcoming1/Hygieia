package com.jetbrains.kmpapp.data

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class HazardRepository(
    private val hazardApi: HazardApi,
    private val hazardStorage: HazardStorage,
) {
    private val scope = CoroutineScope(SupervisorJob())

    fun initialize() {
        scope.launch {
            refresh()
        }
    }

    suspend fun refresh() {
        hazardStorage.saveObjects(hazardApi.getData())
    }

    fun getObjects(): Flow<List<HazardObject>> = hazardStorage.getObjects()

    fun getObjectById(objectId: Int): Flow<HazardObject?> = hazardStorage.getObjectById(objectId)
}
