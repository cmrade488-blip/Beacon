# Phase 0: Setup

Docs: [00-setup-checklist](../00-setup-checklist.md), [03-architecture](../03-architecture.md)

Progress handoff: see root [AGENT_PROGRESS.md](../../AGENT_PROGRESS.md).

- [ ] **T0.1 Gradle wrapper and first build.** Generate wrapper (`gradle wrapper --gradle-version 8.10.2`), commit it, bump `libs.versions.toml` to latest stable, build. Files: `android/gradle/wrapper/*`, `android/gradlew*`, `android/gradle/libs.versions.toml`. **Done when:** `./gradlew assembleDebug testDebugUnitTest lintDebug` passes and CI turns green. *(properties file committed; need `gradlew` + jar from local generation.)*
- [x] **T0.2 Application ID rename.** Replace `com.example.beacon` with the owner's chosen ID in Gradle, manifest namespace and source folders. **Done when:** build passes and no `com.example` remains (`grep -r com.example android`). *(Renamed to `com.wagon.beacon` 2026-12-15. Some empty `.gitkeep` paths may still sit under old folders — delete leftover `com/example` dirs if present.)*
- [x] **T0.3 Static analysis.** Add ktlint and detekt with config files; wire into CI. **Done when:** `./gradlew ktlintCheck detekt` runs in CI and fails on a deliberate violation. *(Plugins + detekt.yml + CI step committed 2026-12-15. Full verify after T0.1.)*
- [ ] **T0.4 Firebase wiring.** Using human-provided `google-services.json` (not committed), verify Firebase initializes in debug. **Done when:** app launches and a Crashlytics test event or Firebase init log appears.
- [x] **T0.5 Functions project.** Initialise `functions/` (TypeScript, Node 20, ESLint, Prettier, Jest), region set, empty `index.ts`. **Done when:** `npm run build` and `npm test` pass in CI. *(Scaffold committed 2026-12-15; run `npm install` then build/test to verify.)*
- [ ] **T0.6 Rules tests green.** Run `firebase/test` and fix rules or tests until passing. **Done when:** `npm test` in `firebase/test` passes and runs in CI via emulators.
- [x] **T0.7 Navigation shell and theme.** Compose `NavHost` with placeholder routes for S3, S7, S8, S11 and bottom bar. **Done when:** app navigates between placeholders; Compose UI test covers it. *(NavHost + placeholders + theme + `BeaconNavHostTest` under `com.wagon.beacon`.)* 
