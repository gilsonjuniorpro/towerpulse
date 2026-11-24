package ca.towerpulse.gameplay.tower

/** Pure combat helpers for tower shots. */
object CombatMath {
    fun kineticDamage(base: Float, upgradeRank: Int): Float =
        base * (1f + 0.15f * upgradeRank)

    fun inRange(dx: Float, dy: Float, range: Float): Boolean =
        dx * dx + dy * dy <= range * range

    fun fireReady(cooldownRemaining: Float): Boolean = cooldownRemaining <= 0f

    fun splashDamageAtDistance(base: Float, distance: Float, radius: Float): Float {
        if (radius <= 0f || distance > radius) return 0f
        val falloff = 1f - (distance / radius)
        return base * falloff
    }

    fun applySlow(speed: Float, slowFactor: Float): Float =
        speed * slowFactor.coerceIn(0.05f, 1f)
}
