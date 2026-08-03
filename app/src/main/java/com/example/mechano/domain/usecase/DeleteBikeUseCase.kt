package com.example.mechano.domain.usecase

import com.example.mechano.domain.repository.BikeRepository

class DeleteBikeUseCase(
    private val bikeRepository: BikeRepository
) {
    suspend operator fun invoke(id: String) {
        bikeRepository.deleteBike(id)
    }
}