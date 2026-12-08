# ADR 0004: SMS fallback strategy

- Status: Accepted

## Context
Google Play restricts the `SEND_SMS` permission.

## Decision
Default build opens the SMS app with a pre-filled SOS message (no restricted permission). An optional flavor `direct` may include `SEND_SMS` for private/direct-install distribution or after an approved Play declaration.

## Consequences
One extra tap in the Play build. Policy must be re-verified before each release.
