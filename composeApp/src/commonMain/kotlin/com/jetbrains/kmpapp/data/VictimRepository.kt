package com.jetbrains.kmpapp.data

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class VictimRepository(
    private val victimApi: VictimApi,
    private val victimStorage: VictimStorage,
) {
    private val scope = CoroutineScope(SupervisorJob())

    fun initialize() {
        scope.launch {
            refresh()
        }
    }

    suspend fun refresh() {
        victimStorage.saveObjects(victimApi.getData())
    }

    fun getObjects(): Flow<List<VictimObject>> = victimStorage.getObjects()

    fun getObjectById(objectId: Int): Flow<VictimObject?> = victimStorage.getObjectById(objectId)
}
