package com.jetbrains.kmpapp.data

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class KitRepository(
    private val kitApi: KitApi,
    private val kitStorage: KitStorage,
) {
    private val scope = CoroutineScope(SupervisorJob())

    fun initialize() {
        scope.launch {
            refresh()
        }
    }

    suspend fun refresh() {
        kitStorage.saveObjects(kitApi.getData())
    }

    fun getObjects(): Flow<List<KitObject>> = kitStorage.getObjects()

    fun getObjectById(objectId: Int): Flow<KitObject?> = kitStorage.getObjectById(objectId)
}
