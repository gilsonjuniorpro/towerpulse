package ca.towerpulse.gameplay.enemy

/** Spawn offsets for a swarm pack. */
object SwarmPack {
    fun offsets(count: Int, spacing: Float = 12f): List<Pair<Float, Float>> =
        List(count) { i -> (i * spacing) to 0f }
}
