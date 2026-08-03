package com.example.mechano.domain.maintenance

data class MaintenanceRecommendation (
    val componentId: String,
    val urgency: MaintenanceUrgency,
    val title: String,
    val explanation: String,
    val recommendedAction: String
){
    init {
        require(componentId.isNotBlank()) {
            "Component ID cannot be blank"
        }
        require(title.isNotBlank()) {
            "Title cannot be blank"
        }
        require(explanation.isNotBlank()) {
            "Explanation cannot be blank"
        }
        require(recommendedAction.isNotBlank()) {
            "Recommended action cannot be blank"
        }
    }
}