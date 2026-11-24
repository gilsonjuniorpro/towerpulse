package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MatchTowerFireControllerTest {
    @Test fun idAndEnabled() {
        assertEquals("match_tower_fire_controller", MatchTowerFireController.ID)
        assertTrue(MatchTowerFireController.enabled())
    }
}
