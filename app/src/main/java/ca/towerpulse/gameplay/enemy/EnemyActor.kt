package ca.towerpulse.gameplay.enemy

import ca.towerpulse.pulse.pool.Pool
import ca.towerpulse.pulse.pool.Poolable

/** Pooled enemy instance for the defense loop. */
class EnemyActor : Poolable {
    var id: String = ""
    var kind: EnemyKind = EnemyKind.SWARM
    var hp: Float = 0f
    var x: Float = 0f
    var y: Float = 0f
    var alive: Boolean = false

    fun spawn(id: String, kind: EnemyKind, x: Float, y: Float) {
        this.id = id
        this.kind = kind
        this.hp = kind.hp
        this.x = x
        this.y = y
        alive = true
    }

    override fun reset() {
        id = ""; hp = 0f; x = 0f; y = 0f; alive = false; kind = EnemyKind.SWARM
    }

    companion object {
        fun pool(): Pool<EnemyActor> = Pool(factory = { EnemyActor() })
    }
}
