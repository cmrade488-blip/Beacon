# AGENT_PROGRESS.md

**Purpose:** Continuity file for AI agents (and humans) working on Beacon.
Read this first, then [AGENTS.md](AGENTS.md), then the relevant phase task file.

**Last updated:** 2026-12-15  
**Updated by:** Agent session (Grok)  
**Current phase:** Phase 0 — Setup  
**Branch convention:** `feature/T<phase>.<n>-short-name`

---

## Status at a glance

| Task | Status | Notes |
|------|--------|-------|
| T0.1 Gradle wrapper + first build | **Blocked** | Needs local `gradle wrapper --gradle-version 8.10.2` (binary jar). Properties file can be added; jar must be generated on a machine with Gradle. |
| T0.2 Application ID rename | **Blocked (human)** | Owner must choose package (see docs/00-setup-checklist.md). Still `com.example.beacon`. |
| T0.3 Static analysis (ktlint + detekt) | **Not started** | Add configs + CI steps after T0.1. |
| T0.4 Firebase wiring | **Blocked (human)** | Needs `google-services.json` + `local.properties` MAPS_API_KEY. |
| T0.5 Functions project | **Done** | TypeScript Node 20 scaffold: package.json, tsconfig, ESLint, Prettier, Jest, empty `src/index.ts`. |
| T0.6 Rules tests green | **Not started** | `firebase/test` exists; run and fix if needed after emulators available. |
| T0.7 Navigation shell + theme | **Done** | Bottom nav (Map, Devices, Groups, Settings), placeholder screens, expanded theme (Color/Type/Theme). |

---

## What was implemented this session

### 1. AGENT_PROGRESS.md (this file)
Handoff document so the next agent knows exactly where work stopped.

### 2. T0.7 — Navigation shell and theme
**Files added/updated:**
- `android/app/src/main/java/com/example/beacon/ui/navigation/Routes.kt`
- `android/app/src/main/java/com/example/beacon/ui/navigation/BeaconNavHost.kt`
- `android/app/src/main/java/com/example/beacon/ui/map/MapScreen.kt` (placeholder S3)
- `android/app/src/main/java/com/example/beacon/ui/devices/DevicesScreen.kt` (placeholder S7)
- `android/app/src/main/java/com/example/beacon/ui/groups/GroupsScreen.kt` (placeholder S8)
- `android/app/src/main/java/com/example/beacon/ui/settings/SettingsScreen.kt` (placeholder S11)
- `android/app/src/main/java/com/example/beacon/ui/theme/Color.kt`
- `android/app/src/main/java/com/example/beacon/ui/theme/Type.kt`
- `android/app/src/main/java/com/example/beacon/ui/theme/Theme.kt` (updated)
- `android/app/src/main/java/com/example/beacon/MainActivity.kt` (uses NavHost)
- `android/app/src/main/res/values/strings.xml` (nav labels)

**Behavior:**
- Bottom bar with 4 destinations matching docs/14-screens.md: Map (S3), Devices (S7), Groups (S8), Settings (S11).
- Each screen is a simple placeholder with title + short description.
- Theme uses Material 3 with Beacon primary/error colors and proper typography.

**Done when check (T0.7):** App navigates between placeholders. Compose UI test still pending (add after T0.1 so Gradle can run tests).

### 3. T0.5 — Functions project scaffold
**Files added:**
- `functions/package.json`
- `functions/tsconfig.json`
- `functions/tsconfig.dev.json`
- `functions/.eslintrc.js`
- `functions/.prettierrc`
- `functions/jest.config.js`
- `functions/src/index.ts` (empty exports, region placeholder)
- Updated `functions/README.md`

**Done when check (T0.5):** `npm run build` and `npm test` should pass once `npm install` is run. CI job already gated on `functions/package.json`.

---

## What to do next (recommended order)

### Immediate (human or agent with local machine)
1. **T0.1** — On a machine with Gradle:
   ```bash
   cd android
   gradle wrapper --gradle-version 8.10.2
   ./gradlew assembleDebug testDebugUnitTest lintDebug
   ```
   Commit `gradlew`, `gradlew.bat`, `gradle/wrapper/`.

2. **T0.2** — Owner chooses application ID (e.g. `com.yourdomain.beacon`), then rename package/namespace/source folders and remove all `com.example`.

3. **T0.4** — Place `android/app/google-services.json` and set `MAPS_API_KEY` in `android/local.properties`.

### Next agent tasks (after T0.1)
4. **T0.3** — Add ktlint + detekt plugins, config files, wire into `./gradlew` and CI.
5. Add Compose UI test for navigation (closes remaining T0.7 Done-when).
6. **T0.6** — Run Firebase rules tests; fix until green.
7. Then move to **Phase 1** (`docs/tasks/phase-1.md`) — accounts and devices.

### Do not start yet
- Location foreground service (Phase 2)
- Live map / Maps Compose (Phase 3)
- SOS (Phase 5)
These depend on accounts, devices, and tracking core.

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
