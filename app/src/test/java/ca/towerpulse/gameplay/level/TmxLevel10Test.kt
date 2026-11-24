package ca.towerpulse.gameplay.level

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TmxLevel10Test {
    @Test fun assetPath() {
        assertEquals(10, TmxLevel10.LEVEL_NUMBER)
        assertTrue(TmxLevel10.ASSET.endsWith(".tmx"))
    }
}
