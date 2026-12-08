# Firebase configuration

## Setup
1. Create a Firebase project; enable Authentication (email, phone, Google), Firestore, Realtime Database, Cloud Messaging, Cloud Functions (Blaze plan required for functions).
2. Install the CLI: `npm i -g firebase-tools`, then `firebase login`.
3. Set your project id in `.firebaserc` (`firebase use --add`).

## Files
- `firestore.rules`: Firestore security rules
- `database.rules.json`: Realtime Database rules
- `firestore.indexes.json`: composite indexes
- `firebase.json`: service configuration and emulators

## Deploy
```
firebase deploy --only firestore:rules,database,firestore:indexes
```

## Test rules locally
```
firebase emulators:start
```
Rules tests are required for every change (see CONTRIBUTING.md).
