package com.jetbrains.kmpapp.data


import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

interface VictimStorage {
    suspend fun saveObjects(newObjects: List<VictimObject>)

    fun getObjectById(objectId: Int): Flow<VictimObject?>

    fun getObjects(): Flow<List<VictimObject>>
}

class InMemoryVictimStorage : VictimStorage {
    private val storedObjects = MutableStateFlow(emptyList<VictimObject>())

    override suspend fun saveObjects(newObjects: List<VictimObject>) {
        storedObjects.value = newObjects
    }

    override fun getObjectById(victimId: Int): Flow<VictimObject?> {
        return storedObjects.map { objects ->
            objects.find { it.victimID == victimId }
        }
    }

    override fun getObjects(): Flow<List<VictimObject>> = storedObjects
}
