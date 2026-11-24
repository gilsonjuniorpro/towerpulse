package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MatchSpawnTableTest {
    @Test fun idAndEnabled() {
        assertEquals("match_spawn_table", MatchSpawnTable.ID)
        assertTrue(MatchSpawnTable.enabled())
    }
}
