package ca.towerpulse.gameplay.tower

import org.junit.Assert.assertEquals
import org.junit.Test

class TargetingFirstLastTest {
    private val candidates = listOf(
        TargetCandidate("early", 10f, 0f, 0.2f, 5f),
        TargetCandidate("late", 15f, 0f, 0.9f, 5f),
    )

    @Test
    fun first_prefersHighestPathProgress() {
        val pick = Targeting.pick(TargetingMode.FIRST, 0f, 0f, 100f, candidates)
        assertEquals("late", pick?.id)
    }

    @Test
    fun last_prefersLowestPathProgress() {
        val pick = Targeting.pick(TargetingMode.LAST, 0f, 0f, 100f, candidates)
        assertEquals("early", pick?.id)
    }
}
