# Phase 5: SOS

Docs: [05 SOS](../05-flows.md), [13 FCM, SOS lifecycle](../13-contracts.md), [14 S5, S6](../14-screens.md)
Depends on: Phase 4, T2.3

- [ ] **T5.1 SOS use case.** `TriggerSos` creates `sosEvents`, forces high-rate tracking, includes fresh fix (re-request if older than 30 s). **Done when:** unit tests for fresh vs stale fix and mode switching.
- [ ] **T5.2 `BeaconMessagingService`.** Handle `SOS_ALERT`, `SOS_ENDED`, `SOS_ACK` data messages; create channels from 13-contracts. **Done when:** simulated messages produce the right notifications.
- [ ] **T5.3 `onSosCreated` function.** Resolve recipients from the sender's groups, write `recipientUids`, send FCM, record delivery, grant temporary viewing. **Done when:** function tests with emulator; unreachable tokens cleaned.
- [ ] **T5.4 SOS UI (S5).** Hold-to-confirm, countdown with cancel, active screen, end confirmation. **Done when:** Compose tests cover cancel at each stage.
- [ ] **T5.5 Incoming SOS UI (S6).** Full-screen intent over lock screen, mini map, acknowledgement buttons. **Done when:** works with screen locked on Android 13 and newer; acknowledgement reaches the sender within 3 s.
- [ ] **T5.6 End and auto-end.** Manual end by sender or authorized contact; `AUTO_ENDED` scheduled function after 6 h; revoke temporary viewing. **Done when:** function tests.
- [ ] **T5.7 SOS widget and quick access.** Home-screen widget and in-app entry (same hold-to-confirm). **Done when:** widget cannot trigger by single tap.
- [ ] **T5.8 End-to-end test.** Two devices: trigger, receive, acknowledge, end. **Done when:** within targets (push at most 3 s on good network); results recorded in docs/09-testing.md.
