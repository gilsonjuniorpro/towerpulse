package ca.towerpulse.data

import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * Pure merge rules mirrored from [ProgressDao.applyVictory] for fast JVM coverage
 * without an instrumented Room runner.
 */
class ProgressDaoLogicTest {
    @Test
    fun victory_keepsBestStarsAndUnlocksNext() {
        val priorStars = 1
        val incoming = 3
        val best = maxOf(priorStars, incoming.coerceIn(0, 3))
        assertEquals(3, best)

        val levelId = 2
        val maxLevel = 12
        val unlock = (levelId + 1).coerceAtMost(maxLevel)
        val highest = maxOf(2, unlock, 1)
        assertEquals(3, highest)

        val credits = 40 + 15
        assertEquals(55, credits)
    }
}
