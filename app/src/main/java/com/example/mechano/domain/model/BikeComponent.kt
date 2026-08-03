package com.example.mechano.domain.model

internal fun validateBikeComponent(id: String, manufacturer: String, model: String) {
    require(id.isNotBlank()) {
        "Id cannot be blank"
    }
    require(manufacturer.isNotBlank()) {
        "Manufacturer cannot be blank"
    }
    require(model.isNotBlank()) {
        "Model cannot be blank"
    }
}

sealed interface BikeComponent {
    val id: String
    val manufacturer: String
    val model: String
}