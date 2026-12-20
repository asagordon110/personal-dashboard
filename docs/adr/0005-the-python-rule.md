# 0005. Java first, Python only where it is clearly better

## Context

The original prototype was entirely Python. The rebuild moves to Java/Spring Boot (ADR 0001) for the backend, but some future work — a meal-plan optimizer, weight-trend analysis — fits Python's numerical/data-science ecosystem (PuLP, SciPy, pandas) better than Java's.

## Decision

Default to Java for all backend logic. Add a Python component only when a specific case needs something Python's ecosystem does clearly better than Java's (SPEC.md 5.2), living in `python/<service-name>/` with its own `pyproject.toml`, pytest tests, and ruff lint, called by the Java backend through a narrow port/adapter (HTTP or CLI) — never called directly from Angular. Each such component gets its own ADR explaining why Java was not enough.

## Consequences

- No Python component ships in v1; `python/` starts empty.
- Keeps the stack simple (one language, one build, one test runner) until there's a concrete, justified reason not to.
- `legacy/python-prototype/` is reference material for porting logic (e.g., the nutrition macro formula) into Java, then deleting — it is not a Python component under this rule and is not expected to grow.
