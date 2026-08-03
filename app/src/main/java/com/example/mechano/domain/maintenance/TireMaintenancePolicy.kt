package com.example.mechano.domain.maintenance

import com.example.mechano.domain.model.BikeComponent
import com.example.mechano.domain.model.ComponentUsage
import com.example.mechano.domain.model.Tire

class TireMaintenancePolicy: MaintenancePolicy {

    private fun calculateUrgency(miles: Double): MaintenanceUrgency {
        return when {
            miles < 1500.0 -> MaintenanceUrgency.INFORMATIONAL
            miles <= 2499.0 -> MaintenanceUrgency.UPCOMING
            miles <= 3499.0 -> MaintenanceUrgency.DUE
            else -> MaintenanceUrgency.CRITICAL
        }
    }

    override fun evaluate(
        component: BikeComponent,
        usage: ComponentUsage
    ): MaintenanceRecommendation {
        require(component is Tire) {
            "TireMaintenancePolicy can only evaluate Tire components"
        }

        val urgency = calculateUrgency(usage.totalDistanceMiles)

        return MaintenanceRecommendation(
            componentId = component.id,
            urgency = urgency,
            title = "Tire inspection",
            explanation = "The tire has accumulated ${usage.totalDistanceMiles} miles.",
            recommendedAction = "Inspect the tire for cuts, worn tread, and exposed casing."
        )
    }
}