package ca.towerpulse.gameplay.level

import org.junit.Assert.assertTrue
import org.junit.Test

class Parallax_void_dockTest {
    @Test fun speedsIncreaseTowardCamera() {
        assertTrue(Parallax_void_dock.FAR < Parallax_void_dock.MID)
        assertTrue(Parallax_void_dock.MID < Parallax_void_dock.NEAR)
    }
}
