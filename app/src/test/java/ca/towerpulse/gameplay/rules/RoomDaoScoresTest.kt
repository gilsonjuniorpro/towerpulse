package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class RoomDaoScoresTest {
    @Test fun idAndEnabled() {
        assertEquals("room_dao_scores", RoomDaoScores.ID)
        assertTrue(RoomDaoScores.enabled())
    }
}
