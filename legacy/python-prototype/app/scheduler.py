"""Send the morning brief once a day at the configured local time.

Usage:
  python -m app.scheduler --once --dry-run   # print the brief, send nothing
  python -m app.scheduler --once             # send one brief now
  python -m app.scheduler                    # run forever, send at send_time daily
"""
import argparse
import json
import time
from datetime import datetime
from pathlib import Path
from zoneinfo import ZoneInfo

from app.brief import build_brief
from app.sms import send_sms

ROOT = Path(__file__).resolve().parent.parent


def load_config() -> dict:
    path = ROOT / "config.json"
    if not path.exists():
        raise SystemExit("config.json not found. Copy config.example.json and fill it in.")
    return json.loads(path.read_text())


def load_state(path: Path) -> dict:
    return json.loads(path.read_text()) if path.exists() else {}


def save_state(path: Path, state: dict) -> None:
    path.write_text(json.dumps(state, indent=2))


def send_brief(config: dict, now: datetime, dry_run: bool) -> None:
    body = build_brief(config, now)
    if dry_run:
        print(body)
        return
    tw = config["twilio"]
    send_sms(tw["account_sid"], tw["auth_token"], tw["from_number"], config["to_number"], body)


def main() -> None:
    parser = argparse.ArgumentParser()
    parser.add_argument("--once", action="store_true", help="send (or print) one brief and exit")
    parser.add_argument("--dry-run", action="store_true", help="print instead of texting")
    args = parser.parse_args()

    config = load_config()
    tz = ZoneInfo(config["timezone"])
    state_path = ROOT / config.get("state_file", "state.json")

    if args.once:
        send_brief(config, datetime.now(tz), args.dry_run)
        return

    send_hour, send_minute = (int(p) for p in config["send_time"].split(":"))
    print(f"Scheduler running. Brief goes out daily at {config['send_time']} {config['timezone']}.")
    while True:
        now = datetime.now(tz)
        today = now.date().isoformat()
        state = load_state(state_path)
        due = (now.hour, now.minute) >= (send_hour, send_minute)
        if due and state.get("last_sent") != today:
            send_brief(config, now, args.dry_run)
            state["last_sent"] = today
            save_state(state_path, state)
        time.sleep(30)


if __name__ == "__main__":
    main()
