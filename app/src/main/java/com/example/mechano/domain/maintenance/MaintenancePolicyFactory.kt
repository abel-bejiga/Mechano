package com.example.mechano.domain.maintenance

import com.example.mechano.domain.model.BikeComponent
import com.example.mechano.domain.model.Chain
import com.example.mechano.domain.model.Tire

class MaintenancePolicyFactory(
    private val chainPolicy: ChainMaintenancePolicy,
    private val tirePolicy: TireMaintenancePolicy
) {
    fun getPolicy(
        component: BikeComponent
    ): MaintenancePolicy {
        return when (component) {
            is Chain -> ChainMaintenancePolicy()
            is Tire -> TireMaintenancePolicy()
            else -> throw IllegalArgumentException("No maintenance policy exists for this component type")
        }
    }
}