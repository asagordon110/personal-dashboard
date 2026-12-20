# 0004. Maven over Gradle

## Context

The backend needs a Java build tool. Both Maven and Gradle are viable for a Spring Boot project; the project otherwise favors minimal, boring tooling choices that need little upkeep for a solo, local-only codebase (SPEC.md 2).

## Decision

Use Maven, with the Maven Wrapper (`mvnw`/`mvnw.cmd`) committed so the build doesn't depend on a global Maven install.

## Consequences

- Maven's declarative, convention-heavy `pom.xml` fits a project that intentionally avoids clever build logic; there is no need for Gradle's more flexible (and more to learn) Groovy/Kotlin DSL here.
- Spring Initializr's default project generation targets Maven and Gradle equally well, so this did not constrain scaffolding.
- If a future component needs something Gradle does better (e.g., fine-grained incremental multi-module builds), that would need a new ADR superseding this one — not expected for this project's size.
