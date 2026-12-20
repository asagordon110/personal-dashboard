# Git hooks live in .githooks/ (versioned) and are wired in via core.hooksPath,
# since .git/hooks/ itself is never versioned. Run this once after cloning.
$ErrorActionPreference = "Stop"

$rootDir = Split-Path -Parent $PSScriptRoot
Set-Location $rootDir

git config core.hooksPath .githooks

Write-Host "Git hooks installed (core.hooksPath=.githooks)."
