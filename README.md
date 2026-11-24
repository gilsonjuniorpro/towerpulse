# Tower Pulse

[![Platform](https://img.shields.io/badge/platform-Android-green)](docs/ROADMAP.md)
[![Engine](https://img.shields.io/badge/engine-Pulse-blue)](docs/PULSE.md)

2D tower defense for Android, rendered with **Pulse** (original GLES 2 runtime). Landscape playfield with letterbox when the device aspect does not match. Application id: `ca.towerpulse`.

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

## Orientation

Fixed **landscape**. Combat hosts Pulse with `ResolutionFit.Letterbox` (target playfield 800×480).

## Playable demo (today)

Loop on device:

1. Launch → **PLAY** → pick an unlocked sector.
2. Choose Kinetic / Slow / Splash on the bottom bar, tap pads to build.
3. Survive the wave; victory banks stars/credits in Room and unlocks the next sector.
4. **HOW TO PLAY** on the start screen summarizes the controls.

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

## Architecture (Phase 1)

| Area | Package |
|---|---|
| Pulse engine | `ca.towerpulse.pulse` |
| Match host | `ca.towerpulse.match` (upcoming) |
| Gameplay catalogs | `ca.towerpulse.gameplay` (upcoming) |
| Room / prefs | `ca.towerpulse.repository` (upcoming) |
| Compose UI | `ca.towerpulse.ui` |

## License note

Pulse © 2026 Gilson Junior — see [NOTICE](NOTICE).
