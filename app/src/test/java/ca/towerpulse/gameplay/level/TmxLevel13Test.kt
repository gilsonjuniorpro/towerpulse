package ca.towerpulse.gameplay.level

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TmxLevel13Test {
    @Test fun assetPath() {
        assertEquals(13, TmxLevel13.LEVEL_NUMBER)
        assertTrue(TmxLevel13.ASSET.endsWith(".tmx"))
    }
}
