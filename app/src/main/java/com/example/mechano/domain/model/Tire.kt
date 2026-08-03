package com.example.mechano.domain.model

data class Tire(
    override val id: String,
    override val manufacturer: String,
    override val model: String,
    val widthMm: Int,
    val isTubeless: Boolean
): BikeComponent {
    init {
        validateBikeComponent(
            id = id,
            manufacturer = manufacturer,
            model = model
        )
        require(widthMm in 18..100) {
            "Tire width should be between 18 and 100 mm"
        }
    }
}
