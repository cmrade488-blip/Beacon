# Beacon

Real-time location sharing, SOS alerts and lost-device recovery for Android, built around **consent**: everyone who is tracked opts in and always sees a notification while sharing is on.

> "Beacon" is the project name. Use a distinctive store listing title, e.g. "Beacon: Family Safety & SOS".

## Features
- Live satellite map of paired devices with trails and presence
- One-tap SOS to all trusted contacts (location, battery, time)
- Lost-device actions: ring, show message, locate now, mark as lost
- Low-battery alerts, geofencing, location history and replay
- Offline queueing and SMS fallback

## Tech stack
| Area | Choice |
|---|---|
| App | Kotlin, Jetpack Compose, Hilt, Room, WorkManager |
| Map | Google Maps SDK + Maps Compose (Hybrid/Satellite) |
| Backend | Firebase: Auth, Firestore, Realtime Database, Cloud Functions (TypeScript), FCM |
| Min / Target SDK | 26 / latest stable |

## Repository layout
```
beacon/
├── android/      Android app (Kotlin, Compose)
├── functions/    Firebase Cloud Functions (TypeScript)
├── firebase/     Security rules, indexes, firebase.json
├── docs/         Full documentation, ADRs, legal templates
├── scripts/      Helper scripts
├── assets/       Screenshots and branding
└── .github/      CI, issue and PR templates
```

## Getting started
1. Read [docs/README.md](docs/README.md) for the documentation index.
2. Set up Firebase: see [firebase/README.md](firebase/README.md).
3. Build the app: see [android/README.md](android/README.md).
4. Deploy functions: see [functions/README.md](functions/README.md).

## Project status
Planning complete. Android scaffold and task backlog ready. Implementation follows the [roadmap](docs/10-roadmap.md) and [task backlog](docs/tasks/README.md). Current phase: **0. Setup**.

## Privacy and safety
Beacon must never be used for covert tracking. See [docs/08-privacy-and-compliance.md](docs/08-privacy-and-compliance.md) and [SECURITY.md](SECURITY.md).

## Contributing
See [CONTRIBUTING.md](CONTRIBUTING.md) and [CODE_OF_CONDUCT.md](CODE_OF_CONDUCT.md). AI agents: read [AGENTS.md](AGENTS.md) first.

## License
MIT. See [LICENSE](LICENSE).
