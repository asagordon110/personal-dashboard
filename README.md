# Project Theme

A local, private personal dashboard for daily schedule, training, nutrition, goals and money,
with a 6am morning brief by email.

- Backend: Java + Spring Boot (`backend/`)
- Frontend: Angular (`frontend/`)
- Database: PostgreSQL via Docker Compose
- Python: only where clearly better (`python/`, none yet)

See [SPEC.md](SPEC.md) for requirements, architecture, testing (TDD) and the code review process.

## Status

Build order step 0 (Foundation, SPEC.md 11) is done: backend and frontend skeletons, Postgres via Docker
Compose, Flyway, ArchUnit, Testcontainers, Playwright, `scripts/verify`, git hooks, and the first ADRs.
No feature component has been built yet (step 1, the dashboard shell, is next).
The old Python prototype lives in `legacy/python-prototype/` as reference material to port, then delete.

## Getting started

```
cp .env.example .env                                      # fill in a local DB password
cp config/application-local.example.yml config/application-local.yml   # match the DB password above
docker compose up -d                                        # Postgres
(cd backend && ./mvnw spring-boot:run)                      # backend on 127.0.0.1:8080
(cd frontend && npm start)                                  # frontend on localhost:4200, proxies /api
```

Run `scripts/install-git-hooks.sh` (or `.ps1`) once after cloning, then `scripts/verify.sh` (or `.ps1`)
to run every check required before a merge (SPEC.md 8.3, 9.1).

## Git

This repository is local only. It has no remote; do not add one without deciding to.
