package ca.towerpulse.gameplay.fx

import org.junit.Assert.assertEquals
import org.junit.Test

class DeathDissolveFxTest {
    @Test
    fun expires() {
        val batch = DeathDissolveBatch()
        batch.spawn(0f, 0f)
        assertEquals(1, batch.size)
        batch.update(0.3f)
        assertEquals(0, batch.size)
    }
}
