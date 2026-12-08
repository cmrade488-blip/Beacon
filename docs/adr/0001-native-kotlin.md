# ADR 0001: Native Android with Kotlin and Jetpack Compose

- Status: Accepted

## Context
The app depends on background location, foreground services, boot receivers, full-screen notifications and alarm audio.

## Decision
Build natively in Kotlin with Jetpack Compose, MVVM + Clean Architecture, Hilt.

## Consequences
Most reliable access to platform APIs and best battery behavior. Android only; an iOS app would be a separate effort (Kotlin Multiplatform or Swift).

## Alternatives considered
Flutter and React Native: faster cross-platform UI, but background services and OEM handling need native plugins and are less predictable.
