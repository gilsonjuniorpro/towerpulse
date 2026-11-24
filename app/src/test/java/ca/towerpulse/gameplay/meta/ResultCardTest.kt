package ca.towerpulse.gameplay.meta

import org.junit.Assert.assertEquals
import org.junit.Test

class ResultCardTest {
    @Test
    fun holdsScoreWavesAccuracyCreditsStars() {
        val card = ResultCard(1200, 5, 0.75f, 40, 3)
        assertEquals(1200, card.score)
        assertEquals(5, card.wavesCleared)
        assertEquals(0.75f, card.accuracy, 0f)
        assertEquals(40, card.credits)
        assertEquals(3, card.stars)
    }
}
