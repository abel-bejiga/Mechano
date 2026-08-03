package com.example.mechano.domain.usecase

import com.example.mechano.domain.model.Bike
import com.example.mechano.domain.repository.BikeRepository

class SaveBikeUseCase(
    private val bikeRepository: BikeRepository
) {
    suspend operator fun invoke(bike: Bike) {
        bikeRepository.saveBike(bike)
    }/*
    * Using operator fun invoke lets us call the object like a function:
    saveBikeUseCase(bike)
    instead of:
    saveBikeUseCase.execute(bike)
    * */
}