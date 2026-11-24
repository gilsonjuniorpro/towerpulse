# Tower Pulse roadmap (200+ PR slices)

Living map of Phase 1 work. Status: `todo` | `doing` | `done`.
Each slice is one small PR (one intent, testable). Titles follow Spacewar style.

Application id: `ca.towerpulse` · Landscape · Pulse package: `ca.towerpulse.pulse`

## Seed (done before numbered feature slices)

| ID | Slice | Status |
|---:|---|---|
| S0 | Filter-repo Pulse history from Spacewar onto `main` | done |
| S1 | Rename `spacewar.ca.pulse` → `ca.towerpulse.pulse` | done |

## 001–020 · Bootstrap & CI

| ID | Slice | Status |
|---:|---|---|
| 001 | Document seed evidence + project README stub | done |
| 002 | Add Gradle wrapper, root settings, version catalog | done |
| 003 | Add `:app` Android module (AGP, Kotlin 2.x, minSdk 30) | done |
| 004 | Wire Compose + Material 3 dependencies | done |
| 005 | Wire Room + KSP dependencies | done |
| 006 | Add empty `MainActivity` + landscape manifest | done |
| 007 | Add `en` / `pt-BR` / `es` / `fr` string skeletons | done |
| 008 | Add GitHub Actions unit-test workflow | done |
| 009 | Add nightly / labeled androidTest emulator job | todo |
| 010 | Add `.gitignore`, `proguard-rules`, debug signing note | done |
| 011 | Document design tokens (sci-fi industrial cold) | todo |
| 012 | Document atlas plan (towers, enemies, tiles, FX) | todo |
| 013 | Add `docs/DESIGN.md` moodboard + motion rules | todo |
| 014 | Smoke `assembleDebug` on CI | done |
| 015 | Keep Pulse JVM tests runnable under new package | done |
| 016 | Add application theme (no generic purple) | done |
| 017 | Add vector launcher icon placeholder | done |
| 018 | Add README run / test / architecture sections | todo |
| 019 | Add screenshot placeholders folder | todo |
| 020 | Gate merge: unit tests must pass | todo |

## 021–050 · TD foundations (grid, path, waves, base, gold)

| ID | Slice | Status |
|---:|---|---|
| 021 | Add `BooleanGrid` level mask helper for build slots | done |
| 022 | Add build-slot model (row/col + world rect) | done |
| 023 | Add path waypoints model from A* result | done |
| 024 | Unit-test A* open grid route | done |
| 025 | Unit-test A* blocked / alternate route | done |
| 026 | Add wave clock (FixedStep 60 tick source) | done |
| 027 | Add spawn scheduler (timing, queue size) | done |
| 028 | Unit-test spawn timing with fixed seed | done |
| 029 | Add base lives model + lose when 0 | done |
| 030 | Add gold wallet (earn / spend rules) | done |
| 031 | Unit-test insufficient gold rejects buy | done |
| 032 | Add sell / refund rule | done |
| 033 | Add `DefenseLoop` stub on GL thread | done |
| 034 | Add `PulseDefenseActivity` boot (letterbox 800×480) | done |
| 035 | Load empty TileMap stage for sector 1 fixture | done |
| 036 | Place tower on valid slot only | done |
| 037 | Reject invalid / occupied slot | done |
| 038 | Unit-test slot occupancy | done |
| 039 | Add enemy move-along-path stepper | done |
| 040 | Leak enemy to base decrements lives | done |
| 041 | Wave clear when queue empty and spawns done | done |
| 042 | Win when all waves cleared with lives > 0 | done |
| 043 | Add match speed x1 / x2 multiplier | done |
| 044 | Pause freezes sim, not Compose menus | done |
| 045 | Unit-test pause does not mutate gold/lives | done |
| 046 | HUD overlay chrome: gold, lives, wave | done |
| 047 | HUD next-wave + speed + pause hotspots | done |
| 048 | Letterbox-safe overlay hit-test regression | done |
| 049 | Screen shake visual-only on base hit | done |
| 050 | Integration fixture: boot match with seed | done |

## 051–090 · Towers, targeting, pools, FX

| ID | Slice | Status |
|---:|---|---|
| 051 | Tower kind catalog: kinetic / slow / splash | done |
| 052 | Unit-test tower catalog stats | done |
| 053 | Tower instance + upgrade rank fields | done |
| 054 | Targeting: closest | todo |
| 055 | Targeting: first / last on path | todo |
| 056 | Targeting: strongest | todo |
| 057 | Unit-test targeting modes | todo |
| 058 | Projectile pool (`RecyclePool`) | todo |
| 059 | Unit-test projectile recycle | todo |
| 060 | Kinetic fire + hit damage | todo |
| 061 | Slow tower applies move multiplier | todo |
| 062 | Splash tower AoE damage | todo |
| 063 | Unit-test splash radius damage | todo |
| 064 | Range check before fire | todo |
| 065 | Fire cooldown / rate | todo |
| 066 | Muzzle flash FX batch | todo |
| 067 | Impact spark FX batch | todo |
| 068 | PointLight muzzle accent | todo |
| 069 | Tower idle / attack visual states | todo |
| 070 | Tower upgrade pulse motion | todo |
| 071 | Buy tower spends gold | todo |
| 072 | Upgrade tower spends gold | todo |
| 073 | Sell tower refunds partial gold | todo |
| 074 | Unit-test economy buy/upgrade/sell | todo |
| 075 | Tower silhouette atlas frames (kinetic) | todo |
| 076 | Tower silhouette atlas frames (slow) | todo |
| 077 | Tower silhouette atlas frames (splash) | todo |
| 078 | Special family A loadout hook | todo |
| 079 | Special family B loadout hook | todo |
| 080 | Special family C loadout hook | todo |
| 081 | CollisionWorld projectile ↔ enemy | todo |
| 082 | Pool enemy recycle on death | todo |
| 083 | Death dissolve FX | todo |
| 084 | Build SFX via Mixer | todo |
| 085 | Shoot SFX via Mixer | todo |
| 086 | Death SFX via Mixer | todo |
| 087 | Accuracy stat (hits / shots) | todo |
| 088 | Result card fields stub | todo |
| 089 | Tower range ring preview on select | todo |
| 090 | Instrument: place tower valid/invalid | todo |

## 091–120 · Enemies, biomes, 15 levels

| ID | Slice | Status |
|---:|---|---|
| 091 | Enemy kinds: tank, fast, swarm, armored, boss | todo |
| 092 | Unit-test enemy catalog stats | todo |
| 093 | Enemy glyph atlas (readable silhouettes) | todo |
| 094 | Biome 1 tile set (hero sector polish) | todo |
| 095 | Biome 2–5 tile sets (same language) | todo |
| 096 | Sector / biome catalog (5 sectors) | todo |
| 097 | Levels 1–3 catalog (sector 1) | todo |
| 098 | Levels 4–6 catalog (sector 2) | todo |
| 099 | Levels 7–9 catalog (sector 3) | todo |
| 100 | Levels 10–12 catalog (sector 4) | todo |
| 101 | Levels 13–15 catalog (sector 5) | todo |
| 102 | Unit-test 15 levels present + wave counts | todo |
| 103 | TMX map for level 1 (hero) | todo |
| 104 | TMX maps levels 2–3 | todo |
| 105 | TMX maps levels 4–6 | todo |
| 106 | TMX maps levels 7–9 | todo |
| 107 | TMX maps levels 10–12 | todo |
| 108 | TMX maps levels 13–15 | todo |
| 109 | Parallax background layers per biome | todo |
| 110 | Wave portal spawn FX | todo |
| 111 | Boss light enemy behavior | todo |
| 112 | Armored resists kinetic partially | todo |
| 113 | Swarm pack spawn pattern | todo |
| 114 | Music bed per sector via Mixer | todo |
| 115 | Wave clear SFX | todo |
| 116 | Level select data → Compose | todo |
| 117 | Unlock gate: clear N to open N+1 | todo |
| 118 | Unit-test unlock rules | todo |
| 119 | Instrument: complete wave 1 fixture | todo |
| 120 | Hero sector visual polish pass | todo |

## 121–150 · Meta (credits, upgrades, skins, stars, Room, daily)

| ID | Slice | Status |
|---:|---|---|
| 121 | Star rating rules from lives + waves | todo |
| 122 | Unit-test star rating | todo |
| 123 | Credits earn on victory | todo |
| 124 | Room entities: unlocks, stars, high scores | todo |
| 125 | Room DAOs + type converters | todo |
| 126 | Repository facade for save | todo |
| 127 | Persist stars after win | todo |
| 128 | Persist level unlock | todo |
| 129 | Instrument: Room unlock + stars | todo |
| 130 | Tower upgrade shop catalog | todo |
| 131 | Spend credits on upgrades | todo |
| 132 | Unit-test upgrade purchase rules | todo |
| 133 | Tower skin catalog (3 families) | todo |
| 134 | Unlock / equip skin | todo |
| 135 | Daily challenge seed + modifier | todo |
| 136 | Daily reward credits | todo |
| 137 | High score per level | todo |
| 138 | Result card: score, waves, accuracy, credits, ★ | todo |
| 139 | Prefs: audio policy facade | todo |
| 140 | Prefs: last loadout | todo |
| 141 | Soft currency display on start | todo |
| 142 | Meta ViewModels (no GL state) | todo |
| 143 | Migration test for Room v1 | todo |
| 144 | Backup / clear save debug only | todo |
| 145 | Unit-test loot / credit tables | todo |
| 146 | Skin preview on tower select | todo |
| 147 | Upgrade ranks affect fire rate / damage | todo |
| 148 | Cap upgrade ranks | todo |
| 149 | Daily challenge entry from start | todo |
| 150 | Instrument: pause/resume meta intact | todo |

## 151–175 · Menus, i18n, settings, audio

| ID | Slice | Status |
|---:|---|---|
| 151 | Start screen Compose (brand hero) | todo |
| 152 | Tower / loadout select screen | todo |
| 153 | Level select screen (campaign) | todo |
| 154 | Settings screen | todo |
| 155 | Audio cycle: SFX / music / mute | todo |
| 156 | How to Play screen | todo |
| 157 | Scores screen (local) | todo |
| 158 | Achievements screen shell | todo |
| 159 | Result card Compose | todo |
| 160 | Navigation graph Compose | todo |
| 161 | `en` strings complete for menus | todo |
| 162 | `pt-BR` strings complete | todo |
| 163 | `es` strings complete | todo |
| 164 | `fr` strings complete | todo |
| 165 | Instrument: locale smoke pt-BR | todo |
| 166 | Font scale a11y pass | todo |
| 167 | Landscape lock all activities | todo |
| 168 | System bars / immersive match | todo |
| 169 | Start → loadout → level → match flow | todo |
| 170 | Quit match → level select | todo |
| 171 | Settings mute persists | todo |
| 172 | First-launch How to Play | todo |
| 173 | Menu motion (2–3 intentional) | todo |
| 174 | Content description for HUD controls | todo |
| 175 | Instrument: full boot flow | todo |

## 176–195 · Insane, achievements, local leaderboard, help

| ID | Slice | Status |
|---:|---|---|
| 176 | Unlock Insane after sector 15 clear | todo |
| 177 | Insane modifiers (denser waves) | todo |
| 178 | Campaign / Insane toggle on level select | todo |
| 179 | Unit-test Insane unlock gate | todo |
| 180 | Achievement: first win | todo |
| 181 | Achievement: 3★ any level | todo |
| 182 | Achievement: clear sector | todo |
| 183 | Achievement: spend credits | todo |
| 184 | Achievement: daily complete | todo |
| 185 | Persist achievements Room | todo |
| 186 | Local leaderboard sort | todo |
| 187 | How to Play content final | todo |
| 188 | Pause menu resume / quit | todo |
| 189 | Hard mode alias / copy | todo |
| 190 | Endless mode stub (optional) | todo |
| 191 | Endless scoring rules | todo |
| 192 | Unit-test endless wave ramp | todo |
| 193 | Achievement notifications UI | todo |
| 194 | Insane result card flag | todo |
| 195 | Instrument: Insane gated until clear | todo |

## 196–210+ · Polish, perf, a11y, ship docs

| ID | Slice | Status |
|---:|---|---|
| 196 | Hero sector final art pass | todo |
| 197 | Remaining sectors art consistency | todo |
| 198 | Perf: pool sizing under Insane | todo |
| 199 | Perf: draw call / batch audit | todo |
| 200 | a11y: large font HUD layout | todo |
| 201 | a11y: contrast pass | todo |
| 202 | README screenshots | todo |
| 203 | README architecture + Pulse link | todo |
| 204 | `docs/DESIGN.md` final | todo |
| 205 | CI androidTest green on API 30 | todo |
| 206 | Release signing notes (no secrets) | todo |
| 207 | Version 1.0.0 changelog | todo |
| 208 | Play store listing copy draft | todo |
| 209 | Final acceptance checklist in README | todo |
| 210 | Ship tag v1.0.0 | todo |

## Rules

- Never mix engine rename with gameplay in one PR.
- Every logic PR ships tests in the same PR.
- Prefer `docs/...` PRs when only documentation changes.
- Do not mention AI / Cursor / prompts in README, commits, or PRs.
- Keep `main` green: `testDebugUnitTest` + `assembleDebug`.
- No direct commits on `main` after seed; land via PR only.
