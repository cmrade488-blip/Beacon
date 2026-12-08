# 00. Setup checklist (human tasks)

Complete before or during Phase 0. Agents cannot do these for you.

## Accounts and projects
- [ ] GitHub repo `cmrade488-blip/Beacon` exists and the agent/connector has write access (Contents: read and write)
- [ ] Google Cloud project created, billing enabled
- [ ] Firebase project created (link to the same Cloud project); **Blaze plan** enabled (needed for Cloud Functions)
- [ ] Firebase services enabled: Authentication (Email, Phone, Google), Firestore, Realtime Database, Cloud Messaging, Crashlytics
- [ ] Google Maps SDK for Android enabled; API key created and restricted (package name + SHA-1)
- [ ] Google Play Console developer account (one-time fee)

## Decisions to fill in
| Item | Current placeholder | Your value |
|---|---|---|
| Application ID / package | `com.example.beacon` | |
| Firebase project ID | `your-firebase-project-id` | |
| Security contact email | `security@example.com` | |
| Conduct contact email | `conduct@example.com` | |
| Store listing title | `Beacon: Family Safety & SOS` | |
| Cloud Functions region | not set | |
| Privacy policy URL | not set | |
| Emergency number default (by country) | not set | |

## Local files (never commit)
- [ ] `android/local.properties` from `local.properties.example`
- [ ] `android/app/google-services.json`
- [ ] `firebase/.firebaserc` from `.firebaserc.example`

## Debug signing
- [ ] Add debug SHA-1 to Firebase (Android app settings) and to the Maps API key restriction
