package ca.towerpulse.gameplay.tower

import org.junit.Assert.assertEquals
import org.junit.Test

class TargetingModesTest {
    @Test
    fun allModes_areReachable() {
        assertEquals(4, TargetingMode.entries.size)
    }
}
