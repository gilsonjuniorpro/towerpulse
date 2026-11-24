package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MatchFixtureMatchBootTest {
    @Test fun idAndEnabled() {
        assertEquals("match_fixture_match_boot", MatchFixtureMatchBoot.ID)
        assertTrue(MatchFixtureMatchBoot.enabled())
    }
}
