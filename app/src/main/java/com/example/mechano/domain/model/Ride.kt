package com.example.mechano.domain.model

data class Ride(
    val id: String,
    val bikeId: String,
    val distanceMiles: Double,
    val durationSeconds: Long,
    val startedAtMillis: Long,
    val condition: RideCondition,
    val elevationFeet: Double? = null,
    val averagePowerWatts: Int? = null
) {

    init {
        require(id.isNotBlank()) {
            "Id cannot be blank"
        }
        require(bikeId.isNotBlank()) {
            "Bike ID cannot be blank"
        }
        require(distanceMiles > 0) {
            "Distance must be greater than 0"
        }
        require(durationSeconds > 0) {
            "Duration must be greater than 0"
        }
        require(startedAtMillis > 0) {
            "Starting time must be greater than 0"
        }
        require(
            elevationFeet == null || elevationFeet >= 0.0
        ) {
            "Elevation cannot be negative"
        }
        require(
            averagePowerWatts == null || averagePowerWatts >= 0
        ) {
            "Average power cannot be negative"
        }
    }
}