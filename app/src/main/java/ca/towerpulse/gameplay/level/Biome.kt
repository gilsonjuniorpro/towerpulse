package ca.towerpulse.gameplay.level

/** Campaign biome / sector backdrop. */
enum class Biome(
    val id: String,
    val displayName: String,
    val tintCyan: Float,
    val tintAmber: Float,
) {
    FORGE_YARD("forge_yard", "Forge Yard", 0.35f, 0.15f),
    ICE_RAIL("ice_rail", "Ice Rail", 0.55f, 0.05f),
    SLAG_BASIN("slag_basin", "Slag Basin", 0.2f, 0.45f),
    SIGNAL_MESH("signal_mesh", "Signal Mesh", 0.7f, 0.2f),
    VOID_DOCK("void_dock", "Void Dock", 0.25f, 0.1f),
}
