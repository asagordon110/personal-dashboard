"""Build the morning text from calendar events and notable emails."""
from datetime import datetime


def fetch_events_today(config: dict, today: datetime) -> list[dict]:
    """Return today's events as dicts with 'start', 'title'.

    TODO: Google Calendar (calendar.events.list) and Microsoft Graph
    (/me/calendarView) once OAuth is set up. Returns nothing until then.
    """
    return []


def fetch_notable_emails(config: dict, today: datetime) -> list[dict]:
    """Return notable emails as dicts with 'sender', 'subject'.

    TODO: Gmail and Outlook, read-only, filtered to senders and keywords you choose.
    """
    return []


def build_brief(config: dict, now: datetime) -> str:
    lines = [f"Good morning! {now:%A, %b %d}"]

    events = fetch_events_today(config, now)
    if events:
        lines.append("")
        lines.append("Today:")
        lines += [f"- {e['start']} {e['title']}" for e in events]
    else:
        lines.append("No events yet (calendars not connected).")

    emails = fetch_notable_emails(config, now)
    if emails:
        lines.append("")
        lines.append("Notable emails:")
        lines += [f"- {m['sender']}: {m['subject']}" for m in emails]

    return "\n".join(lines)
