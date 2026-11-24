package ca.towerpulse.gameplay.fx

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class MuzzleLightTest {
    @Test
    fun fadesAndExpires() {
        val light = MuzzleLight(0f, 0f)
        assertTrue(light.alive)
        light.update(0.05f)
        assertTrue(light.intensity < 1f)
        light.update(0.1f)
        assertFalse(light.alive)
    }
}
