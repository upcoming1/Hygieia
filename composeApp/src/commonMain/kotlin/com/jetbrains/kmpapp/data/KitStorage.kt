package com.jetbrains.kmpapp.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

interface KitStorage {
    suspend fun saveObjects(newObjects: List<KitObject>)
    fun getObjectById(objectId: Int): Flow<KitObject?>
    fun getObjects(): Flow<List<KitObject>>
}

class InMemoryKitStorage : KitStorage {
    private val storedObjects = MutableStateFlow(emptyList<KitObject>())

    override suspend fun saveObjects(newObjects: List<KitObject>) {
        storedObjects.value = newObjects
    }

    override fun getObjectById(kitId: Int): Flow<KitObject?> {
        return storedObjects.map { objects ->
            objects.find { it.kitID == kitId }
        }
    }

    override fun getObjects(): Flow<List<KitObject>> = storedObjects
}
