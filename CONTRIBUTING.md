# Contributing

## Workflow
1. Fork or branch from `main`.
2. Branch names: `feature/<short-name>`, `fix/<short-name>`, `docs/<short-name>`.
3. Use [Conventional Commits](https://www.conventionalcommits.org/): `feat:`, `fix:`, `docs:`, `refactor:`, `test:`, `chore:`.
4. Open a pull request using the template. Link the related issue.
5. CI must pass and one review is required before merge.

## Code style
- Kotlin: official Kotlin style, enforced by ktlint and detekt.
- TypeScript: ESLint + Prettier.
- Keep functions small; business logic belongs in `domain/use cases`, not in composables or services.

## Architecture rules
- Layers: `ui` -> `domain` -> `data`. UI never touches Firebase directly.
- Any significant decision needs an ADR in `docs/adr/`.
- No feature may hide tracking from the tracked person. Pull requests that weaken consent, notifications or visibility will be rejected.

## Secrets
Never commit `google-services.json`, `local.properties`, API keys, keystores or service-account files. See `.gitignore`.

## Tests
New logic needs unit tests. Security rule changes need rules tests.
