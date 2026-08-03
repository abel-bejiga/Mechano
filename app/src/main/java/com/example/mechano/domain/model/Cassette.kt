package com.example.mechano.domain.model

data class Cassette(
    override val id: String,
    override val manufacturer: String,
    override val model: String,
    val speedCount: Int,
    val smallestCogTeeth: Int,
    val largestCogTeeth: Int
) : BikeComponent {
    init {
        validateBikeComponent(
            id = id,
            manufacturer = manufacturer,
            model = model
        )
        require(speedCount in 1..13) {
            "Speed Count must be between 1 and 13"
        }
        require(smallestCogTeeth > 0) {
            "Smallest Cog Teeth must be more than 0"
        }
        require(largestCogTeeth > smallestCogTeeth) {
            "Largest Cog Teeth must be greater than Smallest Cog Teeth"
        }
    }

}