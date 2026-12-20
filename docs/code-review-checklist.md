# Code review checklist

Every branch gets a review before it merges, even as a solo project: self-review against this list, plus Claude Code `/code-review` on the diff (SPEC.md 9.2).

- **Correctness:** does it do what the spec says? Edge cases (empty calendar, DST change, missing weight data)?
- **Tests:** was the test written first? Does each new behavior have a test at the right level? Do tests fail if the code is broken?
- **Design:** does it follow the dependency rule and SOLID (SPEC.md 6.2)? Is any class doing two jobs?
- **Readability:** clear names, small methods, no dead code or commented-out code, no unexplained magic numbers.
- **Security and privacy:** no secrets, no full email bodies in logs, inputs validated, SQL only through JPA or parameterized queries.
- **Data:** a migration for every schema change; migrations are backward compatible; money uses `BigDecimal`.
- **Scope:** the change is small (aim for under ~400 changed lines) and does one thing.
- **Docs:** README section and ADR updated when behavior or architecture changes.
