# Tower Pulse design

Sci-fi industrial cold. Deep space ink, cyan/amber signal lights, metal panels,
crisp silhouettes. Not purple-on-white, not cream serif, not neon glow spam.

## Color tokens

| Token | Hex | Use |
|---|---|---|
| `tp.ink` | `#0B1220` | Background / void |
| `tp.panel` | `#152033` | Metal panels |
| `tp.cyan` | `#3DDCFF` | Primary signal / CTAs |
| `tp.amber` | `#FFB020` | Secondary / alerts |
| `tp.metal` | `#8A96A8` | Secondary copy |
| `tp.danger` | `#FF4D4D` | Lives / leaks |

## Motion (intentional, 2–3)

1. Wave portal spawn (scale + fade)
2. Tower place settle (short overshoot)
3. Upgrade pulse (ring expand once)

## Atlas plan

| Sheet | Contents | Size target |
|---|---|---|
| `towers` | Kinetic / Slow / Splash idle+attack+upgrade | 64–128px |
| `enemies` | Tank, fast, swarm, armored, boss glyphs | readable at 48–96px |
| `tiles` | Sector ground, path, build pads | 32px |
| `fx` | Muzzle, impact, death dissolve, portal | batched |

## Hero sector

Polish sector 1 first (ink panels + cyan path markers). Remaining 14 sectors
reuse the same language with biome tint shifts only.
