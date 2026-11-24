package ca.towerpulse.gameplay.level

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TmxLevel15Test {
    @Test fun assetPath() {
        assertEquals(15, TmxLevel15.LEVEL_NUMBER)
        assertTrue(TmxLevel15.ASSET.endsWith(".tmx"))
    }
}
