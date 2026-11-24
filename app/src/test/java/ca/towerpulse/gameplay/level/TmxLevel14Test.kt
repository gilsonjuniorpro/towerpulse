package ca.towerpulse.gameplay.level

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TmxLevel14Test {
    @Test fun assetPath() {
        assertEquals(14, TmxLevel14.LEVEL_NUMBER)
        assertTrue(TmxLevel14.ASSET.endsWith(".tmx"))
    }
}
