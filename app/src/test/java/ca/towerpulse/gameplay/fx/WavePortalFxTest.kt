package ca.towerpulse.gameplay.fx

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class WavePortalFxTest {
    @Test fun expires() {
        val fx = WavePortalFx(0.1f)
        assertTrue(fx.alive)
        fx.update(0.2f)
        assertFalse(fx.alive)
    }
}
