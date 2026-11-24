package ca.towerpulse.gameplay.level

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TmxLevel12Test {
    @Test fun assetPath() {
        assertEquals(12, TmxLevel12.LEVEL_NUMBER)
        assertTrue(TmxLevel12.ASSET.endsWith(".tmx"))
    }
}
