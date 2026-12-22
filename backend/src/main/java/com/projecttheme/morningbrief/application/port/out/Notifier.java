package com.projecttheme.morningbrief.application.port.out;

/** One owner, one channel today (Gmail SMTP) - kept generic so Telegram or ntfy can be added. */
public interface Notifier {

  void send(String subject, String body);
}
