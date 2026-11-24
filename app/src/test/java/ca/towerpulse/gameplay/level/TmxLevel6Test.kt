package ca.towerpulse.gameplay.level

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TmxLevel6Test {
    @Test fun assetPath() {
        assertEquals(6, TmxLevel6.LEVEL_NUMBER)
        assertTrue(TmxLevel6.ASSET.endsWith(".tmx"))
    }
}
