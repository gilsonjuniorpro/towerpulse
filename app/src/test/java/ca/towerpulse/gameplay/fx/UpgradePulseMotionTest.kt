package ca.towerpulse.gameplay.fx

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class UpgradePulseMotionTest {
    @Test
    fun runsThenStops() {
        val pulse = UpgradePulseMotion(0.2f)
        pulse.start()
        assertTrue(pulse.active)
        pulse.update(0.1f)
        assertTrue(pulse.progress in 0.4f..0.6f)
        pulse.update(0.2f)
        assertFalse(pulse.active)
    }
}
