package ca.towerpulse.gameplay.tower

/** Preview ring when a tower/slot is selected. */
data class RangeRing(
    val x: Float,
    val y: Float,
    val radius: Float,
    val visible: Boolean = true,
) {
    companion object {
        fun forTower(x: Float, y: Float, kind: TowerKind): RangeRing =
            RangeRing(x, y, kind.range)
    }
}
