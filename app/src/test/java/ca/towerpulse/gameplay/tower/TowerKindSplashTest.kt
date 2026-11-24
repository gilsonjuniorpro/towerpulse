package ca.towerpulse.gameplay.tower

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TowerKindSplashTest {
    @Test
    fun splash_hasAreaRadius() {
        val t = TowerKind.SPLASH
        assertEquals("splash", t.id)
        assertEquals(80, t.cost)
        assertTrue(t.splashRadius > 0f)
        assertEquals(48f, t.splashRadius, 0f)
    }
}
