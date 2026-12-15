# Cloud Functions

TypeScript functions for SOS fan-out, remote commands, geofencing, cleanup and secure pairing. See [docs/07-backend.md](../docs/07-backend.md).

## Layout
```
functions/
  src/
    index.ts      # Entrypoint (empty exports for now)
    sos.ts        # planned
    commands.ts   # planned
    geofence.ts   # planned
    invites.ts    # planned
    cleanup.ts    # planned
  package.json
  tsconfig.json
  jest.config.js
  .eslintrc.js
  .prettierrc
```

## Setup
```bash
cd functions
npm install
npm run build
npm test
```

Set the Cloud Functions region in `src/index.ts` after choosing it in [docs/00-setup-checklist.md](../docs/00-setup-checklist.md).

## Commands
```bash
npm run build
npm run lint
npm test
npm run serve          # build + emulators
firebase deploy --only functions
```

## Rules
- Fan-out fields (`deviceViewers`, `/access`, `recipientUids`) are written **only** by Cloud Functions, never by clients.
- Validate permissions server-side; never trust client claims.
