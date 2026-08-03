package com.example.mechano.domain.maintenance

import com.example.mechano.domain.model.BikeComponent
import com.example.mechano.domain.model.ComponentUsage

class MaintenanceEvaluator(
    private val policyFactory: MaintenancePolicyFactory
) {
    fun evaluate(
        component: BikeComponent,
        usage: ComponentUsage
    ): MaintenanceRecommendation {
        val policy = policyFactory.getPolicy(component)
        return policy.evaluate(
            component = component,
            usage = usage
        )
    }
}