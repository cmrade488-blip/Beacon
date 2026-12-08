# Security Policy

## Reporting a vulnerability
Do **not** open a public issue. Email **security@example.com** (replace with your contact) with steps to reproduce, impact and any proof of concept. You will get an acknowledgement within 72 hours.

## Scope
- Unauthorized access to another user's location, history or SOS events
- Bypass of consent, visibility notifications or sharing pause
- Abuse of invites or remote commands
- Leaked secrets or insecure storage

## Practices
- TLS everywhere; encryption at rest via Firebase
- Per-user access enforced by security rules (see `firebase/`)
- Rules unit tests required for every rule change
- Secrets never committed; rotate immediately if exposed
