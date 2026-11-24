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
}
