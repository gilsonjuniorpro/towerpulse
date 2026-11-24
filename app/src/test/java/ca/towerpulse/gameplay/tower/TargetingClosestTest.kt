package ca.towerpulse.gameplay.tower

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class TargetingClosestTest {
    @Test
    fun picksClosestInRange() {
        val pick = Targeting.pick(
            TargetingMode.CLOSEST,
            towerX = 0f,
            towerY = 0f,
            range = 100f,
            candidates = listOf(
                TargetCandidate("far", 90f, 0f, 0.2f, 10f),
                TargetCandidate("near", 20f, 0f, 0.1f, 10f),
                TargetCandidate("oob", 200f, 0f, 0.9f, 10f),
            ),
        )
        assertEquals("near", pick?.id)
    }

    @Test
    fun returnsNullWhenNoneInRange() {
        assertNull(
            Targeting.pick(
                TargetingMode.CLOSEST, 0f, 0f, 10f,
                listOf(TargetCandidate("x", 50f, 0f, 0f, 1f)),
            ),
        )
    }
}
