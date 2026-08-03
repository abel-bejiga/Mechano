package com.example.mechano.domain.repository

import com.example.mechano.domain.model.Bike
import kotlinx.coroutines.flow.Flow

interface BikeRepository {
    fun observeBikes(): Flow<List<Bike>>
    suspend fun getBikeById(id: String): Bike?
    suspend fun saveBike(bike: Bike)
    suspend fun deleteBike(id: String)
}