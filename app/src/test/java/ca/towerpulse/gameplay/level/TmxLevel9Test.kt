package ca.towerpulse.gameplay.level

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TmxLevel9Test {
    @Test fun assetPath() {
        assertEquals(9, TmxLevel9.LEVEL_NUMBER)
        assertTrue(TmxLevel9.ASSET.endsWith(".tmx"))
    }
}
