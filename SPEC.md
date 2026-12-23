# Project Theme: Spec

## 1. Purpose

Project Theme is a local, free-to-run personal app that helps one user (the owner) manage their day, training, nutrition, money and goals.
It runs on localhost. It should stay simple, private, and easy to extend one component at a time.

## 2. Principles

- **Local first.** Everything runs on the owner's computer. Data lives in a local PostgreSQL database. No cloud hosting.
- **Free.** Use only free tiers and free APIs. Do not add paid services without asking first.
- **Java first, Python only where it is clearly better.** See section 5.2 for the rule.
- **Minimal dependencies.** Add a library only when it clearly pays off, and record why in an ADR (section 9.4).
- **Privacy.** Secrets (tokens, app passwords, phone numbers) live only in git-ignored local config. Never hard-code them or write them to logs, memory, or the repo.
- **Read-only by default.** Calendar and email access is read-only unless the owner asks for writes. Sending the owner's own brief is the one allowed write.
- **Test first.** Every behavior change starts with a failing test (section 8).
- **One component at a time.** Each component is a vertical slice: domain, API, database migration, UI, and tests, delivered together.

## 3. Owner profile (for defaults)

- Works 8am–5pm on weekdays. Morning workouts happen before work, and lifting or cardio happens after work.
- Current weight 180 lb. Target 195 lb.
- Goals: build muscle, build cardio endurance, and train like an athlete. Longer-term goals include boxing or MMA.
- Training: **5 days a week, 90 minutes minimum per session** (confirmed).
- Nutrition: high protein, enough carbohydrates for energy, no foods to avoid, aiming for general health. Two cheat days allowed on weekends.
- Gym budget: under $100/month total (gym plus boxing).
- Timezone: America/Chicago.

## 4. Components

Each component is delivered as a slice: Flyway migration, domain logic, REST endpoint, Angular feature, and tests at every level.

### 4.1 Dashboard shell (Angular) — **status: not started, build first**

- The owner chose **local web UI first, then the scheduled text**.
- One Angular app with a nav bar and a route per component: Today, Calendar, Training, Nutrition, Goals, Money.
- "Today" page aggregates today's events, training session, meal targets, and goal progress. The morning brief later reuses the same backend query.

### 4.2 Unified calendar

- Read Google Calendar (`calendar.events.list`, OAuth desktop app) and Outlook (Microsoft Graph `/me/calendarView`, app registration).
- Each provider is an adapter behind one `CalendarSource` port (section 6.2). Adding a provider must not change existing code.
- Merge both into one view, color-coded by source. "Today" and "this week" views.
- Phase 1: read-only. Phase 2 (later): create events and choose the target calendar.
- Output feeds the Today page and the morning brief.

### 4.3 Gym split builder

- Inputs: goals (`MUSCLE`, `ENDURANCE`, `ATHLETIC`), lifting days (3–5), cardio days (0–3), session length (minutes).
- Picks the split: 3 days = full body, 4 days = upper/lower, 5 days = push/pull/legs plus upper/lower.
- Adds cardio blocks: zone-2 steady sessions, intervals (6–8 × 1 min hard / 2 min easy), and boxing conditioning. Endurance and athletic goals put intervals first. Muscle-only goals put boxing first.
- Spreads cardio between lifting days so hard days do not stack.
- Trims to 4 exercises per lift day for sessions under 60 minutes. (At the owner's 90-minute sessions, no trim.)
- Progression: double progression. Stay in the rep range; when every set hits the top of the range, add weight (default +5 lb).
- Defaults: **5 lift days, 90-minute sessions**, full gym equipment (equipment still to confirm).
- Training log in Postgres (sets, reps, weight) so the next load comes from real data.
- Weekly view, and today's session on the Today page and in the brief.
- Deload week every 4–6 weeks.
- Note: the earlier Python `training.py` is not in the repo. Rebuild from this spec, test first.

### 4.4 Nutrition and meal prep

- Starting targets: maintenance estimate of 15 kcal per lb (placeholder), +300 kcal surplus, protein 1 g per lb, fat 0.35 g per lb, carbohydrates fill the rest.
- At 180 lb: about 3,000 kcal, 180 g protein, 428 g carbohydrates, 63 g fat. (These numbers become the first unit test.)
- Adjust from the owner's **weekly weight average**, aiming for +0.25–0.5 lb per week. Never adjust from a single day's weight.
- Weekend cheat days count toward the weekly average. Do not penalize a single day.
- Log weight and adherence in Postgres.
- Later: recipes sized to the targets, a weekly grocery list, and grocery cost tracked against the savings goal. A meal-plan optimizer is the most likely Python candidate (section 5.2).

### 4.5 Morning brief (email) — **status: built**

- Channel: **Gmail SMTP with an App Password**, sent to the owner's own inbox. (Requires 2-Step Verification on the Google account.)
- Sender is an adapter behind a `Notifier` port, so Telegram or ntfy can be added later without changing the brief logic.
- Runs every day at **6:00am America/Chicago** (Spring `@Scheduled` cron with an explicit zone).
- Content: today's calendar events, notable emails (subject and sender only, filtered to unread mail in Gmail's Primary tab from the last 24 hours), today's training session, and meal targets. Reads Gmail (`gmail.readonly`) using the same Google OAuth connection as Calendar — one owner, one Google identity, one token.
- Sends once per day. A `brief_delivery` table with a unique constraint on the date prevents duplicates. This replaces `state.json`.
- Has a dry-run endpoint (`GET /morning-brief/dry-run`) that renders the brief without sending. Backend-only: unlike every other component, the brief has no Angular page, since it's an outbound email rather than something to browse to.
- Twilio is dropped: the free trial cannot send custom message bodies. The old Python Twilio code stays in `legacy/` for reference only.

### 4.6 Vision board and goals

- Image tiles and goal cards, each with a target date and progress bar.
- Pre-load the owner's 2027 goals (seed migration):
  - Open Roth and high-yield savings accounts, and start investing
  - Save toward $10k, then open the accounts above
  - Earn AWS AI Practitioner certification
  - Build weight from 180 to 195 lb, build muscle and endurance, and get into boxing or MMA
  - Read books, find new hobbies, buy affordable winter clothes, and plan a trip
- Each goal can link to a training, nutrition, or money component.
- The owner can add a new goal (title + target date, optional linked component) from the Goals page.
- The owner can mark a goal complete; completed goals are crossed out then dropped from view.
- A goal also appears on the Weekly, Quarterly, and Yearly review pages, but only while its target date falls within that page's current period (this week / this quarter / this year) — goals are not duplicated across every page regardless of date.

### 4.7 Money widget

- Savings goal (reach $10k, then high-yield savings and Roth IRA) as a progress bar.
- Monthly fixed costs for budget planning: rent $1,301 from January; electric about $50–70/month; YouTube TV until after the Super Bowl.
- Added grocery cost of the calorie surplus next to savings progress.
- Store money as `NUMERIC(12,2)` in Postgres and `BigDecimal` in Java. Never use floating point for money.

### 4.8 Bucket list

- A flat list of life bucket-list items: description, done flag, created date.
- Add an item; check it off. No categories or dates beyond creation for v1.

### 4.9 Habit tracker

- A separate page: a list of habits, each with a 7-day (Mon–Sun) grid of checkboxes for the current week. The grid's header shows the week's date range as `Mon MM/DD - Sun MM/DD`.
- Checking a box toggles that habit done for that day. Every week's grid is persisted (stored as check-in rows, not overwritten), so history is never lost, even though the page itself only shows the current week for v1.
- Add a habit by name. No per-habit editing/archiving for v1.

### 4.10 Weekly review

- One page per the current week (Monday–Sunday, computed from the owner's timezone): a main-focus panel, a read-only strip of the week's training days, a reading-notes panel, a to-do panel ("what needs to be done this week"), this week's goals (section 4.6), and a list of wins.
- The main-focus, reading-notes, and to-do panels are **append-only note panels**, not single overwritable fields: each submitted answer is added as its own bullet under the input, so the running history of what was typed is never lost. Each of these free-text Q&A panels also has an editable title/question (stored per-browser, not synced server-side, since it's a cosmetic label rather than domain data).
- The training-day strip is **derived from the Training log, not a manual toggle**: a day shows as trained because a set was logged that day on the Training page. This keeps one source of truth for "did I train" instead of a second, driftable one.
- Wins are add-only for v1 (no edit/delete).

### 4.11 Quarterly review

- One page per the current calendar quarter: a reading-notes panel, a new "what to improve" panel, this quarter's goals (section 4.6), and a list of wins — same append-only, editable-title note panel behavior as the weekly review (section 4.10).
- A bar chart of the training log for the quarter: one bar per week of the quarter, height is the number of days trained that week (replacing the old gym calendar view).

### 4.12 Yearly vision board

- Four open-ended panels for the current year: life vision, yearly goals, what to focus on, what to change, plus a reading-notes panel. All free text, independent of the structured Goals feature (section 4.6) — this is a separate, less-structured yearly reflection, not a duplicate goal tracker. Same append-only, editable-title note panel behavior as the weekly/quarterly reviews (section 4.10).
- This year's goals (section 4.6) are shown alongside the panels.
- Below the panels: a user-managed list of "focus buckets" (title + free-text body), added over the year. Add-only for v1.
- Also includes the same wins list as the weekly/quarterly reviews.

### 4.13 Reference data — **status: planned**

Free public data that improves the Training, Nutrition and Money pages. Common rules:

- Data is imported or refreshed on demand and stored in Postgres. Pages never call an outside service to render, and keep working offline.
- Requests send no personal data (weight, balances, income).
- API keys live in `config/application-local.yml` (section 5.4).
- Each source gets an ADR (section 9.4) covering its license, and sits behind an out-port (section 6.1).
- Show the source and the date of the data next to any figure taken from it.

| Source | Used for | Terms | Key |
|---|---|---|---|
| [free-exercise-db](https://github.com/yuhonas/free-exercise-db) | Exercise names, muscles, equipment, instructions on the Training page | Data is public domain (Unlicense). Do not import the images: their copyright is unclear. | None |
| [USDA FoodData Central](https://fdc.nal.usda.gov/api-guide) | Calories and macros for recipes and grocery lists (section 4.4) | Public domain (CC0); cite the source. 1,000 requests per hour. | Free |
| [IRS annual limits](https://www.irs.gov/newsroom/401k-limit-increases-to-25500-for-2027-ira-limit-remains-7500) | IRA contribution limit on the Money page (2027: $7,500) | US government publication. Entered by hand as a setting with its tax year; update yearly. | None |
| [FRED series `SNDR`](https://fred.stlouisfed.org/series/SNDR) | National average savings rate, as a baseline for comparing high-yield accounts | Public domain, citation requested | Free |
| BLS average price data | Grocery price estimates for the calorie surplus | US government data; national and regional averages, not store prices | Optional free key |

Not planned: Open Food Facts (only needed for barcode lookup) and wger (overlaps with this app; AGPL).

## 5. Platform and technology

### 5.1 Stack

| Layer | Choice | Notes |
|---|---|---|
| Backend language | **Java 25 (LTS)** | Java 21 LTS is installed now; upgrade before scaffolding, or start on 21 and upgrade later. |
| Backend framework | **Spring Boot** (current stable) | Spring Web, Spring Data JPA, Validation, Mail, Scheduling, Actuator. |
| Build | **Maven** (with the Maven Wrapper `mvnw`) | Reproducible builds without a global install. |
| Database | **PostgreSQL** (current stable) | Runs locally with Docker Compose. Data stored in a named Docker volume. |
| Migrations | **Flyway** | Every schema change is a versioned SQL file. Never edit an applied migration. |
| Frontend | **Angular** (current stable), standalone components, signals | Angular CLI; strict TypeScript. |
| API contract | **OpenAPI** generated by springdoc | The Angular client uses the spec; no hand-written DTO drift. |
| Python (optional) | **Python 3.13+**, `uv` for dependencies | Only for the cases in 5.2. |

### 5.2 When to use Python

Use Python only when a component needs something where Python's ecosystem is clearly better than Java's, such as:

- Numerical optimization or data science (for example, a meal-plan optimizer with PuLP or SciPy, or weight-trend analysis with pandas).
- A library that exists only in Python, or is far more mature there.

Rules for any Python component:

- It lives in `python/<service-name>/` with its own `pyproject.toml`, tests (pytest), and lint (ruff).
- It is called by the Java backend through a narrow interface (a port in Java; HTTP or a CLI call as the adapter). The Angular app never calls Python directly.
- Write an ADR explaining why Java was not enough.

No Python component is planned for v1. The `legacy/python-prototype/` code is reference material to port to Java, then delete.

### 5.3 Runtime

- `docker compose up -d` starts Postgres. The backend runs with `./mvnw spring-boot:run`, and the frontend with `npm start` (dev server proxies `/api` to the backend).
- The backend binds to `127.0.0.1` only. No login for v1 because only the owner's machine can reach it.
- Scheduler: Spring `@Scheduled` inside the backend process. No separate loop process.

### 5.4 Configuration and secrets

- `backend/src/main/resources/application.yml` holds non-secret defaults (committed).
- `config/application-local.yml` holds secrets: Gmail App Password, OAuth client secrets, DB password (git-ignored). `config/application-local.example.yml` holds placeholders only (committed).
- `.env` for Docker Compose (git-ignored), with `.env.example` committed.
- OAuth refresh tokens are stored in a git-ignored `config/tokens/` folder, not in the database dump.

## 6. Architecture

### 6.1 Style: hexagonal (ports and adapters), packaged by feature

```
com.projecttheme
  <feature>/              # calendar, training, nutrition, brief, goals, money
    domain/               # entities, value objects, pure business rules. No Spring, no JPA annotations.
    application/          # use cases (one class per use case) and port interfaces
      port/in/            # what the outside world can ask for (use case interfaces)
      port/out/           # what the feature needs (repositories, CalendarSource, Notifier, Clock)
    adapter/
      in/web/             # REST controllers and DTOs
      out/persistence/    # JPA entities, Spring Data repositories, mappers
      out/<provider>/     # Google, Outlook, Gmail SMTP, etc.
  shared/                 # cross-cutting: error handling, time, config
```

Dependency rule: `adapter → application → domain`. The domain depends on nothing. **ArchUnit** tests enforce this in the build, so a violation fails `mvn verify`.

### 6.2 SOLID, applied

| Principle | How it shows up in this project |
|---|---|
| **S**ingle responsibility | One use case per class (`GenerateMorningBrief`, `LogWorkoutSet`). Controllers only map HTTP to use cases. Mappers only map. |
| **O**pen/closed | New calendar providers or notification channels are new adapters implementing an existing port. The brief logic does not change. |
| **L**iskov substitution | Every `CalendarSource` and `Notifier` passes the same shared contract test suite (an abstract test class each adapter extends). |
| **I**nterface segregation | Small ports: `LoadWorkoutLog` and `SaveWorkoutSet` instead of one large repository interface. |
| **D**ependency inversion | Use cases depend on port interfaces. Spring wires adapters in. Time comes from an injected `Clock`, never `LocalDate.now()` directly. |

Also:

- Constructor injection only (no field `@Autowired`). Classes are `final` where possible; Java `record`s for value objects and DTOs.
- No business logic in controllers, JPA entities, or Angular components. Angular components stay thin; logic lives in services and pure functions.
- Errors: domain exceptions are mapped to RFC 9457 Problem Details in one `@RestControllerAdvice`.
- Validation at the boundary (Bean Validation on request DTOs); invariants enforced inside domain objects.

### 6.3 Frontend structure

```
frontend/src/app/
  core/          # HTTP interceptors, error handling, app-wide services
  shared/        # reusable presentational components, pipes
  features/      # today, calendar, training, nutrition, goals, money (lazy-loaded routes)
  api/           # client generated from the backend's OpenAPI spec
```

Smart (container) components fetch data through services. Presentational components take inputs and emit outputs only.

## 7. Repository layout

```
project-theme/
  README.md
  SPEC.md
  .gitignore
  .env.example
  docker-compose.yml          # Postgres (and pgAdmin optional)
  config/
    application-local.example.yml
  docs/
    adr/                      # architecture decision records, 0001-*.md
    code-review-checklist.md
  backend/                    # Spring Boot, Maven
    pom.xml
    mvnw, mvnw.cmd
    src/main/java/com/projecttheme/...
    src/main/resources/db/migration/   # Flyway V1__*.sql
    src/test/java/...                  # unit tests (*Test.java)
    src/integrationTest/java/...       # or *IT.java run by Failsafe
  frontend/                   # Angular
    package.json
    src/app/...
    e2e/                      # Playwright tests
  python/                     # empty until a component qualifies (section 5.2)
  scripts/
    verify.sh / verify.ps1    # runs every check below; the local "CI"
  legacy/
    python-prototype/         # old Python code, reference only; delete once ported
```

## 8. Testing and TDD

### 8.1 TDD workflow

1. **Red:** write the smallest failing test that describes the next behavior. Run it and see it fail for the right reason.
2. **Green:** write the simplest code that makes it pass.
3. **Refactor:** clean up names, duplication, and structure with all tests green.
4. Commit at green. Small steps, frequent commits.

Rules:

- No production code without a failing test that needs it. Bug fixes start with a test that reproduces the bug.
- Test behavior through public APIs, not private methods or implementation details.
- One reason to fail per test. Name tests as sentences: `addsFivePoundsWhenEverySetHitsTopOfRange()`.
- Arrange / Act / Assert structure. Use test data builders instead of large fixtures.
- Tests are deterministic: inject `Clock`, never sleep, no real network calls outside dedicated contract tests.
- Mock only ports you own (out-ports). Do not mock Spring, JPA, or third-party types; wrap them in an adapter and test the adapter with an integration test.

### 8.2 Test pyramid

| Level | What | Tools | Speed / count |
|---|---|---|---|
| **Unit** (backend) | Domain rules and use cases, with fakes for out-ports | JUnit 5, AssertJ, Mockito | Milliseconds; the majority of tests |
| **Unit** (frontend) | Services, pure functions, components in isolation | Angular's default test runner (Vitest) with Angular Testing Library | Fast; one per component/service |
| **Integration** (backend) | Persistence adapters against real Postgres; controllers with `@WebMvcTest`; full Spring context smoke test; Flyway migrations | Spring Boot Test, **Testcontainers** (PostgreSQL), MockMvc, WireMock for Google/Graph/Gmail | Seconds; one set per adapter |
| **Contract** | Every implementation of a port passes the same suite (LSP) | Abstract JUnit test classes | Runs with integration tests |
| **Architecture** | Layering and dependency rules | ArchUnit | Runs with unit tests |
| **End-to-end** | Real browser, real backend, real Postgres (Testcontainers or Compose), external APIs stubbed | **Playwright** | Slow; a few critical journeys only |
| **Python** (if any) | Unit and integration | pytest, ruff | Fast |

Initial E2E journeys: open Today page and see today's targets; log a workout set and see the next load update; update savings and see the progress bar move; preview the morning brief (dry run).

### 8.3 Quality gates (all must pass before a merge to `main`)

- `scripts/verify` runs: backend `./mvnw verify` (unit, integration, ArchUnit, JaCoCo), frontend lint + unit tests + build, Playwright E2E, Python checks if present, and a secret scan.
- Coverage (JaCoCo): at least 90% line coverage on `domain` and `application` packages, 80% overall. Coverage is a floor, not a goal; do not write tests just to raise it.
- Formatting and lint: Spotless (Google Java Format) and Checkstyle for Java; ESLint and Prettier for TypeScript; ruff for Python. Zero warnings.
- Secret scan: **gitleaks** as a git pre-commit hook and in `scripts/verify`.

## 9. Development workflow and code review

### 9.1 Git (local only)

- Local repository only. **No remote** (no GitHub, GitLab, or cloud backup of the repo) unless the owner asks.
- `main` is always green. Work happens on short-lived branches: `feat/training-log`, `fix/brief-duplicate`.
- Commit messages follow Conventional Commits: `feat(training): add double progression`, `test(nutrition): cover cheat-day averaging`.
- Merge to `main` with `git merge --no-ff` after the review and quality gates pass.
- Git hooks (installed by a script, since hooks aren't versioned): pre-commit runs formatting + gitleaks + fast unit tests; pre-merge runs `scripts/verify`.

### 9.2 Code review

Every branch gets a review before it merges, even as a solo project (self-review with a checklist, plus Claude Code `/code-review` on the diff). The checklist lives in `docs/code-review-checklist.md`:

- **Correctness:** does it do what the spec says? Edge cases (empty calendar, DST change, missing weight data)?
- **Tests:** was the test written first? Does each new behavior have a test at the right level? Do tests fail if the code is broken?
- **Design:** does it follow the dependency rule and SOLID (section 6.2)? Is any class doing two jobs?
- **Readability:** clear names, small methods, no dead code or commented-out code, no unexplained magic numbers.
- **Security and privacy:** no secrets, no full email bodies in logs, inputs validated, SQL only through JPA or parameterized queries.
- **Data:** a migration for every schema change; migrations are backward compatible; money uses `BigDecimal`.
- **Scope:** the change is small (aim for under ~400 changed lines) and does one thing.
- **Docs:** README section and ADR updated when behavior or architecture changes.

### 9.3 Definition of done (per component)

- Built test first; unit, integration, and at least one E2E journey pass.
- `scripts/verify` is green.
- Reviewed against the checklist.
- Starts locally with the commands in section 5.3; has a dry-run or demo path where it has side effects.
- Secrets read from local config only.
- README section written.
- Merged to `main` with a clear commit message.

### 9.4 Architecture decision records

Record each significant decision in `docs/adr/NNNN-title.md` (context, decision, consequences). Starting ADRs: hexagonal architecture, Postgres over SQLite, Gmail SMTP for the brief, Maven over Gradle, the Python rule.

## 10. Privacy and security

- OAuth tokens and app passwords go in git-ignored local config (section 5.4).
- Email access is read-only. The brief includes subject lines and senders only, not bodies, unless the owner asks.
- Never log secrets or email contents. Logback masks known secret keys.
- If a token leaks, rotate it in the provider's console immediately.
- Do not store personal identifiers (phone numbers, account numbers) in memory or in code.
- Back up the database with a `pg_dump` script to a local folder (git-ignored).

## 11. Build order

0. **Foundation:** git repo, Docker Compose Postgres, Spring Boot + Angular skeletons, Flyway, ArchUnit, Testcontainers, Playwright, `scripts/verify`, git hooks, first ADRs. One E2E "app loads" test.
1. **Dashboard shell and Today page** (UI first, as the owner chose).
2. **Nutrition targets and weight log** (port `nutrition.py` test first: smallest, clearest slice).
3. **Training split builder and log** (5 days, 90 minutes).
4. **Goals / vision board** with seeded 2027 goals.
5. **Money widget.**
6. **Unified calendar, read-only** (Google first, then Outlook).
7. **Bucket list.**
8. **Habit tracker.**
9. **Weekly review** (main focus, training-day strip, reading notes, wins).
10. **Quarterly review** (reading notes, wins).
11. **Yearly vision board** (four panels, focus buckets, reading notes, wins).
12. **Morning brief by Gmail** at 6am, reusing the Today query.
13. Delete `legacy/python-prototype/` once everything is ported.
14. **Exercise library** (section 4.13): import free-exercise-db from a pinned release and pick exercises from it on the Training page.
15. **Food data** (section 4.13): search FoodData Central and save chosen foods locally, as the base for recipes and grocery lists.
16. **Money reference figures** (section 4.13): IRA limit setting and the national average savings rate.
17. **Grocery price estimates** (section 4.13): BLS average prices feeding the grocery cost on the Money page. Depends on step 15.

## 12. Open questions for the owner

- Equipment: full commercial gym, or anything missing (for example, no sled or rower)?
- Java 25 now (needs install) or start on the installed Java 21?
- Protein target: keep 1 g per lb (180 g at 180 lb), or lower it? The International Society of Sports Nutrition range of 1.4–2.0 g per kg is about 115–165 g.
- Calorie estimate: replace the 15 kcal per lb placeholder with Mifflin-St Jeor? It needs height, age and sex, kept in local config or the database.

## 13. Decisions log (answered questions)

- Morning brief channel: **Gmail**.
- Notable emails: **unread mail in Gmail's Primary tab from the last 24 hours**.
- Auto-start: the app **auto-starts at login** so the 6am brief can run unattended.
- Training: **5 days a week, 90 minutes minimum**.
- Goals: currently 180 lb, aiming for 195 lb; building cardio, muscle, and athletic training.
- UI: **local web UI first, then the scheduled text**.
- Stack: Java backend, Angular frontend, PostgreSQL, Python only where clearly better.
- Repository: **local git only**.
- Project name: **Project Theme**.
