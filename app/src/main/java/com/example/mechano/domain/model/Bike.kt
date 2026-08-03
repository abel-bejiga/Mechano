package com.example.mechano.domain.model

class Bike(
    val id: String,
    val name: String,
    val manufacturer: String,
    val model: String,
    val year: Int,
    val bikeType: BikeType
) {

    var isArchived: Boolean = false
        private set

    init {
        require(id.isNotBlank()) {
            "ID cannot be blank"
        }
        require(name.isNotBlank()) {
            "Name cannot be blank"
        }
        require(manufacturer.isNotBlank()) {
            "Manufacturer cannot be blank"
        }
        require(model.isNotBlank()) {
            "Model cannot be blank"
        }
        require(year in 1885..2100) {
            "Year should be between 1885 and 2100"
        }
    }

    fun archive() {
        isArchived = true
    }

    fun restore() {
        isArchived = false
    }
}
