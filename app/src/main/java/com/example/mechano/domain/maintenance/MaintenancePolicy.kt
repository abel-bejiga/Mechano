package com.example.mechano.domain.maintenance

import com.example.mechano.domain.model.BikeComponent
import com.example.mechano.domain.model.ComponentUsage

interface MaintenancePolicy {
    fun evaluate(
        component: BikeComponent, usage: ComponentUsage
    ): MaintenanceRecommendation
}