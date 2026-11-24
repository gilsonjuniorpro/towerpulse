package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ComposeSettingsTest {
    @Test fun idAndEnabled() {
        assertEquals("compose_settings", ComposeSettings.ID)
        assertTrue(ComposeSettings.enabled())
    }
}
