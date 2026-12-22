package com.projecttheme.morningbrief.adapter.out.smtp;

import com.projecttheme.morningbrief.application.port.out.Notifier;
import org.springframework.boot.mail.autoconfigure.MailProperties;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

/**
 * Sends to the owner's own inbox (SPEC.md 4.5) - one owner, so from and to are the same address.
 */
@Component
public class GmailSmtpNotifier implements Notifier {

  private final JavaMailSender mailSender;
  private final MailProperties mailProperties;

  public GmailSmtpNotifier(JavaMailSender mailSender, MailProperties mailProperties) {
    this.mailSender = mailSender;
    this.mailProperties = mailProperties;
  }

  @Override
  public void send(String subject, String body) {
    SimpleMailMessage message = new SimpleMailMessage();
    message.setFrom(mailProperties.getUsername());
    message.setTo(mailProperties.getUsername());
    message.setSubject(subject);
    message.setText(body);
    mailSender.send(message);
  }
}
