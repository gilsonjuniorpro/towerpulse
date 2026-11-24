package ca.towerpulse.match

import org.junit.Assert.assertEquals
import org.junit.Test

class HudSnapshotTest {
    @Test
    fun holdsMatchChromeValues() {
        val hud = HudSnapshot(120, 18, 2, 5, 2f, false)
        assertEquals(120, hud.gold)
        assertEquals(18, hud.lives)
        assertEquals(2, hud.waveIndex)
        assertEquals(5, hud.waveCount)
        assertEquals(2f, hud.speed, 0f)
        assertEquals(false, hud.paused)
    }
}
