package com.jetbrains.kmpapp.screens.detail

import com.jetbrains.kmpapp.data.VictimObject
import com.jetbrains.kmpapp.data.VictimRepository
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.Flow

class DetailViewModel(private val victimRepository: VictimRepository) : ViewModel() {
    fun getObject(objectId: Int): Flow<VictimObject?> =
        victimRepository.getObjectById(objectId)
}
