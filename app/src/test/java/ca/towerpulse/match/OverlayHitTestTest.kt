package ca.towerpulse.match

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class OverlayHitTestTest {
    @Test
    fun hitsInsideButtonRect() {
        assertTrue(OverlayHitTest.contains(10f, 10f, 0f, 0f, 40f, 40f))
        assertFalse(OverlayHitTest.contains(-1f, 10f, 0f, 0f, 40f, 40f))
        assertFalse(OverlayHitTest.contains(10f, 41f, 0f, 0f, 40f, 40f))
    }
}
