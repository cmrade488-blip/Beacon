# Phase 3: Live map

Docs: [14-screens S3, S4](../14-screens.md), [06 Maps](../06-android-implementation.md)
Depends on: Phase 2

- [ ] **T3.1 Map screen with satellite.** Maps Compose, `MapType.HYBRID`, map type toggle, my-location marker. **Done when:** map renders on device with the restricted key; toggle works.
- [ ] **T3.2 Observe live positions.** `ObserveGroupLocations` use case exposes Flow of devices the user may view (RTDB listeners with lifecycle-aware collection). **Done when:** unit tests with fakes; listeners removed when screen leaves composition.
- [ ] **T3.3 Markers and animation.** Smooth marker movement, stale state after 5 minutes, battery ring. **Done when:** screenshot or UI test shows stale and fresh markers.
- [ ] **T3.4 Trail.** Polyline of last N points per selected device. **Done when:** trail updates live and is capped.
- [ ] **T3.5 Device list sheet.** Status, last seen, battery, accuracy; tap to focus. **Done when:** UI tests pass.
- [ ] **T3.6 Device detail (S4) read-only.** Info and mini map; action buttons present but disabled until Phase 6. **Done when:** navigation from list and marker works.
- [ ] **T3.7 Empty, offline and permission banners.** **Done when:** each state has a Compose test.
