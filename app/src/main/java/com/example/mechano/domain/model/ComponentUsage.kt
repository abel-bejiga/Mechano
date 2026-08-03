package com.example.mechano.domain.model

data class ComponentUsage(
    val installationId: String,
    val totalDistanceMiles: Double,
    val wetDistanceMiles: Double,
    val muddyDistanceMiles: Double,
    val rideCount: Int
) {
    init {
        require(installationId.isNotBlank()) {
            "Installation ID cannot be blank"
        }
        require(totalDistanceMiles >= 0) {
            "Total Distance must be 0 or more"
        }
        require(rideCount >= 0) {
            "Ride count should be 0 or more"
        }
        require(wetDistanceMiles >= 0) {
            "Wet distance must be 0 or more"
        }
        require(muddyDistanceMiles >= 0) {
            "Muddy distance must be 0 or more"
        }
        require(wetDistanceMiles <= totalDistanceMiles) {
            "Wet distance cannot exceed total distance"
        }
        require(muddyDistanceMiles <= totalDistanceMiles) {
            "Wet distance cannot exceed total distance"
        }
    }
}