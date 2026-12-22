package com.projecttheme.morningbrief.adapter.out.smtp;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.boot.mail.autoconfigure.MailProperties;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

class GmailSmtpNotifierTest {

  @Test
  void sendsToSelfWithTheGivenSubjectAndBody() {
    JavaMailSender mailSender = mock(JavaMailSender.class);
    MailProperties mailProperties = new MailProperties();
    mailProperties.setUsername("owner@gmail.com");
    GmailSmtpNotifier notifier = new GmailSmtpNotifier(mailSender, mailProperties);

    notifier.send("Morning brief - 2026-12-22", "Today's events: ...");

    ArgumentCaptor<SimpleMailMessage> captor = ArgumentCaptor.forClass(SimpleMailMessage.class);
    verify(mailSender).send(captor.capture());
    SimpleMailMessage sent = captor.getValue();
    assertThat(sent.getFrom()).isEqualTo("owner@gmail.com");
    assertThat(sent.getTo()).containsExactly("owner@gmail.com");
    assertThat(sent.getSubject()).isEqualTo("Morning brief - 2026-12-22");
    assertThat(sent.getText()).isEqualTo("Today's events: ...");
  }
}
