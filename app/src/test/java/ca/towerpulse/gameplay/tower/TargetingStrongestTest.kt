package ca.towerpulse.gameplay.tower

import org.junit.Assert.assertEquals
import org.junit.Test

class TargetingStrongestTest {
    @Test
    fun strongest_prefersHighestHp() {
        val pick = Targeting.pick(
            TargetingMode.STRONGEST, 0f, 0f, 100f,
            listOf(
                TargetCandidate("weak", 10f, 0f, 0.5f, 20f),
                TargetCandidate("tank", 12f, 0f, 0.4f, 200f),
            ),
        )
        assertEquals("tank", pick?.id)
    }
}
