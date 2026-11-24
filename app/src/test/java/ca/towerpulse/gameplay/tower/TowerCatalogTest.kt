package ca.towerpulse.gameplay.tower

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TowerCatalogTest {
    @Test
    fun catalog_hasThreeKindsWithPositiveStats() {
        assertEquals(3, TowerKind.entries.size)
        for (kind in TowerKind.entries) {
            assertTrue(kind.cost > 0)
            assertTrue(kind.range > 0f)
            assertTrue(kind.damage > 0f)
            assertTrue(kind.fireCooldownSeconds > 0f)
        }
    }
}
