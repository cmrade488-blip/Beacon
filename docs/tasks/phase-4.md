# Phase 4: Groups and pairing

Docs: [05 pairing](../05-flows.md), [13 callables](../13-contracts.md), [14 S8](../14-screens.md)
Depends on: T1.7

- [ ] **T4.1 Groups CRUD.** Create group, list, rename, delete (owner). **Done when:** rules tests pass.
- [ ] **T4.2 `createInvite` function.** Single-use code, 24 h expiry, rate limit. **Done when:** function tests for owner-only, expiry, rate limit.
- [ ] **T4.3 `acceptInvite` function.** Validates code, adds member, links chosen devices, updates `deviceViewers` and `/access`. **Done when:** tests cover used code, expired code, double accept.
- [ ] **T4.4 Invite UI.** QR generation, short code, share sheet. **Done when:** QR scans on a second device.
- [ ] **T4.5 Join UI.** Scan (ML Kit) or enter code; consent screen listing exactly what will be shared; accept or decline. **Done when:** declining changes nothing in the backend.
- [ ] **T4.6 Sharing controls.** Per-group choice of shared devices; stop sharing immediately revokes viewing. **Done when:** after revoking, the other user's map drops the device within 10 s and rules test confirms access removal.
- [ ] **T4.7 Member management.** Leave group, remove member (owner), "new viewer" notification to the tracked person. **Done when:** notification sent on every new viewer.
