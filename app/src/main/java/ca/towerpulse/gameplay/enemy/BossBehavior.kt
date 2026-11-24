package ca.towerpulse.gameplay.enemy

/** Light boss modifiers. */
object BossBehavior {
    const val HP_MULT = 1.0f
    const val SPEED_MULT = 1.0f
    fun threatScore(hp: Float, speed: Float): Float = hp * 0.01f + speed
}
