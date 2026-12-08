# 14. Screens

Navigation: bottom bar (Map, Devices, Groups, Settings) plus a persistent SOS entry on the Map screen. Deep links in [13-contracts.md](13-contracts.md#6-deep-links).

## S1 Onboarding and permissions
- 3 intro pages: what Beacon does, consent promise ("you are always told when sharing is on"), who can see you.
- Permission steps in order: foreground location, **prominent disclosure** (full screen, explains background use, Accept / Not now), background location, notifications, battery optimization guidance (manufacturer-aware).
- States: granted, denied (explain impact, retry), permanently denied (open settings).

## S2 Auth
Sign in / Sign up (email, phone OTP, Google), forgot password. Errors inline. Loading state on buttons.

## S3 Map (home)
- Hybrid satellite map, device markers (initial + battery ring), trail for selected device.
- Top chip row: map type toggle (Hybrid, Satellite, Normal, Terrain), recenter.
- Bottom sheet: device list with status (online/offline/last seen), battery, accuracy. Tap = focus.
- SOS floating button (red, bottom center). Long-press 2 s to start, see S5.
- States: no devices yet (empty state with Invite CTA), offline banner, location permission missing banner, stale marker (greyed after 5 min without update).

## S4 Device detail
Header (name, status), mini map, last update, battery, accuracy. Actions: Locate now, Ring, Show message, Mark as lost, History. Actions disabled with explanation if the owner has not enabled them on that device. Command status chip (Pending, Delivered, Done, Failed).

## S5 SOS flow
1. **Hold-to-confirm** ring fills over 2 s; release cancels.
2. **Countdown** 5 s, large number, big **Cancel** button, optional message field, vibration pattern.
3. **Active SOS** screen: "SOS active", who has been notified and who acknowledged, live location, **End SOS** (requires confirm), "Call emergency number" shortcut.
Offline: banner "No internet, sending by SMS" with pre-filled SMS intent (Play flavor) or direct SMS (direct flavor).

## S6 Incoming SOS (recipient)
Full-screen over lock screen: sender name, time, battery, mini satellite map, buttons **Open live map**, **I'm on my way**, **I called emergency services**, **Seen**. Sound and vibration until acknowledged or dismissed.

## S7 Devices
List of own devices, add this device, pairing state, per-device settings: share with groups, enable remote ring, enable remote message, pause sharing. Delete device.

## S8 Groups
List, create group, group detail (members, roles, devices shared), Invite (QR + code + share link, expires in 24 h), join by scanning or entering a code (shows exactly what will be shared before Accept), leave group, remove member (owner).

## S9 History
Date picker, route replay on map with play/pause and speed, list of points, export, delete range.

## S10 Geofences
List and map editor (tap to place, radius slider), notify on enter/exit/both, choose devices.

## S11 Settings
Update mode, sharing pause with duration, notification settings, permission health ("Tracking health": location, background, battery optimization, last upload time), data retention, export data, delete account, privacy policy, about.

## Global UI rules
- A persistent **sharing indicator** is visible whenever sharing is on; sharing can be paused from the notification and from Settings.
- Min touch target 48dp, SOS controls at least 64dp. TalkBack labels on all actions. Support dark mode and large font sizes.
- Never show another user's exact location in notifications on the lock screen except for active SOS.
