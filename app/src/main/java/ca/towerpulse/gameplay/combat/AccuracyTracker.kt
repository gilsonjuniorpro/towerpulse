package ca.towerpulse.gameplay.combat

/** Hits / shots accuracy for result cards. */
class AccuracyTracker {
    var shots: Int = 0
        private set
    var hits: Int = 0
        private set

    fun recordShot() { shots += 1 }
    fun recordHit() { hits += 1 }

    val ratio: Float
        get() = if (shots == 0) 0f else hits.toFloat() / shots.toFloat()
}
