# The local "CI": every check required before a merge to main (SPEC.md 8.3).
$ErrorActionPreference = "Stop"

$rootDir = Split-Path -Parent $PSScriptRoot
Set-Location $rootDir

Write-Host "== Secret scan (gitleaks) =="
if (Get-Command gitleaks -ErrorAction SilentlyContinue) {
    gitleaks detect --source . --redact
    if ($LASTEXITCODE -ne 0) { throw "gitleaks found potential secrets." }
} else {
    throw "gitleaks not found on PATH. Install it from https://github.com/gitleaks/gitleaks/releases and re-run."
}

Write-Host "== Backend: mvn verify (unit, integration, ArchUnit, JaCoCo, Spotless, Checkstyle) =="
Set-Location "$rootDir/backend"
& ./mvnw.cmd -B verify
if ($LASTEXITCODE -ne 0) { throw "backend verify failed." }
Set-Location $rootDir

Write-Host "== Frontend: lint =="
Set-Location "$rootDir/frontend"
npm run lint
if ($LASTEXITCODE -ne 0) { throw "frontend lint failed." }

Write-Host "== Frontend: unit tests =="
npm test
if ($LASTEXITCODE -ne 0) { throw "frontend unit tests failed." }

Write-Host "== Frontend: build =="
npm run build
if ($LASTEXITCODE -ne 0) { throw "frontend build failed." }

Write-Host "== Frontend: Playwright E2E =="
npx playwright test
if ($LASTEXITCODE -ne 0) { throw "frontend e2e tests failed." }
Set-Location $rootDir

$pythonDir = Join-Path $rootDir "python"
$pythonServices = Get-ChildItem -Path $pythonDir -Directory -ErrorAction SilentlyContinue
if ($pythonServices) {
    Write-Host "== Python checks =="
    foreach ($service in $pythonServices) {
        Write-Host "-- $($service.FullName) --"
        Set-Location $service.FullName
        uv run ruff check .
        if ($LASTEXITCODE -ne 0) { throw "ruff failed for $($service.Name)." }
        uv run pytest
        if ($LASTEXITCODE -ne 0) { throw "pytest failed for $($service.Name)." }
        Set-Location $rootDir
    }
} else {
    Write-Host "== Python checks skipped (python/ is empty) =="
}

Write-Host "All checks passed."
