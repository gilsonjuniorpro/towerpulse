package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class EndlessStubTest {
    @Test fun idAndEnabled() {
        assertEquals("endless_stub", EndlessStub.ID)
        assertTrue(EndlessStub.enabled())
    }
}
