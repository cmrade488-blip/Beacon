# 02. Requirements

## Functional
**FR-1 Accounts**: email/password, phone OTP, Google sign-in; password reset; full account deletion.

**FR-2 Devices**: register devices; pairing requires the other person's approval (invite or QR); status shows online/offline, last seen, battery, accuracy.

**FR-3 Groups**: create groups, invite members, per-member control of what is shared. Roles: Owner, Member.

**FR-4 Live map**: Hybrid satellite default; Normal/Terrain toggle; markers with name, battery, last update; smooth movement; recent trail; tap for details and actions.

**FR-5 SOS**: always-reachable button and widget; hold 2 s to confirm plus short cancel window; sends location, battery, time and optional message to all trusted contacts; switches to high-rate tracking; contacts can acknowledge; SMS fallback offline.

**FR-6 Lost-device actions** (owner-enabled per device): Ring, Show message, Locate now, Mark as lost.

**FR-7 Alerts**: low battery (about 15% and 5%), geofence enter/exit, device offline.

**FR-8 History**: per-device history with retention (default 30 days), route replay, export and delete.

**FR-9 Settings**: update mode (Battery saver / Balanced / High accuracy), pause sharing (visible to contacts), permission and battery guidance, privacy controls.

## Non-functional
| Category | Requirement |
|---|---|
| Latency | Live position visible within 5 s on a normal connection |
| SOS | Push within 3 s of confirmation; SMS fallback within 10 s if offline |
| Battery | Balanced mode under about 5% per hour on a typical device |
| Reliability | No lost points: queue locally, sync in order |
| Security | TLS, encryption at rest, per-user access rules |
| Accessibility | Large SOS target, TalkBack, high contrast |
| Compatibility | Android 8.0+ |
| Scalability | Thousands of users on Firebase without redesign |
