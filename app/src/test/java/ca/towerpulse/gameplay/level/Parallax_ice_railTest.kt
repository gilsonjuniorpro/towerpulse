package ca.towerpulse.gameplay.level

import org.junit.Assert.assertTrue
import org.junit.Test

class Parallax_ice_railTest {
    @Test fun speedsIncreaseTowardCamera() {
        assertTrue(Parallax_ice_rail.FAR < Parallax_ice_rail.MID)
        assertTrue(Parallax_ice_rail.MID < Parallax_ice_rail.NEAR)
    }
}
