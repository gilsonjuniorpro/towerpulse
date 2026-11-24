package ca.towerpulse.gameplay.meta

/** Clear level N to unlock N+1. */
object UnlockGate {
    fun isUnlocked(level: Int, highestCleared: Int): Boolean =
        level == 1 || highestCleared >= level - 1
}
