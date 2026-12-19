package app.vela.core

import app.vela.core.data.ValhallaRouter
import app.vela.core.model.LatLng
import app.vela.core.nav.MotorbikeLimits
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/** The motorbike speed ceiling over a car's posted limit, and the small-roads route request. */
class MotorbikeLimitsTest {
    @Test fun `a limit above the ceiling is capped`() {
        assertEquals(60.0, MotorbikeLimits.forMotorbike(80.0, moped = false)!!, 0.0)
        assertEquals(40.0, MotorbikeLimits.forMotorbike(60.0, moped = true)!!, 0.0)
    }

    @Test fun `a limit under the ceiling is kept`() {
        assertEquals(50.0, MotorbikeLimits.forMotorbike(50.0, moped = false)!!, 0.0)
        assertEquals(30.0, MotorbikeLimits.forMotorbike(30.0, moped = true)!!, 0.0)
    }

    @Test fun `no known limit stays unknown`() {
        assertNull(MotorbikeLimits.forMotorbike(null, moped = false))
    }

    @Test fun `the small-roads request asks for the scooter costing with the lowest primary use`() {
        val body = ValhallaRouter.motorbikeSmallRoadsBody(listOf(LatLng(21.0, 105.8), LatLng(21.02, 105.85)))
        assertTrue(body.contains("\"costing\":\"motor_scooter\""))
        assertTrue(body.contains("\"use_primary\":0.0"))
    }
}
