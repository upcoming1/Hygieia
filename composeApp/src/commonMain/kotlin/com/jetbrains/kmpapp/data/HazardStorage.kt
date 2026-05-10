package com.jetbrains.kmpapp.data


import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

interface HazardStorage {
    suspend fun saveObjects(newObjects: List<HazardObject>)

    fun getObjectById(objectId: Int): Flow<HazardObject?>

    fun getObjects(): Flow<List<HazardObject>>
}

class InMemoryHazardStorage : HazardStorage {
    private val storedObjects = MutableStateFlow(emptyList<HazardObject>())

    override suspend fun saveObjects(newObjects: List<HazardObject>) {
        storedObjects.value = newObjects
    }

    override fun getObjectById(hazardId: Int): Flow<HazardObject?> {
        return storedObjects.map { objects ->
            objects.find { it.hazardID == hazardId }
        }
    }

    override fun getObjects(): Flow<List<HazardObject>> = storedObjects
}
