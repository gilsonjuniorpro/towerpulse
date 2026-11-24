package ca.towerpulse.gameplay.level

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TmxLevel3Test {
    @Test fun assetPath() {
        assertEquals(3, TmxLevel3.LEVEL_NUMBER)
        assertTrue(TmxLevel3.ASSET.endsWith(".tmx"))
    }
}
