# 05. Key flows

## Pairing
1. Owner taps Invite; app creates `invites/{code}` and shows QR and short code.
2. Invitee scans or enters the code and sees exactly what will be shared.
3. Invitee accepts; joins the group and optionally links a device.
4. The sharing device shows a persistent "Location sharing is on" notification.

## Continuous tracking
1. After permissions, `LocationForegroundService` starts with a persistent notification.
2. `FusedLocationProviderClient` delivers fixes at the mode's interval.
3. Each fix goes to Room, then to `/live/{deviceId}`.
4. `SyncLocationsWorker` uploads queued points and history when online.
5. `BootReceiver` restarts the service after reboot if sharing was on.

| Condition | Interval | Priority |
|---|---|---|
| Moving, battery > 30% | 5-10 s | High accuracy |
| Stationary | 60-120 s | Balanced |
| Battery < 15% | 120-300 s | Low power |
| SOS active or device lost | 3-5 s | High accuracy |

## SOS
1. Hold the SOS button 2 s, then 5 s countdown with Cancel.
2. App reads latest fix (fresh one if older than 30 s), battery and time.
3. Creates `sosEvents` doc and switches to high-rate tracking.
4. `onSosCreated` resolves group members and sends high-priority FCM.
5. Contacts see a full-screen notification with map, sender, battery, **Open live map**.
6. Contacts acknowledge; sender sees responses.
7. SOS is ended by the sender (or an authorized contact); tracking returns to normal.

**Offline**: send an SMS (or open a pre-filled SMS screen) to emergency numbers, e.g. `SOS from <name>. Location: https://maps.google.com/?q=<lat>,<lng>. Battery 18%. Time 14:32.` Queue the SOS and push when online.

## Remote actions
1. Owner (or authorized contact) picks an action; app creates a `commands` doc.
2. `onCommandCreated` checks permission and sends a high-priority data message.
3. Target executes: RING (alarm stream, max volume, Stop button), MESSAGE (lock-screen notification), LOCATE (high-accuracy fix to `/live`), MARK_LOST (high-rate tracking).
4. Target reports `DELIVERED` / `DONE`. Offline devices receive the command on reconnect until it expires (24 h default).

## Geofencing
Zones defined by center and radius. Android Geofencing API on device, plus a Cloud Function check on incoming points as backup. Events notify the group.
