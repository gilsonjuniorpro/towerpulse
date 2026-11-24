package ca.towerpulse.match

import org.junit.Assert.assertEquals
import org.junit.Test

class BaseHitShakeTest {
    @Test
    fun onLeak_returnsVisualPulse() {
        val pulse = BaseHitShake.onLeak()
        assertEquals(6f, pulse.magnitude, 0f)
        assertEquals(0.18f, pulse.durationSeconds, 0f)
    }
}
