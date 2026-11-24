package ca.towerpulse.gameplay.combat

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ProjectileHitTest {
    @Test
    fun overlaps_whenCirclesTouch() {
        assertTrue(ProjectileHit.overlaps(0f, 0f, 5f, 8f, 0f, 4f))
        assertFalse(ProjectileHit.overlaps(0f, 0f, 5f, 20f, 0f, 4f))
    }
}
