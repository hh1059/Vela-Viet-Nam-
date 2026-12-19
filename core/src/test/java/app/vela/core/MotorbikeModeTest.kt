package app.vela.core

import app.vela.core.data.RoutingPrefs
import org.junit.After
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** Motorbike mode is a Drive trip that always avoids highways (motorbikes are not allowed on
 *  Vietnam's expressways); a drive's own choice cannot switch that off. */
class MotorbikeModeTest {
    @After fun reset() {
        RoutingPrefs.motorbike = false
        RoutingPrefs.avoidHighways = false
        RoutingPrefs.clearTrip()
    }

    @Test fun `a car drive follows the saved highway toggle`() {
        RoutingPrefs.motorbike = false
        RoutingPrefs.avoidHighways = false
        assertFalse(RoutingPrefs.avoidHighwaysNow)
        RoutingPrefs.avoidHighways = true
        assertTrue(RoutingPrefs.avoidHighwaysNow)
    }

    @Test fun `a motorbike drive always avoids highways`() {
        RoutingPrefs.motorbike = true
        RoutingPrefs.avoidHighways = false
        assertTrue(RoutingPrefs.avoidHighwaysNow)
        RoutingPrefs.tripHighways = false
        assertTrue("this drive's own choice does not allow them", RoutingPrefs.avoidHighwaysNow)
    }
}
