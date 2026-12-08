# 01. Overview

## Purpose
SafeTrack lets a person and their trusted contacts see each other's devices on a real-time satellite map, send an SOS with one tap, and recover a lost device through remote actions.

## Goals
- Live position of every paired device within ~5 seconds of a change
- One-tap SOS to all trusted contacts with location, battery and time
- Remote ring, message and locate for lost devices (owner-enabled)
- Works under poor connectivity (local queue, SMS fallback)
- Passes Google Play review for tracking apps

## Non-goals (v1)
- Hidden or covert tracking
- iOS app
- Tracking powered-off or offline devices (only last known position)
- Turn-by-turn navigation

## Target users
Families, individuals recovering their own devices, and small consenting teams (drivers, field staff, trips).

## Key decisions
| Area | Decision |
|---|---|
| Framework | Native Android, Kotlin |
| UI | Jetpack Compose |
| Architecture | MVVM + Clean Architecture, Hilt |
| Map | Google Maps SDK, Maps Compose, Hybrid/Satellite |
| Backend | Firebase (Auth, Firestore, RTDB, Functions, FCM) |
| Local storage | Room |
| Background | Foreground Service + WorkManager |
| Min SDK | 26 |
| Target SDK | Latest stable |

Rationale for each is recorded in [adr/](adr/).
