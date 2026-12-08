# ADR 0002: Firebase as the backend

- Status: Accepted

## Context
Need real-time sync, push, auth and server logic with no servers to run for the prototype.

## Decision
Use Firebase Auth, Realtime Database (live positions), Firestore (durable data), Cloud Functions (TypeScript), FCM.

## Consequences
Fast delivery and built-in presence and push. Costs scale with writes and bandwidth, so batch history and adapt update intervals. Repositories isolate the backend so it can be replaced.

## Alternatives considered
Node.js or Go with WebSockets, PostgreSQL/PostGIS and Redis: more control and cheaper at scale, much more operational work.
