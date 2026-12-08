# 13. Contracts

Single source of truth for data exchanged between the app, Realtime Database, Firestore and Cloud Functions. Change here first, then in code.

## 1. FCM messages
All are **data-only, high priority** messages. All values are strings (FCM requirement); numbers are sent as strings and parsed.

### `SOS_ALERT` (to each recipient)
```json
{
  "type": "SOS_ALERT",
  "eventId": "string",
  "senderUid": "string",
  "senderName": "string",
  "deviceId": "string",
  "lat": "6.4541",
  "lng": "3.3947",
  "accuracyM": "12",
  "batteryPct": "18",
  "message": "optional text",
  "ts": "1765180000000"
}
```
Client: show full-screen notification (channel `sos_alerts`, max importance), action **Open live map** deep-links to `beacon://sos/{eventId}`.

### `SOS_ENDED`
`{ "type": "SOS_ENDED", "eventId": "string", "endedByUid": "string", "ts": "..." }`

### `SOS_ACK` (to sender)
`{ "type": "SOS_ACK", "eventId": "string", "responderUid": "string", "responderName": "string", "response": "ON_MY_WAY|CALLED_EMERGENCY|SEEN", "ts": "..." }`

### `DEVICE_COMMAND` (to target device)
```json
{
  "type": "DEVICE_COMMAND",
  "commandId": "string",
  "command": "RING | STOP_RING | MESSAGE | LOCATE | MARK_LOST | UNMARK_LOST",
  "issuedByUid": "string",
  "issuedByName": "string",
  "text": "optional, for MESSAGE (max 200 chars)",
  "contactPhone": "optional, for MESSAGE",
  "expiresAt": "1765266400000"
}
```
Client must ignore commands whose `expiresAt` has passed and must ignore commands for features the owner has disabled in device settings.

### `ALERT` (geofence, low battery, offline)
`{ "type": "ALERT", "kind": "GEOFENCE_ENTER|GEOFENCE_EXIT|LOW_BATTERY|DEVICE_OFFLINE", "deviceId": "...", "deviceName": "...", "detail": "zone name or battery %", "lat": "...", "lng": "...", "ts": "..." }`

## 2. Callable Cloud Functions
Region: set once in `functions/src/index.ts` (use the region closest to users). All require auth. Errors use Firebase `HttpsError` codes.

| Function | Request | Response | Errors |
|---|---|---|---|
| `createInvite` | `{ groupId }` | `{ code, expiresAt }` | `permission-denied` (not owner), `resource-exhausted` (rate limit) |
| `acceptInvite` | `{ code, deviceIdsToShare?: string[] }` | `{ groupId }` | `not-found`, `failed-precondition` (expired or used) |
| `reportCommandStatus` | `{ commandId, status: "DELIVERED"|"DONE"|"FAILED", detail? }` | `{}` | `permission-denied` (caller is not target device owner) |
| `registerFcmToken` | `{ token, deviceId }` | `{}` | |
| `deleteUserData` | `{}` | `{ deletedAt }` | |
| `exportUserData` | `{}` | `{ url, expiresAt }` | |

## 3. Realtime Database
```
/live/{deviceId}:      { lat:number, lng:number, accuracy:number, speed:number, bearing:number, ts:number(ms), batteryPct:number }
/presence/{deviceId}:  { online:boolean, lastSeen:number(ms) }
/access/{deviceId}/{uid}: true        // written by functions only
```
Write rate limits: normal mode at most 1 write per 5 s per device; SOS or lost mode at most 1 per 2 s.

## 4. Command lifecycle
```
PENDING --(onCommandCreated validates, sends FCM)--> SENT
SENT --(device receives)--> DELIVERED --(action done)--> DONE
any --(validation fails or timeout)--> FAILED | EXPIRED
```
Expiry: 24 h. A `STOP_RING` supersedes an active `RING`.

## 5. SOS lifecycle
```
ACTIVE --(sender ends or authorized contact ends)--> ENDED
ACTIVE --(no update for 6 h)--> AUTO_ENDED   (scheduled function)
```
While ACTIVE the sender device uses high-rate tracking. Contacts see live position through `/live` (SOS makes the sender viewable by all recipients for the event's duration; revoked at end).

## 6. Deep links
`beacon://sos/{eventId}`, `beacon://device/{deviceId}`, `beacon://invite/{code}`

## 7. Notification channels
| Id | Importance | Use |
|---|---|---|
| `tracking` | LOW | Persistent "Sharing your location" notification |
| `sos_alerts` | MAX, full-screen, bypass DND where allowed | Incoming SOS |
| `device_commands` | HIGH | Remote message / ring |
| `alerts` | DEFAULT | Geofence, low battery, offline |

## 8. Update modes
| Mode | Moving | Stationary | Low battery (<15%) | SOS / Lost |
|---|---|---|---|---|
| Battery saver | 30 s | 300 s | 600 s | 10 s |
| Balanced (default) | 10 s | 120 s | 300 s | 5 s |
| High accuracy | 5 s | 60 s | 120 s | 3 s |
