package ca.towerpulse.gameplay.enemy

/** Partial kinetic resistance for armored foes. */
object ArmorResist {
    fun apply(damage: Float, armor: Float, isKinetic: Boolean): Float {
        val factor = if (isKinetic) (1f - armor.coerceIn(0f, 0.9f)) else 1f
        return damage * factor
    }
}
