# 07. Backend

## Cloud Functions
| Function | Trigger | Responsibility |
|---|---|---|
| `onSosCreated` | Firestore create `sosEvents` | Resolve recipients, send FCM, record delivery |
| `onSosUpdated` | Firestore update | Notify on end or acknowledgement |
| `onCommandCreated` | Firestore create `commands` | Validate permission, send FCM data message |
| `onLocationWrite` | RTDB write `/live/{id}` | Geofences and low-battery rules |
| `detectOffline` | Scheduled, 5 min | Flag silent devices, notify |
| `cleanupHistory` | Scheduled, daily | Delete points past retention |
| `deleteUserData` | Callable | Remove all user data |
| `createInvite` / `acceptInvite` | Callable | Secure pairing |

## Security rules principles
- Write only to your own devices' `/live` and history.
- Read a device's location only if you share a group with its owner **and** the owner included that device in `shareDeviceIds` (enforced via `/access`).
- Commands only by the owner or an owner-approved member, and only if the action is enabled on the device.
- SOS events readable only by the sender and group members.
- Invites are single-use and expire (24 h).

Rules live in [`/firebase`](../firebase/).

## Push design
- Data messages with `priority: high` for SOS and commands.
- Dedicated max-importance notification channel for SOS with full-screen intent.
- Store tokens per user; refresh on change; remove invalid tokens on send errors.
