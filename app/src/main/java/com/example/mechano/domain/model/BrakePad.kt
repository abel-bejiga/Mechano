package com.example.mechano.domain.model

data class BrakePad(
    override val id: String,
    override val manufacturer: String,
    override val model: String,
    val position: BrakePosition,
    val compound: BrakePadCompound
) : BikeComponent {

    init {
        validateBikeComponent(
            id = id,
            manufacturer = manufacturer,
            model = model
        )
    }
}
