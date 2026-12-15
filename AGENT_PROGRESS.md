# AGENT_PROGRESS.md

**Purpose:** Continuity file for AI agents (and humans) working on Beacon.
Read this first, then [AGENTS.md](AGENTS.md), then the relevant phase task file.

**Last updated:** 2026-12-15 (session 2)  
**Updated by:** Agent session (Grok)  
**Current phase:** Phase 0 — Setup  
**Branch convention:** `feature/T<phase>.<n>-short-name`

---

## Status at a glance

| Task | Status | Notes |
|------|--------|-------|
| T0.1 Gradle wrapper + first build | **Blocked (local)** | `gradle-wrapper.properties` committed (8.10.2). Still need `gradlew`, `gradlew.bat`, and `gradle-wrapper.jar` from local `gradle wrapper`. CI waits for `android/gradlew`. |
| T0.2 Application ID rename | **Blocked (human)** | Owner must choose package (see docs/00-setup-checklist.md). Still `com.example.beacon`. |
| T0.3 Static analysis (ktlint + detekt) | **Done (code)** | Plugins in version catalog + root `build.gradle.kts`, `config/detekt/detekt.yml`, CI step. Verify with `./gradlew ktlintCheck detekt` after T0.1. |
| T0.4 Firebase wiring | **Blocked (human)** | Needs `google-services.json` + `local.properties` MAPS_API_KEY. |
| T0.5 Functions project | **Done** | TypeScript Node 20 scaffold. CI uses `npm install` until lockfile is committed. |
| T0.6 Rules tests green | **Not started** | Tests exist under `firebase/test`. Need emulators + local run to confirm green. |
| T0.7 Navigation shell + theme | **Done** | Bottom nav + placeholders + theme + `BeaconNavHostTest` (androidTest). Instrumented test needs device/emulator after T0.1. |

---

## What was implemented (all sessions)

### Session 1
- `AGENT_PROGRESS.md` created
- **T0.7** NavHost, Routes, Map/Devices/Groups/Settings placeholders, SOS FAB, Color/Type/Theme
- **T0.5** Functions TypeScript scaffold

### Session 2 (this update)
- **T0.1 partial:** `android/gradle/wrapper/gradle-wrapper.properties` (Gradle 8.10.2)
- **T0.3:** ktlint + detekt plugins, detekt config, CI static-analysis step
- **T0.7 complete:** `BeaconNavHostTest` Compose UI test
- Placeholder `ExampleUnitTest`
- CI: functions job uses `npm install` + `npm run build`
- Updated `docs/tasks/phase-0.md`, `CHANGELOG.md`

### Key files added this session
```
android/gradle/wrapper/gradle-wrapper.properties
android/config/detekt/detekt.yml
android/config/ktlint/editorconfig-snippet.md
android/app/src/androidTest/java/com/example/beacon/ui/navigation/BeaconNavHostTest.kt
android/app/src/test/java/com/example/beacon/ExampleUnitTest.kt
android/build.gradle.kts          (ktlint/detekt subproject config)
android/gradle/libs.versions.toml (ktlint/detekt plugins)
.github/workflows/android-ci.yml  (static analysis + functions build)
```

---

## What to do next (recommended order)

### Blocked on human / local machine
1. **T0.1** — Generate full Gradle wrapper:
   ```bash
   cd android
   gradle wrapper --gradle-version 8.10.2
   # or open in Android Studio and let it generate the wrapper
   ./gradlew assemblePlayDebug testPlayDebugUnitTest lintPlayDebug ktlintCheck detekt
   ```
   Commit: `gradlew`, `gradlew.bat`, `gradle/wrapper/gradle-wrapper.jar` (+ properties already present).

2. **T0.2** — Choose application ID (e.g. `com.yourname.beacon`), rename package/namespace/source folders, remove all `com.example`.

3. **T0.4** — Add `android/app/google-services.json` and `MAPS_API_KEY` in `android/local.properties` (never commit these).

4. **Functions lockfile** — `cd functions && npm install` and commit `package-lock.json` so CI can use `npm ci`.

### Next pure agent tasks (after T0.1)
5. Confirm T0.3 green: `./gradlew ktlintCheck detekt` — fix any findings.
6. Run instrumented `BeaconNavHostTest` on emulator/device.
7. **T0.6** — `cd firebase/test && npm install && npm test` (needs Firestore emulator). Fix rules/tests until green; optionally add emulator job to CI.
8. Then **Phase 1** — `docs/tasks/phase-1.md` (accounts and devices).

### Do not start yet
- Location foreground service (Phase 2)
- Live map / Maps Compose (Phase 3)
- SOS (Phase 5)

---

## Architecture reminders (from AGENTS.md)

- Dependency direction: `ui → domain → data`. UI never talks to Firebase directly.
- Fan-out data (`deviceViewers`, `/access`, `recipientUids`) is written **only** by Cloud Functions.
- No covert tracking. Persistent notification while sharing is on is mandatory.
- Never commit secrets (`google-services.json`, `local.properties`, keystores).

---

## How to update this file

When you finish work:
1. Mark tasks Done / Partial / Blocked in the table.
2. List files you added or changed under "What was implemented".
3. Rewrite "What to do next" so the following agent can continue without re-reading the whole repo.
4. Bump **Last updated** and **Updated by**.
