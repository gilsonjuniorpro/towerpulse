package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class RoomDaoStarsTest {
    @Test fun idAndEnabled() {
        assertEquals("room_dao_stars", RoomDaoStars.ID)
        assertTrue(RoomDaoStars.enabled())
    }
}
