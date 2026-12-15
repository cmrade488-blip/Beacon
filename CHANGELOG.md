# Changelog

All notable changes are documented here. Format based on [Keep a Changelog](https://keepachangelog.com/), versioning follows [SemVer](https://semver.org/).

## [Unreleased]
### Added
- Initial documentation, repository structure, security rules skeleton and CI workflow.
- AGENTS.md and CLAUDE.md for AI agents.
- Android Gradle scaffold (Compose, Hilt, Room, Firebase, Maps), play/direct flavors.
- Contracts (13), screen specs (14), setup checklist (00) and per-phase task backlog.
- Hardened Firestore rules (deviceViewers, recipientUids) with Jest rules tests.
- **AGENT_PROGRESS.md** — multi-agent handoff file tracking implemented work and next steps.
- **T0.7** Navigation shell: bottom bar (Map, Devices, Groups, Settings), placeholder screens, SOS FAB on Map, expanded Material 3 theme (Color / Type / Theme).
- **T0.7** Compose UI test `BeaconNavHostTest` for bottom navigation.
- **T0.5** Cloud Functions TypeScript scaffold (Node 20): package.json, tsconfig, ESLint, Prettier, Jest, empty `src/index.ts`.
- **T0.3** ktlint + detekt plugins, `config/detekt/detekt.yml`, CI static-analysis step.
- `gradle-wrapper.properties` (Gradle 8.10.2) — wrapper scripts/jar still need local generation (T0.1).
- Placeholder unit test for `testDebugUnitTest`.

### Changed
- **T0.2** Application ID and namespace renamed from `com.example.beacon` to **`com.wagon.beacon`**. All source and test packages updated.
