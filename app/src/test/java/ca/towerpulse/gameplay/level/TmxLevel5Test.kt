package ca.towerpulse.gameplay.level

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TmxLevel5Test {
    @Test fun assetPath() {
        assertEquals(5, TmxLevel5.LEVEL_NUMBER)
        assertTrue(TmxLevel5.ASSET.endsWith(".tmx"))
    }
}
