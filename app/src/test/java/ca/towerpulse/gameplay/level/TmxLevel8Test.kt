package ca.towerpulse.gameplay.level

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TmxLevel8Test {
    @Test fun assetPath() {
        assertEquals(8, TmxLevel8.LEVEL_NUMBER)
        assertTrue(TmxLevel8.ASSET.endsWith(".tmx"))
    }
}
