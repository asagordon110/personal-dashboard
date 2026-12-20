#!/usr/bin/env bash
# The local "CI": every check required before a merge to main (SPEC.md 8.3).
# Run from anywhere; paths below are resolved relative to the repo root.
set -euo pipefail

root_dir="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
cd "$root_dir"

echo "== Secret scan (gitleaks) =="
if command -v gitleaks >/dev/null 2>&1; then
	gitleaks detect --source . --redact
else
	echo "gitleaks not found on PATH. Install it from https://github.com/gitleaks/gitleaks/releases and re-run." >&2
	exit 1
fi

echo "== Backend: mvn verify (unit, integration, ArchUnit, JaCoCo, Spotless, Checkstyle) =="
(cd backend && ./mvnw -B verify)

echo "== Frontend: lint =="
(cd frontend && npm run lint)

echo "== Frontend: unit tests =="
(cd frontend && npm test)

echo "== Frontend: build =="
(cd frontend && npm run build)

echo "== Frontend: Playwright E2E =="
(cd frontend && npx playwright test)

if [ -d "$root_dir/python" ] && [ -n "$(find "$root_dir/python" -mindepth 1 -maxdepth 1 2>/dev/null)" ]; then
	echo "== Python checks =="
	for service_dir in "$root_dir"/python/*/; do
		[ -d "$service_dir" ] || continue
		echo "-- $service_dir --"
		(cd "$service_dir" && uv run ruff check . && uv run pytest)
	done
else
	echo "== Python checks skipped (python/ is empty) =="
fi

echo "All checks passed."
