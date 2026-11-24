package ca.towerpulse.gameplay.level

import org.junit.Assert.assertTrue
import org.junit.Test

class Parallax_signal_meshTest {
    @Test fun speedsIncreaseTowardCamera() {
        assertTrue(Parallax_signal_mesh.FAR < Parallax_signal_mesh.MID)
        assertTrue(Parallax_signal_mesh.MID < Parallax_signal_mesh.NEAR)
    }
}
