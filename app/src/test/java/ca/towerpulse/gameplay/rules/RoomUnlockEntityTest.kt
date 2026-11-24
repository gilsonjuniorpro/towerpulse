package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class RoomUnlockEntityTest {
    @Test fun idAndEnabled() {
        assertEquals("room_unlock_entity", RoomUnlockEntity.ID)
        assertTrue(RoomUnlockEntity.enabled())
    }
}
