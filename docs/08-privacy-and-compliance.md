# 08. Privacy and compliance

## Consent and transparency
- Everyone tracked opts in knowingly. No hidden mode, no hidden icon, no way to suppress the sharing notification.
- Persistent notification while sharing.
- Tracked person can pause or stop at any time; contacts see the paused state.
- Remote actions are opt-in per device and logged.

## Required disclosures
- Prominent in-app disclosure before the background location prompt
- Public privacy policy URL ([template](legal/privacy-policy-template.md))
- Play Data safety form ([checklist](legal/data-safety-checklist.md))
- Background location and foreground service (location) declarations, with demo video
- Store description stating the app is for consenting sharing and recovering your own devices

See [legal/play-store-checklist.md](legal/play-store-checklist.md).

## SMS policy
Google Play restricts `SEND_SMS`. Preferred: open the SMS app with a pre-filled message. Alternatives: Play declaration, or a direct-install build. Verify current policy before submission. See [ADR 0004](adr/0004-sms-fallback.md).

## Data protection
- TLS in transit; Firebase encryption at rest; consider field-level encryption for history
- Collect only location, battery, device name, account basics
- Default retention 30 days; one-tap deletion; data export
- Comply with applicable law, including the Nigeria Data Protection Act 2023 (and GDPR if targeting the EU)

## Abuse prevention
- Rate-limit invites and commands
- Notify users when someone new can see their location
- Block and report, plus a safety page for people who suspect covert tracking
