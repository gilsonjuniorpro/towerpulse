package ca.towerpulse.gameplay.grid

import ca.towerpulse.pulse.path.BooleanGrid
import ca.towerpulse.pulse.path.GridCell
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class BuildMaskTest {
    @Test
    fun slots_onlyFromBuildableCells() {
        val blocked = setOf(GridCell(1, 0))
        val mask = BuildMask(
            grid = BooleanGrid.open(2, 1, blocked),
            tileWidth = 32f,
            tileHeight = 32f,
        )
        val slots = mask.slots()
        assertEquals(1, slots.size)
        assertEquals("c0r0", slots.single().id)
        assertEquals(0f, slots.single().worldX)
        assertEquals(16f, slots.single().centerX)
        assertFalse(mask.canBuild(GridCell(1, 0)))
        assertTrue(mask.canBuild(GridCell(0, 0)))
    }
}

class BuildSlotGridTest {
    private fun grid(): BuildSlotGrid {
        val slots = listOf(
            BuildSlot("a", 0, 0, 0f, 0f, 32f, 32f),
            BuildSlot("b", 1, 0, 32f, 0f, 32f, 32f),
        )
        return BuildSlotGrid(slots)
    }

    @Test
    fun place_rejectsUnknownAndOccupied() {
        val slots = grid()
        assertTrue(slots.canPlace("a"))
        assertTrue(slots.place("a"))
        assertTrue(slots.isOccupied("a"))
        assertFalse(slots.canPlace("a"))
        assertFalse(slots.place("a"))
        assertFalse(slots.place("missing"))
    }

    @Test
    fun clear_freesSlotForReuse() {
        val slots = grid()
        assertTrue(slots.place("b"))
        slots.clear("b")
        assertFalse(slots.isOccupied("b"))
        assertTrue(slots.place("b"))
    }

    @Test
    fun slotAt_findsByCell() {
        val slots = grid()
        assertEquals("a", slots.slotAt(0, 0)?.id)
        assertEquals("b", slots.slotAt(1, 0)?.id)
        assertNull(slots.slotAt(2, 0))
        assertEquals("a", slots.slot("a")?.id)
    }
}
