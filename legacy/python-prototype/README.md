# Morning Brief (localhost)

A small, dependency-free Python app that texts you a daily agenda at 6:00am Central.
It uses only the Python standard library, so there is nothing to install beyond Python 3.9+.

## Setup

1. Copy `config.example.json` to `config.json` and fill in:
   - `to_number`: your personal cell number (kept out of the code on purpose)
   - `twilio.account_sid`, `twilio.auth_token`, `twilio.from_number`: from your free Twilio trial
   - Twilio trial accounts can only text phone numbers you verify in the Twilio console.
2. Test without sending anything:
   `python -m app.scheduler --once --dry-run`
3. Send one real test text:
   `python -m app.scheduler --once`
4. Run the daily scheduler (keep this terminal open, or set it to start at login):
   `python -m app.scheduler`

## What's built vs. still to do

- Built: SMS sending through Twilio, the 6am scheduler, duplicate protection (it sends once per day),
  and starting nutrition targets.
- To do: Google Calendar and Outlook fetching (`app/brief.py` has stubs that return empty lists),
  Gmail and Outlook email filtering, and the goals and vision board UI.

## Nutrition targets

`app/nutrition.py` gives a rough starting point for a lean bulk: a 300 kcal surplus, 1 g protein per lb,
fat at 0.35 g per lb, and carbs filling the rest for energy. The maintenance estimate (15 kcal per lb)
is only a placeholder. Adjust it from your weekly weight average, aiming for about 0.25–0.5 lb gained per week.
Weekend cheat days are counted in the weekly average, not checked against a single day.

## Privacy

- Your phone number lives only in `config.json` on your machine.
- `config.json` is listed in `.gitignore` so it isn't committed by accident.
