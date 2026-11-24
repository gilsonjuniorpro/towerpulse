package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ResultBuilderTest {
    @Test fun idAndEnabled() {
        assertEquals("result_builder", ResultBuilder.ID)
        assertTrue(ResultBuilder.enabled())
    }
}
