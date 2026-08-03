package com.example.mechano

import com.example.mechano.domain.maintenance.ChainMaintenancePolicy
import com.example.mechano.domain.maintenance.ComponentUsageCalculator
import com.example.mechano.domain.maintenance.MaintenanceEvaluator
import com.example.mechano.domain.maintenance.MaintenancePolicyFactory
import com.example.mechano.domain.maintenance.MaintenanceRecommendation
import com.example.mechano.domain.maintenance.MaintenanceUrgency
import com.example.mechano.domain.maintenance.TireMaintenancePolicy
import com.example.mechano.domain.model.Bike
import com.example.mechano.domain.model.BikeType
import com.example.mechano.domain.model.Cassette
import com.example.mechano.domain.model.Chain
import com.example.mechano.domain.model.ComponentInstallation
import com.example.mechano.domain.model.ComponentUsage
import com.example.mechano.domain.model.Ride
import com.example.mechano.domain.model.RideCondition
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertFalse
import junit.framework.TestCase.assertTrue
import org.junit.Test

class DomainModelTest {

    val bike = Bike(
        id = "bike-1",
        name = "My Cervélo",
        manufacturer = "Cervélo",
        model = "S5",
        year = 2021,
        bikeType = BikeType.ROAD
    )
    val bike2 = Bike(
        id = "bike-2",
        name = "Trek Madone",
        manufacturer = "Trek",
        model = "Madone",
        year = 2025,
        bikeType = BikeType.ROAD
    )

    @Test
    fun bikeComponentRideAndUsage_areConnectedCorrectly() {

        val chain = Chain(
            id = "chain-1",
            manufacturer = "KMC",
            model = "XFlat Aurora",
            speedCount = 12,
            isFlatTop = true
        )

        val installation = ComponentInstallation(
            id = "installation-1",
            bikeId = bike.id,
            component = chain,
            installedAtMillis = 1_700_000_000_000,
            startingDistanceMiles = 8_420.0
        )

        val ride = Ride(
            id = "ride-1",
            bikeId = bike.id,
            distanceMiles = 42.5,
            durationSeconds = 7_200,
            startedAtMillis = 1_700_100_000_000,
            condition = RideCondition.DRY,
            elevationFeet = 650.0,
            averagePowerWatts = 178
        )

        val usage = ComponentUsage(
            installationId = installation.id,
            totalDistanceMiles = ride.distanceMiles,
            wetDistanceMiles = 0.0,
            muddyDistanceMiles = 0.0,
            rideCount = 1
        )

        assertEquals(bike.id, installation.bikeId)
        assertEquals(chain, installation.component)
        assertEquals(bike.id, ride.bikeId)
        assertEquals(42.5, usage.totalDistanceMiles, 0.0)
        assertTrue(installation.isActive)
        assertFalse(bike.isArchived)
    }

    @Test
    fun bikeComponentUsageCalculator_isCalculatingCorrectly() {
        val cassette = Cassette(
            id = "cassette-1",
            manufacturer = "SRAM",
            model = "RED",
            speedCount = 12,
            smallestCogTeeth = 10,
            largestCogTeeth = 28,
        )

        val installation = ComponentInstallation(
            id = "installation-2",
            bikeId = bike.id,
            component = cassette,
            installedAtMillis = 1_000,
            removedAtMillis = null,
        )

        val rides = listOf(
            Ride(
                id = "ride-1",
                bikeId = bike.id,
                distanceMiles = 20.0,
                durationSeconds = 2_000,
                startedAtMillis = 2_000,
                condition = RideCondition.DRY
            ),
            Ride(
                id = "ride-2",
                bikeId = bike.id,
                distanceMiles = 10.0,
                durationSeconds = 1_000,
                startedAtMillis = 3_000,
                condition = RideCondition.WET
            ),
            Ride(
                id = "ride-3",
                bikeId = bike.id,
                distanceMiles = 5.0,
                durationSeconds = 500,
                startedAtMillis = 4_000,
                condition = RideCondition.MUDDY
            ),
            Ride(
                id = "ride-4",
                bikeId = bike2.id,
                distanceMiles = 50.0,
                durationSeconds = 3_000,
                startedAtMillis = 5_000,
                condition = RideCondition.DRY
            )
        )

        val usage = ComponentUsageCalculator().calculate(
            installation = installation,
            rides = rides
        )

        assertEquals(35.0, usage.totalDistanceMiles, 0.0)
        assertEquals(10.0, usage.wetDistanceMiles, 0.0)
        assertEquals(5.0, usage.muddyDistanceMiles, 0.0)
        assertEquals(3, usage.rideCount)
    }

    @Test
    fun chainMaintenancePolicy_returnsDueRecommendation() {
        val chain = Chain(
            id = "chain-1",
            manufacturer = "Shimano",
            model = "Ultegra",
            speedCount = 12,
            isFlatTop = true
        )

        val usage = ComponentUsage(
            installationId = "installation-1",
            totalDistanceMiles = 1_400.0,
            wetDistanceMiles = 200.0,
            muddyDistanceMiles = 50.0,
            rideCount = 40
        )

        val recommendation = ChainMaintenancePolicy().evaluate(
            component = chain,
            usage = usage
        )

        assertEquals(
            MaintenanceUrgency.DUE,
            recommendation.urgency
        )

        assertEquals(
            "chain-1",
            recommendation.componentId
        )
        assertTrue(
            recommendation.explanation.contains("1400.0 actual miles")
        )
        assertTrue(
            recommendation.explanation.contains("1550.0 effective wear miles")
        )
    }

    @Test
    fun maintenanceEvaluator_usesCorrectPolicyForChain() {
        val chain = Chain(
            id = "chain-1",
            manufacturer = "KMC",
            model = "XFlat Aurora",
            speedCount = 12,
            isFlatTop = true
        )

        val usage = ComponentUsage(
            installationId = "installation-1",
            totalDistanceMiles = 1_400.0,
            wetDistanceMiles = 200.0,
            muddyDistanceMiles = 50.0,
            rideCount = 40
        )

        val policyFactory = MaintenancePolicyFactory(
            chainPolicy = ChainMaintenancePolicy(),
            tirePolicy = TireMaintenancePolicy()
        )

        val evaluator = MaintenanceEvaluator(
            policyFactory = policyFactory
        )

        val recommendation = evaluator.evaluate(
            component = chain,
            usage = usage
        )

        assertEquals(
            MaintenanceUrgency.DUE,
            recommendation.urgency
        )

        assertEquals(
            chain.id,
            recommendation.componentId
        )
    }
}
