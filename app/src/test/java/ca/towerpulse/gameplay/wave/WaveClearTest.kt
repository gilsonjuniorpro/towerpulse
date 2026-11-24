package ca.towerpulse.gameplay.wave

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class WaveClearTest {
    @Test
    fun cleared_onlyWhenQueueEmptyAndNoAlive() {
        assertFalse(WaveClear.isCleared(false, 0))
        assertFalse(WaveClear.isCleared(true, 2))
        assertTrue(WaveClear.isCleared(true, 0))
    }
}
