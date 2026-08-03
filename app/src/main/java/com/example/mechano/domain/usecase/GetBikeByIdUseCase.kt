package com.example.mechano.domain.usecase

import com.example.mechano.domain.model.Bike
import com.example.mechano.domain.repository.BikeRepository

class GetBikeByIdUseCase(
    private val bikeRepository: BikeRepository
) {
    suspend operator fun invoke(id: String): Bike? = bikeRepository.getBikeById(id)
}