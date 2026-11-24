# Tower Pulse

[![Platform](https://img.shields.io/badge/platform-Android-green)](docs/ROADMAP.md)
[![Engine](https://img.shields.io/badge/engine-Pulse-blue)](docs/PULSE.md)
[![UI](https://img.shields.io/badge/UI-Jetpack%20Compose-4285F4)](app/src/main/java/ca/towerpulse/ui)

2D tower defense for Android, rendered with **Pulse** (original GLES 2 runtime). Landscape playfield with letterbox when the device aspect does not match. Application id: `ca.towerpulse`.

![Tower Pulse match: turrets tracking a mixed convoy along the neon lane toward the amber core](docs/screenshots/match.jpg)

## Screenshots

| Start | Sectors |
|---|---|
| ![Start screen with gradient title, live status chip and the Play / How to play panel](docs/screenshots/start.jpg) | ![Sector select grid with tier colors, stars per sector and the highlighted next sector](docs/screenshots/sectors.jpg) |
| **How to play** | **Victory** |
| ![How to play: swipeable step cards with icons and a page indicator](docs/screenshots/how-to-play.jpg) | ![Victory sheet with three stars, lives, accuracy and credits earned](docs/screenshots/victory.jpg) |

## Features

- **Neon-glass look:** dark aurora backdrop, frosted panels, cyan→violet accent and spring press feedback across the Compose menus.
- **Living battlefield:** a glowing lane with flowing chevrons, a spinning spawn portal and a pulsing hex core that flashes red when an enemy leaks.
- **Readable combat:**
  - Turrets rotate toward their target, flash on fire and show their range when placed.
  - Each enemy kind has its own silhouette, with HP bars, slow rings and projectile trails.
- **Three tower families:** Kinetic, Slow and Splash. Build cards dim when you can't afford them, and empty pads pulse in the selected tower's color.
- **Campaign progress:** stars, credits and unlocks are persisted with Room. A result sheet sums up each match.

## Playable demo (today)

Loop on device:

1. Launch → **PLAY** → pick an unlocked sector.
2. Choose Kinetic / Slow / Splash on the bottom dock, tap pads to build.
3. Use the round controls (top right) to change speed (1× → 2× → 3×) or pause.
4. Survive the wave; victory banks stars/credits in Room and unlocks the next sector.
5. **HOW TO PLAY** on the start screen summarizes the controls.

```bash
./gradlew :app:installDebug
adb shell am start -n ca.towerpulse/.ui.activities.MainActivity
```

Recent ship slices: combat (#268), menus (#269), Room progress (#270), match palette (#271), How to Play (#272).

## Run

```bash
./gradlew :app:assembleDebug
./gradlew :app:testDebugUnitTest
```

Open the project in Android Studio (Giraffe+ / AGP 9.x). Install the debug APK on a device or emulator API 30+.

## Orientation

Fixed **landscape**. Combat hosts Pulse with `ResolutionFit.Letterbox` (target playfield 800×480).

## Architecture (Phase 1)

| Area | Package | Notes |
|---|---|---|
| Pulse engine | `ca.towerpulse.pulse` | Scene graph, GLES 2 draw context, input, loop |
| Match host | `ca.towerpulse.match` | `DefenseLoop` simulation, `BattlefieldRenderer`, native HUD |
| Gameplay catalogs | `ca.towerpulse.gameplay` | Towers, enemies, waves, economy, meta |
| Room progress | `ca.towerpulse.data` | Unlocks, stars, credits |
| Compose UI | `ca.towerpulse.ui` | Start, Sectors, How to Play, theme |

The match renderer is purely visual: it reads `DefenseLoop` snapshots each frame and never mutates simulation state.

## Pulse history

This repository started from a `git filter-repo` of the Pulse engine commits (sources, JVM tests, `docs/PULSE.md`, `NOTICE`). Package rename: `spacewar.ca.pulse` → `ca.towerpulse.pulse` (PR #1).

Evidence:

```bash
git log --oneline --follow -- app/src/main/java/ca/towerpulse/pulse/Pulse.kt
# reaches: Add Pulse, an original 2D Kotlin runtime, so combat can leave AndEngine.

cat NOTICE
# Pulse 2D engine (original)
# Copyright (c) 2026 Gilson Junior
```

Engine index: [docs/PULSE.md](docs/PULSE.md) · In-tree README: [app/src/main/java/ca/towerpulse/pulse/README.md](app/src/main/java/ca/towerpulse/pulse/README.md)

## Roadmap

Phase 1 is tracked as **200+ small PRs** in [docs/ROADMAP.md](docs/ROADMAP.md).

## License note

Pulse © 2026 Gilson Junior — see [NOTICE](NOTICE).
