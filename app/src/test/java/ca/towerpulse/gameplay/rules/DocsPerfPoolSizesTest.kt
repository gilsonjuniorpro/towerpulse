package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DocsPerfPoolSizesTest {
    @Test fun idAndEnabled() {
        assertEquals("docs_perf_pool_sizes", DocsPerfPoolSizes.ID)
        assertTrue(DocsPerfPoolSizes.enabled())
    }
}
