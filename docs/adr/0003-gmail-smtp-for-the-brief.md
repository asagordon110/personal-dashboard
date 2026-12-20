# 0003. Gmail SMTP for the morning brief

## Context

The brief needs a free delivery channel to the owner's phone or inbox every morning at 6am (SPEC.md 4.5). The Python prototype used Twilio, but Twilio's free trial cannot send custom message bodies, so it was dropped. The options considered were Telegram, ntfy.sh, and Gmail SMTP with an App Password.

## Decision

Use Gmail SMTP with an App Password, sending the brief to the owner's own inbox (SPEC.md 13, decisions log).

## Consequences

- Requires 2-Step Verification enabled on the Google account to generate an App Password; no bot setup or topic-name secrecy (as Telegram/ntfy would need).
- The sender sits behind a `Notifier` port (ADR 0001), so Telegram or ntfy can be added later as an additional adapter without changing `GenerateMorningBrief` use case logic.
- Email delivery is not instant push-notification-style; the owner accepted this trade-off for simplicity over Telegram/ntfy.
- The old Twilio adapter (`legacy/python-prototype/app/sms.py`) is kept only as reference material, not ported.
