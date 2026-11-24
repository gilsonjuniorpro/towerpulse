package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class LootTableTest {
    @Test fun idAndEnabled() {
        assertEquals("loot_table", LootTable.ID)
        assertTrue(LootTable.enabled())
    }
}
