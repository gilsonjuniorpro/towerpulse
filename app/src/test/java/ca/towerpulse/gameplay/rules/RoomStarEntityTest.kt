package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class RoomStarEntityTest {
    @Test fun idAndEnabled() {
        assertEquals("room_star_entity", RoomStarEntity.ID)
        assertTrue(RoomStarEntity.enabled())
    }
}
