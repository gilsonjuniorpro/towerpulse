package ca.towerpulse.gameplay.fx

import org.junit.Assert.assertEquals
import org.junit.Test

class ImpactSparkFxTest {
    @Test
    fun expiresAfterLife() {
        val batch = ImpactSparkBatch()
        batch.spawn(1f, 2f)
        assertEquals(1, batch.size)
        batch.update(0.2f)
        assertEquals(0, batch.size)
    }
}
