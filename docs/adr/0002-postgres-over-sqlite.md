# 0002. PostgreSQL over SQLite

## Context

The earlier Python prototype used SQLite (`app.db`). The Java rebuild needs a database for training logs, nutrition/weight logs, goals, and money tracking, still running entirely on the owner's machine with no cloud hosting (SPEC.md 2).

## Decision

Use PostgreSQL, run locally via Docker Compose with a named volume, rather than SQLite.

## Consequences

- Requires Docker Desktop running locally; SQLite would have needed nothing extra. This is an acceptable cost given Docker is already used elsewhere on this machine.
- Gets real concurrent-connection behavior, proper `NUMERIC` support for money (SPEC.md 4.7), and parity between local dev and any future non-local deployment, at the cost of one more moving part to start (`docker compose up -d`).
- Testcontainers can spin up a real Postgres for integration tests, so the test suite exercises the same database engine as production, not a SQLite stand-in.
