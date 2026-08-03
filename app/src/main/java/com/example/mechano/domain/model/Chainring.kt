package com.example.mechano.domain.model

data class Chainring(
    override val id: String,
    override val manufacturer: String,
    override val model: String,
    val teethCount: Int,
    val isAero: Boolean
): BikeComponent {

    init {
        validateBikeComponent(
            id = id,
            manufacturer = manufacturer,
            model = model
        )
        require(teethCount in 20..70) {
            "Chainring Teeth Count should be between 20 and 70"
        }
    }
}