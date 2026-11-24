package ca.towerpulse.gameplay.meta

import org.junit.Assert.assertEquals
import org.junit.Test

class StarRatingTest {
    @Test
    fun ratesByLivesRatio() {
        assertEquals(0, StarRating.rate(5, 20, 2, 3))
        assertEquals(3, StarRating.rate(18, 20, 3, 3))
        assertEquals(2, StarRating.rate(10, 20, 3, 3))
        assertEquals(1, StarRating.rate(4, 20, 3, 3))
    }
}
