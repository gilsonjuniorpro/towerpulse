package ca.towerpulse.gameplay.level

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TmxLevel11Test {
    @Test fun assetPath() {
        assertEquals(11, TmxLevel11.LEVEL_NUMBER)
        assertTrue(TmxLevel11.ASSET.endsWith(".tmx"))
    }
}
