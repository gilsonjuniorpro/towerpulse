package ca.towerpulse.gameplay.enemy

/**
 * Enemy catalog for Phase 1 (5 kinds).
 */
enum class EnemyKind(
    val id: String,
    val hp: Float,
    val speed: Float,
    val reward: Int,
    val armor: Float = 0f,
) {
    TANK("tank", hp = 120f, speed = 28f, reward = 12, armor = 0.2f),
    FAST("fast", hp = 35f, speed = 70f, reward = 6),
    SWARM("swarm", hp = 18f, speed = 55f, reward = 3),
    ARMORED("armored", hp = 90f, speed = 32f, reward = 10, armor = 0.45f),
    BOSS("boss", hp = 400f, speed = 22f, reward = 50, armor = 0.25f),
}
