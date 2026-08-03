package com.example.mechano.domain.maintenance

import com.example.mechano.domain.model.ComponentInstallation
import com.example.mechano.domain.model.ComponentUsage
import com.example.mechano.domain.model.Ride
import com.example.mechano.domain.model.RideCondition

class ComponentUsageCalculator {
    private fun calculateTotalDistance(filteredRides: List<Ride>): Double {
        return filteredRides.sumOf { it.distanceMiles }
    }

    fun calculate(
        installation: ComponentInstallation, rides: List<Ride>
    ): ComponentUsage {
        val matchingRides = rides.filter {
            it.bikeId == installation.bikeId &&
                    it.startedAtMillis >= installation.installedAtMillis &&
                        (installation.removedAtMillis == null || it.startedAtMillis <= installation.removedAtMillis)
        }

        val totalDistanceMiles = calculateTotalDistance(matchingRides)
        val wetDistanceMiles = calculateTotalDistance(
            matchingRides.filter {
                it.condition == RideCondition.WET
            })
        val muddyDistanceMiles = calculateTotalDistance(
            matchingRides.filter {
                it.condition == RideCondition.MUDDY
            })
        val rideCount = matchingRides.size

        return ComponentUsage(
            installationId = installation.id,
            totalDistanceMiles = totalDistanceMiles,
            wetDistanceMiles = wetDistanceMiles,
            muddyDistanceMiles = muddyDistanceMiles,
            rideCount = rideCount
        )
    }
}