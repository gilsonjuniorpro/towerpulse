package ca.towerpulse.gameplay.level

import org.junit.Assert.assertTrue
import org.junit.Test

class Parallax_forge_yardTest {
    @Test fun speedsIncreaseTowardCamera() {
        assertTrue(Parallax_forge_yard.FAR < Parallax_forge_yard.MID)
        assertTrue(Parallax_forge_yard.MID < Parallax_forge_yard.NEAR)
    }
}
