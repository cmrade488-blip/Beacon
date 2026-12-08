# 09. Testing

| Level | Scope | Tools |
|---|---|---|
| Unit | Use cases, adaptive intervals, repositories | JUnit, MockK, Turbine |
| Integration | Room, Firebase emulator, Cloud Functions | Firebase Emulator Suite, Robolectric |
| UI | Compose screens, SOS hold-to-confirm, permission flows | Compose UI tests, Espresso |
| Field | Movement, long drain, poor connectivity | Real devices (Samsung, Tecno, Infinix, Xiaomi) |
| Reliability | Reboot, force-stop, Doze, standby | `adb shell dumpsys deviceidle` |
| Security | Rules, invite abuse, unauthorized reads | Firebase rules unit-testing |
| Beta | Staged rollout | Play Console internal and closed testing |

## Acceptance tests
- SOS reaches all contacts within 3 s on Wi-Fi and mobile data
- SOS with no data triggers SMS fallback
- Ring works on silent with screen locked
- Tracking resumes after reboot
- 8 h tracking in Balanced mode within battery target
- Uninvited user cannot read another user's location
