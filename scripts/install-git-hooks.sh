#!/usr/bin/env bash
# Git hooks live in .githooks/ (versioned) and are wired in via core.hooksPath,
# since .git/hooks/ itself is never versioned. Run this once after cloning.
set -euo pipefail

root_dir="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
cd "$root_dir"

chmod +x .githooks/pre-commit .githooks/pre-merge-commit
git config core.hooksPath .githooks

echo "Git hooks installed (core.hooksPath=.githooks)."
