# 0001. Hexagonal architecture (ports and adapters), packaged by feature

## Context

Project Theme has several independent-ish components (calendar, training, nutrition, brief, goals, money) that each need to swap external integrations without touching business logic — for example, adding Outlook alongside Google Calendar, or Telegram alongside Gmail for the brief, without rewriting the brief's content logic.

## Decision

Each feature package is split into `domain/` (pure business rules, no Spring/JPA), `application/` (use cases and port interfaces), and `adapter/` (`in/web` for REST controllers, `out/persistence` for JPA, `out/<provider>` for external services). The dependency rule `adapter → application → domain` is enforced by an ArchUnit test in the build.

## Consequences

- New providers (a calendar source, a notifier channel) are new adapters implementing an existing port; the use case logic does not change.
- Slightly more files per feature than a transaction-script style controller/service/repository split, but each file has one job (SPEC.md 6.2).
- The domain layer has zero framework dependencies, so it is trivial to unit test without Spring context.
