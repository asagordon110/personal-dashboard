# 0006. Google's official API client library for Calendar OAuth

## Context

SPEC.md 4.2 asks for read-only Google Calendar access via `calendar.events.list` behind an OAuth desktop-app flow, with refresh tokens stored locally (SPEC.md 5.4). Implementing OAuth2's authorization-code flow and token refresh correctly by hand is exactly the kind of security-sensitive code SPEC.md's "minimal dependencies" principle (§2) still expects a library for: "add a library only when it clearly pays off."

## Decision

Use Google's own Java client libraries: `google-api-client` and `google-oauth-client` for the OAuth2 flow and credential storage, `google-api-services-calendar` for the generated Calendar API client, and `google-http-client-gson` for JSON (not the deprecated `google-http-client-jackson2`). The generic `com.google.api.client.auth.oauth2.AuthorizationCodeFlow` is used instead of the Google-specific `GoogleAuthorizationCodeFlow` subclass, so every URL (authorization server, token server, Calendar API root) is configurable — tests point all three at a WireMock server, production points at the real Google endpoints.

## Consequences

- No hand-rolled OAuth2 token exchange, refresh, or storage code; Google's library handles correctness details (PKCE support if ever needed, token refresh timing, credential persistence via `FileDataStoreFactory`) that would be easy to get subtly wrong.
- Four new dependencies, all from Google's own actively-maintained client library family — not a grab-bag of third-party OAuth helpers.
- Every test in `calendar/adapter/out/google` runs against WireMock, never real Google infrastructure; this only gets exercised against the real API once the owner completes the one-time Google Cloud Console setup and clicks through the connect flow by hand.
- Outlook's future adapter will likely bring its own client library (Microsoft Graph SDK or a plain HTTP client) — this ADR covers Google only.
