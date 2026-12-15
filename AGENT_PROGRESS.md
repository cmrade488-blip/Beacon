# AGENT_PROGRESS.md

**Purpose:** Continuity file for AI agents (and humans) working on Beacon.
Read this first, then [AGENTS.md](AGENTS.md), then the relevant phase task file.

**Last updated:** 2026-12-15 (session 3)  
**Updated by:** Agent session (Grok)  
**Current phase:** Phase 0 — Setup  
**Branch convention:** `feature/T<phase>.<n>-short-name`  
**Application ID / package:** `com.wagon.beacon`

---

## Status at a glance

| Task | Status | Notes |
|------|--------|-------|
| T0.1 Gradle wrapper + first build | **Blocked (local)** | `gradle-wrapper.properties` committed (8.10.2). Still need `gradlew`, `gradlew.bat`, and `gradle-wrapper.jar` from local `gradle wrapper`. CI waits for `android/gradlew`. |
| T0.2 Application ID rename | **Done** | `com.wagon.beacon` — namespace, applicationId, all Kotlin sources + tests moved. Docs updated. Clean any leftover empty `com/example` dirs if they remain. |
| T0.3 Static analysis (ktlint + detekt) | **Done (code)** | Plugins + detekt.yml + CI. Verify after T0.1. |
| T0.4 Firebase wiring | **Blocked (human)** | Register Android app as `com.wagon.beacon` in Firebase; add `google-services.json` + `MAPS_API_KEY` in `local.properties`. |
| T0.5 Functions project | **Done** | TypeScript Node 20 scaffold. |
| T0.6 Rules tests green | **Not started** | Need emulators + local run. |
| T0.7 Navigation shell + theme | **Done** | Under `com.wagon.beacon`. |

---

## What was implemented (all sessions)

### Session 1
- AGENT_PROGRESS.md, T0.7 navigation, T0.5 functions scaffold

### Session 2
- T0.1 partial (wrapper properties), T0.3 ktlint/detekt, BeaconNavHostTest, CI updates

### Session 3 (this update) — T0.2
- `applicationId` + `namespace` → `com.wagon.beacon`
- All main/test/androidTest sources moved to `com/wagon/beacon/...`
- Package declarations and R imports updated
- Old `com/example/beacon` Kotlin sources deleted
- `android/README.md`, `AGENTS.md`, phase-0, this file updated

---

## What to do next (recommended order)

### Human / local machine
1. **T0.1** — Generate Gradle wrapper and first build:
   ```bash
   cd android
   gradle wrapper --gradle-version 8.10.2
   ./gradlew assemblePlayDebug testPlayDebugUnitTest lintPlayDebug ktlintCheck detekt
   ```
   Commit `gradlew`, `gradlew.bat`, `gradle/wrapper/gradle-wrapper.jar`.

2. **T0.4** — In Firebase Console, add Android app with package `com.wagon.beacon`, download `google-services.json` → `android/app/`. Set `MAPS_API_KEY` in `android/local.properties`. Restrict Maps key to this package + SHA-1.

3. Optional: delete any leftover empty dirs under `android/app/src/**/com/example/` if still present.

4. `cd functions && npm install` and commit `package-lock.json`.

### Next agent tasks (after T0.1)
5. Confirm static analysis green; fix ktlint/detekt findings if any.
6. Run `BeaconNavHostTest` on emulator.
7. **T0.6** rules tests with emulators.
8. **Phase 1** — `docs/tasks/phase-1.md`.

### Do not start yet
- Location service (Phase 2), live map (Phase 3), SOS (Phase 5)

---

## Architecture reminders

- `ui → domain → data`. UI never talks to Firebase directly.
- Fan-out fields written **only** by Cloud Functions.
- No covert tracking; persistent sharing notification is mandatory.
- Never commit secrets.

---

## How to update this file

1. Mark tasks Done / Partial / Blocked.
2. List files changed.
3. Rewrite "What to do next".
4. Bump **Last updated** / **Updated by**.
