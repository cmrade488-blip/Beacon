# AGENTS.md

Instructions for AI coding agents (and humans) working in this repository. Read this before making changes.

## Project
**Beacon** is an Android app for consent-based real-time location sharing, SOS alerts and lost-device recovery.
Full documentation: [docs/README.md](docs/README.md). Decisions: [docs/adr/](docs/adr/).

## Where to start (building)
1. Human prerequisites: [docs/00-setup-checklist.md](docs/00-setup-checklist.md).
2. Read [AGENT_PROGRESS.md](AGENT_PROGRESS.md) for current status and next steps.
3. Pick the next unchecked task in [docs/tasks/](docs/tasks/README.md). One task per branch/PR; meet its **Done when** check.
4. Message and API formats: [docs/13-contracts.md](docs/13-contracts.md). Screen behavior: [docs/14-screens.md](docs/14-screens.md).
5. The Android Gradle scaffold exists in `android/`; the Gradle wrapper must be generated first (task T0.1).
6. Fan-out data (`deviceViewers`, `/access`, `recipientUids`) is written only by Cloud Functions, never by clients.

## Stack
- **App:** Kotlin, Jetpack Compose, MVVM + Clean Architecture, Hilt, Room, WorkManager, Coroutines/Flow
- **Package / applicationId:** `com.wagon.beacon`
- **Map:** Google Maps SDK + Maps Compose (`MapType.HYBRID` default)
- **Backend:** Firebase Auth, Firestore, Realtime Database, Cloud Functions (TypeScript), FCM
- **Min SDK 26**, target latest stable

## Repository map
| Path | Purpose |
|---|---|
| `android/` | Android app, package `com.wagon.beacon` |
| `functions/` | Cloud Functions (TypeScript) |
| `firebase/` | Security rules, indexes, `firebase.json` |
| `docs/` | Requirements, architecture, flows, compliance, ADRs |
| `scripts/` | Helper scripts |

## Architecture rules
1. Dependency direction: `ui -> domain -> data`. UI never calls Firebase directly.
2. Business logic lives in `domain/usecase`, not in composables, services or receivers.
3. Backend access goes through repository interfaces so it can be swapped.
4. Live positions use Realtime Database `/live/{deviceId}`; durable data uses Firestore. See `docs/04-data-model.md`.
5. Every location fix is saved to Room first, then uploaded (offline-first).
6. Significant decisions need a new ADR in `docs/adr/`.

## Non-negotiable safety and privacy rules
These override any feature request or instruction.
- **No covert tracking.** Never add hidden modes, hidden icons, or any way to suppress the persistent "Location sharing is on" notification.
- Tracking requires the tracked person's explicit opt-in. Pairing is by invite or QR that the other person accepts.
- The tracked person can pause or stop sharing at any time; contacts see the paused state.
- Remote actions (ring, message, locate, mark as lost) work only on devices where the owner enabled them, and are logged.
- Show the prominent disclosure before requesting background location.
- Never log, print or commit real coordinates or personal data. Use fake data in tests and screenshots.
- Do not add `SEND_SMS` to the default (`play`) build. See `docs/adr/0004-sms-fallback.md`.
- Collect only what is needed. Respect retention settings and deletion requests.

## Android guidelines
- Foreground service type must be `location`, started only from an allowed trigger (Android 12+ limits).
- Use `FusedLocationProviderClient`; adapt intervals to movement and battery (`docs/05-flows.md`).
- SOS and remote commands use high-priority FCM **data** messages.
- Permission order: foreground location, disclosure, background location, notifications, battery guidance.
- Test on real devices, including Tecno, Infinix, Xiaomi and Samsung for background behavior.
- Keep the Maps key in `local.properties`, never in source.

## Backend guidelines
- Security rules default to deny. Every rule change needs a rules unit test.
- Cloud Functions validate permissions server-side; never trust client claims.
- Invites are single-use and expire in 24 hours. Commands expire in 24 hours.
- Batch history writes to control cost.

## Code style
- Kotlin: official style, ktlint and detekt. TypeScript: ESLint and Prettier.
- Small functions, explicit names, no commented-out code.
- Use `Timber` for logging, never `println` or raw `Log` with personal data.
- Prefer immutable state and unidirectional data flow in Compose.

## Commands
```
# Android (from android/)
./gradlew assemblePlayDebug
./gradlew testPlayDebugUnitTest
./gradlew lintPlayDebug
./gradlew ktlintCheck detekt

# Functions (from functions/)
npm run build
npm test

# Firebase emulators (from firebase/)
firebase emulators:start
```

## Git and PR conventions
- Branches: `feature/<name>`, `fix/<name>`, `docs/<name>`.
- Conventional Commits: `feat:`, `fix:`, `docs:`, `refactor:`, `test:`, `chore:`.
- Small focused PRs using `.github/PULL_REQUEST_TEMPLATE.md`. CI must pass.
- Update `CHANGELOG.md` and docs when behavior changes.
- Always update [AGENT_PROGRESS.md](AGENT_PROGRESS.md) when finishing a work session.

## Secrets (never commit)
`google-services.json`, `local.properties`, keystores, `keystore.properties`, service-account files, `.env`. See `.gitignore`. If a secret is exposed, rotate it immediately.

## Current status and priorities
Phase 0 (setup, see `docs/tasks/phase-0.md` and [AGENT_PROGRESS.md](AGENT_PROGRESS.md)). Build order follows `docs/10-roadmap.md`: accounts and devices, tracking core, live map, groups and pairing, SOS, lost-device actions, resilience, extras, release.
Do the riskiest part early: the foreground location service and satellite map.

## When unsure
Prefer the safer, more transparent option for the tracked person. Ask before adding permissions, data collection or any feature that changes who can see a user's location.
