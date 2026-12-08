# Cloud Functions

TypeScript functions for SOS fan-out, remote commands, geofencing, cleanup and secure pairing. See [docs/07-backend.md](../docs/07-backend.md).

## Planned files
```
src/
  index.ts
  sos.ts
  commands.ts
  geofence.ts
  invites.ts
  cleanup.ts
```

## Setup
```
cd functions
npm init -y            # or generate with: firebase init functions (TypeScript)
npm install firebase-admin firebase-functions
```

## Commands
```
npm run build
firebase emulators:start
firebase deploy --only functions
```
