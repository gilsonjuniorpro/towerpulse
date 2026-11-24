package ca.towerpulse.gameplay.loadout

import ca.towerpulse.gameplay.tower.TowerKind

/** Special tower family for loadout select. */
enum class LoadoutFamily(
    val id: String,
    val displayName: String,
    val primary: TowerKind,
) {
    AEGIS("aegis", "Aegis", TowerKind.KINETIC),
    FROST("frost", "Frost", TowerKind.SLOW),
    BREACH("breach", "Breach", TowerKind.SPLASH),
}
