package ca.towerpulse.gameplay.combat

import org.junit.Assert.assertEquals
import org.junit.Test

class AccuracyTrackerTest {
    @Test
    fun ratio_fromHitsOverShots() {
        val a = AccuracyTracker()
        assertEquals(0f, a.ratio, 0f)
        repeat(4) { a.recordShot() }
        repeat(2) { a.recordHit() }
        assertEquals(0.5f, a.ratio, 0.001f)
    }
}
