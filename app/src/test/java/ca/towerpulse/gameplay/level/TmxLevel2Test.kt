package ca.towerpulse.gameplay.level

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TmxLevel2Test {
    @Test fun assetPath() {
        assertEquals(2, TmxLevel2.LEVEL_NUMBER)
        assertTrue(TmxLevel2.ASSET.endsWith(".tmx"))
    }
}
