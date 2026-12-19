"""Send SMS through Twilio's REST API using only the standard library."""
import base64
import json
import urllib.error
import urllib.parse
import urllib.request


def send_sms(account_sid: str, auth_token: str, from_number: str, to_number: str, body: str) -> dict:
    url = f"https://api.twilio.com/2010-04-01/Accounts/{account_sid}/Messages.json"
    data = urllib.parse.urlencode({
        "From": from_number,
        "To": to_number,
        "Body": body[:1600],  # Twilio's practical length limit for one message
    }).encode()
    req = urllib.request.Request(url, data=data, method="POST")
    token = base64.b64encode(f"{account_sid}:{auth_token}".encode()).decode()
    req.add_header("Authorization", f"Basic {token}")
    try:
        with urllib.request.urlopen(req, timeout=30) as resp:
            return json.loads(resp.read())
    except urllib.error.HTTPError as e:
        # Twilio puts the real reason (code + message) in the response body.
        detail = e.read().decode(errors="replace")
        try:
            err = json.loads(detail)
            detail = f"Twilio error {err.get('code')}: {err.get('message')} ({err.get('more_info')})"
        except ValueError:
            pass
        raise SystemExit(f"SMS failed (HTTP {e.code}). {detail}") from None
