# PICO Spatial MVP — Human-in-the-Loop Cockpit

Technical MVP built for the **PICO Space Program** hackathon (Devpost ID: `1363313`, deadline: February 1, 2027).

## Architecture
- **Namespace:** `com.pico.spatialmvp`
- **Core modules:**
  - `MainActivity.kt` — minimal Android entry point (mock-ready)
  - `cockpit/CockpitFlow.kt` — human-in-the-loop approval model (`CockpitAction`)
- **CI/CD:** GitHub Actions (`.github/workflows/build-apk.yml`) with Java 17 (`actions/setup-java@v5`)

## Current Status
- [x] Repository initialized and linked to `main`
- [x] Android/Kotlin skeleton integrated and CI-verified
- [x] `app/build.gradle.kts` prepared for PICO Native Spatial SDK
- [x] Human-in-the-loop cockpit approval model committed (`CockpitFlow.kt`)
- [ ] Add PICO Native Spatial SDK Maven/AAR credentials from the developer portal
- [ ] Finalize Devpost submission (`1363313`)

## Workflow
Built strictly from Termux with git-centric versioning and CI verification on every push to `main`.
