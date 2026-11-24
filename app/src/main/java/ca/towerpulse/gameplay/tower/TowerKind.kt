package ca.towerpulse.gameplay.tower

/**
 * Catalog entry for a placeable tower family.
 */
enum class TowerKind(
    val id: String,
    val displayName: String,
    val cost: Int,
    val range: Float,
    val damage: Float,
    val fireCooldownSeconds: Float,
    val slowFactor: Float = 1f,
    val splashRadius: Float = 0f,
) {
    KINETIC(
        id = "kinetic",
        displayName = "Kinetic",
        cost = 50,
        range = 120f,
        damage = 12f,
        fireCooldownSeconds = 0.55f,
    ),
    SLOW(
        id = "slow",
        displayName = "Slow",
        cost = 65,
        range = 100f,
        damage = 4f,
        fireCooldownSeconds = 0.7f,
        slowFactor = 0.55f,
    ),
    SPLASH(
        id = "splash",
        displayName = "Splash",
        cost = 80,
        range = 110f,
        damage = 8f,
        fireCooldownSeconds = 0.85f,
        splashRadius = 48f,
    ),
}
