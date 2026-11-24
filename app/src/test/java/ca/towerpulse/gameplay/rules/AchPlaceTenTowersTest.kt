package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AchPlaceTenTowersTest {
    @Test fun idAndEnabled() {
        assertEquals("ach_place_ten_towers", AchPlaceTenTowers.ID)
        assertTrue(AchPlaceTenTowers.enabled())
    }
}
