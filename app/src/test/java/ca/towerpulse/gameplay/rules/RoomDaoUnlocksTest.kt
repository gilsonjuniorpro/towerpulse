package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class RoomDaoUnlocksTest {
    @Test fun idAndEnabled() {
        assertEquals("room_dao_unlocks", RoomDaoUnlocks.ID)
        assertTrue(RoomDaoUnlocks.enabled())
    }
}
