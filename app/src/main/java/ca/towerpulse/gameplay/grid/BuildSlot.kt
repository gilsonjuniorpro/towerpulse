package ca.towerpulse.gameplay.grid

import ca.towerpulse.pulse.path.BooleanGrid
import ca.towerpulse.pulse.path.GridCell

/**
 * Fixed tower placement site on the defense grid.
 *
 * @property id stable key for occupancy
 * @property column grid column
 * @property row grid row
 * @property worldX left edge in playfield units
 * @property worldY top edge in playfield units
 * @property width slot width in playfield units
 * @property height slot height in playfield units
 */
data class BuildSlot(
    val id: String,
    val column: Int,
    val row: Int,
    val worldX: Float,
    val worldY: Float,
    val width: Float,
    val height: Float,
) {
    /** Center X in playfield units. */
    val centerX: Float get() = worldX + width * 0.5f

    /** Center Y in playfield units. */
    val centerY: Float get() = worldY + height * 0.5f

    /** Grid cell for this slot. */
    val cell: GridCell get() = GridCell(column, row)
}

/**
 * Buildable-cell mask backed by Pulse [BooleanGrid] (`true` = may place a tower).
 *
 * @param grid walkability-style mask where true means buildable
 * @param tileWidth cell width in playfield units
 * @param tileHeight cell height in playfield units
 * @param originX world X of column 0
 * @param originY world Y of row 0
 */
class BuildMask(
    private val grid: BooleanGrid,
    private val tileWidth: Float,
    private val tileHeight: Float,
    private val originX: Float = 0f,
    private val originY: Float = 0f,
) {
    /** True when [cell] is inside the map and marked buildable. */
    fun canBuild(cell: GridCell): Boolean = grid.isWalkable(cell)

    /**
     * Materializes one [BuildSlot] per buildable cell.
     *
     * Slot ids are `c{column}r{row}`.
     */
    fun slots(): List<BuildSlot> {
        val out = ArrayList<BuildSlot>()
        for (row in 0 until grid.rows) {
            for (column in 0 until grid.columns) {
                val cell = GridCell(column, row)
                if (!canBuild(cell)) continue
                out += BuildSlot(
                    id = "c${column}r$row",
                    column = column,
                    row = row,
                    worldX = originX + column * tileWidth,
                    worldY = originY + row * tileHeight,
                    width = tileWidth,
                    height = tileHeight,
                )
            }
        }
        return out
    }
}

/**
 * Occupancy tracker for fixed build slots.
 *
 * @param slots catalog of placeable sites
 */
class BuildSlotGrid(
    slots: List<BuildSlot>,
) {
    private val byId: Map<String, BuildSlot> = slots.associateBy { it.id }
    private val byCell: Map<GridCell, BuildSlot> = slots.associateBy { it.cell }
    private val occupied = mutableSetOf<String>()

    /** All registered slots. */
    val all: Collection<BuildSlot> get() = byId.values

    /** Lookup by id. */
    fun slot(id: String): BuildSlot? = byId[id]

    /** Lookup by grid cell. */
    fun slotAt(column: Int, row: Int): BuildSlot? = byCell[GridCell(column, row)]

    /** True when the slot exists and is free. */
    fun canPlace(slotId: String): Boolean = byId.containsKey(slotId) && slotId !in occupied

    /** True when a tower already occupies [slotId]. */
    fun isOccupied(slotId: String): Boolean = slotId in occupied

    /**
     * Marks [slotId] occupied.
     *
     * @return false when the slot is missing or already taken
     */
    fun place(slotId: String): Boolean {
        if (!canPlace(slotId)) return false
        occupied += slotId
        return true
    }

    /** Clears occupancy for [slotId] (no-op when free or unknown). */
    fun clear(slotId: String) {
        occupied -= slotId
    }
}
