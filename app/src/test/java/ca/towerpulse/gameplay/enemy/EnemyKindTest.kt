package ca.towerpulse.gameplay.enemy

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class EnemyKindTest {
    @Test
    fun catalog_hasFiveKinds() {
        assertEquals(5, EnemyKind.entries.size)
        for (kind in EnemyKind.entries) {
            assertTrue(kind.hp > 0f)
            assertTrue(kind.speed > 0f)
            assertTrue(kind.reward > 0)
        }
    }
}
