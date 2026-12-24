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

Privacy Policy for morning-brief

Last updated: December 22, 2026

morning-brief is a personal app built and used by its owner, Asa Gordon. It creates a morning summary from the owner's own Gmail and Google Calendar accounts.

Information the app accesses: The app uses Google's OAuth sign-in to read the owner's Gmail and Google Calendar data, limited to what the app needs to build the morning summary.

How it's used: The data is used only to generate the owner's morning summary on the owner's own computer.

Storage: The app runs locally. OAuth credentials are kept in the owner's local configuration file. The app does not operate a server that stores user data.

Sharing: The app does not sell, rent, or share Google user data with third parties. Data is sent only to Google's APIs as needed to access the owner's accounts.

Google API Services User Data Policy: The app's use and transfer of information received from Google APIs follows the Google API Services User Data Policy, including the Limited Use requirements.

Contact: Questions about this policy can be sent to asagordon110@gmail.com.