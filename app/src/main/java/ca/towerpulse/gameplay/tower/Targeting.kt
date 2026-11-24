package ca.towerpulse.gameplay.tower

import kotlin.math.hypot

/** Enemy snapshot for targeting (pure, no Android). */
data class TargetCandidate(
    val id: String,
    val x: Float,
    val y: Float,
    val pathProgress: Float,
    val hp: Float,
)

enum class TargetingMode { CLOSEST, FIRST, LAST, STRONGEST }

object Targeting {
    fun pick(
        mode: TargetingMode,
        towerX: Float,
        towerY: Float,
        range: Float,
        candidates: List<TargetCandidate>,
    ): TargetCandidate? {
        val inRange = candidates.filter {
            hypot(it.x - towerX, it.y - towerY) <= range
        }
        if (inRange.isEmpty()) return null
        return when (mode) {
            TargetingMode.CLOSEST -> inRange.minBy { hypot(it.x - towerX, it.y - towerY) }
            TargetingMode.FIRST -> inRange.maxBy { it.pathProgress }
            TargetingMode.LAST -> inRange.minBy { it.pathProgress }
            TargetingMode.STRONGEST -> inRange.maxBy { it.hp }
        }
    }
}
