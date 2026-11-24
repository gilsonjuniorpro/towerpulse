package ca.towerpulse.match

import org.junit.Assert.assertEquals
import org.junit.Test

class MatchSeedTest {
    @Test
    fun fixture_isStable() {
        assertEquals(42L, MatchSeed.FIXTURE.value)
    }
}
