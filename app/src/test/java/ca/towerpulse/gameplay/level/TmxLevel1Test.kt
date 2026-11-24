package ca.towerpulse.gameplay.level

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TmxLevel1Test {
    @Test fun assetPath() {
        assertEquals(1, TmxLevel1.LEVEL_NUMBER)
        assertTrue(TmxLevel1.ASSET.endsWith(".tmx"))
    }
}
