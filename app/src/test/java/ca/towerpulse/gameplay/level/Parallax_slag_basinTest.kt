package ca.towerpulse.gameplay.level

import org.junit.Assert.assertTrue
import org.junit.Test

class Parallax_slag_basinTest {
    @Test fun speedsIncreaseTowardCamera() {
        assertTrue(Parallax_slag_basin.FAR < Parallax_slag_basin.MID)
        assertTrue(Parallax_slag_basin.MID < Parallax_slag_basin.NEAR)
    }
}
