# Task backlog

Small, agent-sized tasks. Each task has an id, the files it touches, and a **Done when** check that can be verified.

## Rules for working a task
1. Read [AGENTS.md](../../AGENTS.md), then the relevant docs (linked per phase).
2. Do one task per branch/PR: `feature/T2.3-location-service`.
3. Do not start a task whose dependencies are not done.
4. Meet the **Done when** check, add tests, update docs/CHANGELOG if behavior changed.
5. If a contract needs to change, edit [13-contracts.md](../13-contracts.md) in the same PR.
6. Tick the box here in the PR.

## Phases
| File | Phase |
|---|---|
| [phase-0.md](phase-0.md) | Setup |
| [phase-1.md](phase-1.md) | Accounts and devices |
| [phase-2.md](phase-2.md) | Tracking core |
| [phase-3.md](phase-3.md) | Live map |
| [phase-4.md](phase-4.md) | Groups and pairing |
| [phase-5.md](phase-5.md) | SOS |
| [phase-6-9.md](phase-6-9.md) | Lost-device actions, resilience, extras, release |
