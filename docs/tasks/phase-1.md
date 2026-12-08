# Phase 1: Accounts and devices

Docs: [02-requirements FR-1, FR-2](../02-requirements.md), [04-data-model](../04-data-model.md), [14-screens S2, S7](../14-screens.md)
Depends on: Phase 0

- [ ] **T1.1 Auth repository.** `AuthRepository` interface in domain, Firebase implementation in data. Email/password, Google, phone OTP, sign out, password reset. **Done when:** unit tests with fakes pass; manual sign-in works against the emulator or project.
- [ ] **T1.2 Auth screens (S2).** Sign in, sign up, reset; ViewModel with UI state; error and loading states. **Done when:** Compose tests cover success, wrong password, loading.
- [ ] **T1.3 User profile document.** Create `users/{uid}` on first sign-in. **Done when:** doc exists after sign-up; rules test confirms only the owner can read it.
- [ ] **T1.4 Device registration.** `RegisterDevice` use case creates `devices/{deviceId}` (ownerUid, name, model) and stores deviceId in DataStore. **Done when:** device appears in Firestore; second launch reuses the same id.
- [ ] **T1.5 FCM token registration.** `registerFcmToken` callable and token refresh handling. **Done when:** token stored under user; invalid tokens removed on send error (function test).
- [ ] **T1.6 Realtime Database rules + tests.** Add RTDB rules tests for `/live`, `/presence`, `/access`. **Done when:** stranger cannot read, owner can write, non-owner cannot write.
- [ ] **T1.7 `deviceViewers` and `/access` maintenance.** Functions keep `deviceViewers/{deviceId}.uids` and `/access` in sync with groups and sharing settings. **Done when:** function tests cover add member, remove member, stop sharing a device.
- [ ] **T1.8 Devices screen (S7) basics.** List own devices, rename, delete, per-device toggles (stored, not yet used). **Done when:** UI tests pass.
- [ ] **T1.9 Account deletion.** `deleteUserData` function removes user, devices, history, memberships, RTDB nodes. **Done when:** emulator test shows no data remains.
