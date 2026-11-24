package ca.towerpulse.gameplay.meta

import org.junit.Assert.assertEquals
import org.junit.Test

class VictoryCreditsTest {
    @Test fun scalesWithWavesAndStars() {
        assertEquals(45, VictoryCredits.earn(3, 3))
    }
}
