package ca.towerpulse.gameplay.fx

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class MuzzleFlashFxTest {
    @Test
    fun batch_expiresFlashes() {
        val batch = MuzzleFlashBatch()
        batch.spawn(10f, 20f)
        assertEquals(1, batch.size)
        batch.update(0.1f)
        assertEquals(0, batch.size)
        assertFalse(MuzzleFlashFx(0f, 0f, lifeSeconds = 0f).alive)
        assertTrue(MuzzleFlashFx(0f, 0f).alive)
    }
}
