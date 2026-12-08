# 04. Data model

## Firestore
| Path | Fields |
|---|---|
| `users/{uid}` | displayName, phone, photoUrl, createdAt, fcmTokens[] |
| `devices/{deviceId}` | ownerUid, name, model, createdAt, settings{remoteRingEnabled, remoteMessageEnabled, sharingPaused}, status{lastSeen, batteryPct, isCharging, isLost} |
| `deviceViewers/{deviceId}` | uids[] (owner + members allowed to view; **written by Cloud Functions only**) |
| `groups/{groupId}` | name, ownerUid, createdAt |
| `groups/{groupId}/members/{uid}` | role, joinedAt, shareDeviceIds[] |
| `invites/{code}` | groupId, createdBy, expiresAt, usedBy |
| `sosEvents/{eventId}` | uid, deviceId, startedAt, endedAt, message, lastLocation{lat,lng,accuracy,ts}, batteryPct, recipientUids[] (**set by `onSosCreated`**) |
| `sosEvents/{eventId}/recipients/{uid}` | delivered, acknowledgedAt, response |
| `commands/{commandId}` | targetDeviceId, issuedByUid, type (RING, MESSAGE, LOCATE, MARK_LOST, STOP_RING), payload, createdAt, status |
| `geofences/{id}` | groupId, name, center, radiusMeters, notifyOn, deviceIds[] |
| `locationHistory/{deviceId}/points/{pointId}` | lat, lng, accuracy, speed, ts, batteryPct |

## Realtime Database (live state)
```
/live/{deviceId}:     { lat, lng, accuracy, speed, bearing, ts, batteryPct }
/presence/{deviceId}: { online, lastSeen }
/access/{deviceId}/{uid}: true     (maintained by Cloud Functions)
```
Presence uses `onDisconnect` to mark offline. History is batched from `/live` into Firestore.

## Room (local)
`pending_location`: id, lat, lng, accuracy, speed, ts, batteryPct, synced. Inserted on every fix, uploaded when online, pruned after sync.
