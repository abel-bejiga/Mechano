package com.example.mechano.domain.model

data class Chain(
    override val id: String,
    override val manufacturer: String,
    override val model: String,
    val speedCount: Int,
    val isFlatTop: Boolean
    ): BikeComponent {

    init {
        validateBikeComponent(
            id = id,
            manufacturer = manufacturer,
            model = model
        )
        require(speedCount in 1..13) {
            "Speed Count must be between 1 and 13"
        }
    }
}