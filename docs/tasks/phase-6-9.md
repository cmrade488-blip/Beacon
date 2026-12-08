# Phases 6 to 9 (outline, expand into task lists when reached)

## Phase 6: Lost-device actions
- T6.1 Per-device opt-in toggles enforced in rules, functions and client
- T6.2 `onCommandCreated` + `reportCommandStatus`
- T6.3 RING (alarm stream, max volume, Stop button, STOP_RING)
- T6.4 MESSAGE (lock-screen notification and activity)
- T6.5 LOCATE (immediate high-accuracy fix)
- T6.6 MARK_LOST / UNMARK_LOST (high-rate mode)
- T6.7 Command status UI and audit log
Done when: all commands work with the target on silent and locked, and are rejected when disabled or expired.

## Phase 7: Resilience
- T7.1 Offline SOS fallback (pre-filled SMS intent in `play`; direct SMS in `direct`)
- T7.2 Low-battery alerts at 15% and 5% with last known location
- T7.3 `BootReceiver` restart
- T7.4 Watchdog worker and "Tracking health" screen
- T7.5 OEM battery guidance (Tecno, Infinix, Itel, Xiaomi, Oppo, Vivo, Samsung)
- T7.6 `detectOffline` scheduled function

## Phase 8: Extras
- T8.1 Geofences (device API + function backup)
- T8.2 History and replay (S9)
- T8.3 Widgets, quick settings tile
- T8.4 Data export

## Phase 9: Release
- T9.1 Security review, rules audit
- T9.2 Battery tuning on real devices
- T9.3 Play declarations, Data safety, privacy policy, demo videos ([legal checklists](../legal/))
- T9.4 Closed testing and staged rollout
