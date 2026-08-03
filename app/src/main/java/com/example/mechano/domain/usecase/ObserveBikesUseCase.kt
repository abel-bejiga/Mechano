package com.example.mechano.domain.usecase

import com.example.mechano.domain.model.Bike
import com.example.mechano.domain.repository.BikeRepository
import kotlinx.coroutines.flow.Flow

class ObserveBikesUseCase(
    private val bikeRepository: BikeRepository
) {
    operator fun invoke(): Flow<List<Bike>> = bikeRepository.observeBikes()
}