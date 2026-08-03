package com.example.mechano.domain.maintenance

import com.example.mechano.domain.model.BikeComponent
import com.example.mechano.domain.model.Chain
import com.example.mechano.domain.model.ComponentUsage

class ChainMaintenancePolicy : MaintenancePolicy {

    private fun calculateUrgency(miles: Double): MaintenanceUrgency {
        return when {
            miles < 1_000.0 -> MaintenanceUrgency.INFORMATIONAL
            miles < 1_500.0 -> MaintenanceUrgency.UPCOMING
            miles < 2_000.0 -> MaintenanceUrgency.DUE
            else -> MaintenanceUrgency.CRITICAL
        }
    }

    override fun evaluate(
        component: BikeComponent, usage: ComponentUsage
    ): MaintenanceRecommendation {
        require(component is Chain) {
            "ChainMaintenancePolicy can only evaluate Chain components"
        }
        val effectiveMiles = calculateEffectiveMiles(usage)


        return MaintenanceRecommendation(
            title = "Chain maintenance",
            componentId = component.id,
            urgency = calculateUrgency(effectiveMiles),
            explanation = "The chain has accumulated ${usage.totalDistanceMiles} actual miles and $effectiveMiles effective wear miles.",
            recommendedAction = "Measure chain wear with a chain checker.",
        )
    }
    private fun calculateEffectiveMiles(
        usage: ComponentUsage
    ): Double {
        return usage.totalDistanceMiles + usage.wetDistanceMiles * 0.5 + usage.muddyDistanceMiles
    }

}