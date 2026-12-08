# Phase 2: Tracking core (riskiest, do first after Phase 1)

Docs: [05-flows tracking](../05-flows.md), [06-android-implementation](../06-android-implementation.md), [13-contracts RTDB and update modes](../13-contracts.md)
Depends on: T1.4

- [ ] **T2.1 Permission flow (S1).** Staged requests with the prominent disclosure before background location; state holder exposing granted/denied/permanent. **Done when:** UI test covers each state; background prompt never appears before disclosure acceptance.
- [ ] **T2.2 Room queue.** `pending_location` entity, DAO (insert, pending batch, mark synced, prune). **Done when:** DAO tests pass including ordering and pruning.
- [ ] **T2.3 LocationForegroundService.** Declared with `foregroundServiceType="location"`, notification channel `tracking`, persistent notification with Pause action, `FusedLocationProviderClient` updates saved to Room. **Done when:** on a real device with the screen off for 10 minutes, fixes keep arriving in Room at the configured interval.
- [ ] **T2.4 Adaptive intervals.** `UpdateModePolicy` implementing the table in 13-contracts (moving/stationary/low-battery/SOS). **Done when:** unit tests cover every cell of the table.
- [ ] **T2.5 Upload to `/live`.** Repository writes latest point to `/live/{deviceId}` honoring write rate limits; presence with `onDisconnect`. **Done when:** a second client sees updates within 5 s; killing the app flips presence to offline.
- [ ] **T2.6 Sync worker.** `SyncLocationsWorker` uploads queued points in batches to Firestore history; retries with backoff. **Done when:** airplane-mode test: points queued offline appear in order after reconnect, none lost or duplicated.
- [ ] **T2.7 Start/stop and pause.** UI toggle and notification action to start, pause, resume; pause is reflected in `devices.settings.sharingPaused`. **Done when:** pausing stops fixes and the paused flag is visible to viewers.
- [ ] **T2.8 Battery and status reporting.** Include battery level and charging state in points and device status. **Done when:** values appear in `/live` and `devices/{id}.status`.
