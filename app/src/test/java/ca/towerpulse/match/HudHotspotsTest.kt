package ca.towerpulse.match

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class HudHotspotsTest {
    @Test
    fun exposesPauseSpeedNextWave() {
        assertEquals(3, HudHotspots.ALL.size)
        assertTrue(HudHotspots.ALL.contains(HudHotspots.PAUSE))
        assertTrue(HudHotspots.ALL.contains(HudHotspots.SPEED))
        assertTrue(HudHotspots.ALL.contains(HudHotspots.NEXT_WAVE))
    }
}
