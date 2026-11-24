package ca.towerpulse.ui.menu

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LevelCatalogTest {
    @Test
    fun cards_unlockUpToHighest() {
        val cards = LevelCatalog.cards(highestUnlocked = 3, starsByLevel = mapOf(1 to 2))
        assertEquals(LevelCatalog.COUNT, cards.size)
        assertTrue(cards[0].unlocked)
        assertTrue(cards[2].unlocked)
        assertFalse(cards[3].unlocked)
        assertEquals(2, cards[0].stars)
        assertEquals(0, cards[1].stars)
    }
}
