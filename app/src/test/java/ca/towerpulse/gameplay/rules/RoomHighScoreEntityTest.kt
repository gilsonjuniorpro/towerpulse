package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class RoomHighScoreEntityTest {
    @Test fun idAndEnabled() {
        assertEquals("room_high_score_entity", RoomHighScoreEntity.ID)
        assertTrue(RoomHighScoreEntity.enabled())
    }
}
