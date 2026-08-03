package com.example.mechano.domain.model

data class ComponentInstallation(
    val id: String,
    val bikeId: String,
    val component: BikeComponent,
    val installedAtMillis: Long,
    val removedAtMillis: Long? = null,
    val startingDistanceMiles: Double = 0.0
) {

    val isActive: Boolean = removedAtMillis == null

    init {
        require(id.isNotBlank()) {
            "Id cannot be blank"
        }
        require(bikeId.isNotBlank()) {
            "Bike ID cannot be blank"
        }
        require(installedAtMillis > 0) {
            "Installed date must be greater than  0"
        }
        require(startingDistanceMiles >= 0) {
            "Starting Distance Miles cannot be negative"
        }
        require(removedAtMillis == null || removedAtMillis >= installedAtMillis) {
            "Removed date cannot be earlier than installed date"
        }
    }


}