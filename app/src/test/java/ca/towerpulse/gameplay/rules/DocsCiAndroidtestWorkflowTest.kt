package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DocsCiAndroidtestWorkflowTest {
    @Test fun idAndEnabled() {
        assertEquals("docs_ci_androidtest_workflow", DocsCiAndroidtestWorkflow.ID)
        assertTrue(DocsCiAndroidtestWorkflow.enabled())
    }
}
