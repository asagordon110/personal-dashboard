package com.projecttheme.morningbrief.adapter.out.gmail;

import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.json.JsonFactory;
import com.google.api.services.gmail.Gmail;
import com.google.api.services.gmail.model.Message;
import com.google.api.services.gmail.model.MessagePartHeader;
import com.projecttheme.morningbrief.application.port.out.NotableEmailSource;
import com.projecttheme.morningbrief.domain.NotableEmail;
import com.projecttheme.shared.google.GoogleOAuthService;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.List;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@EnableConfigurationProperties(GmailApiProperties.class)
public class GmailNotableEmailsAdapter implements NotableEmailSource {

  private static final String USER_ID = "me";
  private static final String NOTABLE_QUERY = "category:primary is:unread newer_than:1d";

  private final GoogleOAuthService oAuthService;
  private final GmailApiProperties properties;
  private final HttpTransport httpTransport;
  private final JsonFactory jsonFactory;

  public GmailNotableEmailsAdapter(
      GoogleOAuthService oAuthService,
      GmailApiProperties properties,
      HttpTransport httpTransport,
      JsonFactory jsonFactory) {
    this.oAuthService = oAuthService;
    this.properties = properties;
    this.httpTransport = httpTransport;
    this.jsonFactory = jsonFactory;
  }

  @Override
  public List<NotableEmail> findRecentPrimaryUnread() {
    if (!oAuthService.hasStoredCredentials()) {
      return List.of();
    }
    try {
      Credential credential = oAuthService.loadCredential();
      Gmail gmailClient =
          new Gmail.Builder(httpTransport, jsonFactory, credential)
              .setApplicationName("Project Theme")
              .setRootUrl(properties.gmailApiRootUrl())
              .build();
      List<Message> messages =
          gmailClient.users().messages().list(USER_ID).setQ(NOTABLE_QUERY).execute().getMessages();
      if (messages == null) {
        return List.of();
      }
      return messages.stream()
          .map(message -> toNotableEmail(gmailClient, message.getId()))
          .toList();
    } catch (IOException e) {
      throw new UncheckedIOException(e);
    }
  }

  private NotableEmail toNotableEmail(Gmail gmailClient, String messageId) {
    try {
      Message message =
          gmailClient
              .users()
              .messages()
              .get(USER_ID, messageId)
              .setFormat("metadata")
              .setMetadataHeaders(List.of("From", "Subject"))
              .execute();
      String sender = header(message, "From");
      String subject = header(message, "Subject");
      return new NotableEmail(sender, subject);
    } catch (IOException e) {
      throw new UncheckedIOException(e);
    }
  }

  private static String header(Message message, String name) {
    for (MessagePartHeader header : message.getPayload().getHeaders()) {
      if (header.getName().equals(name)) {
        return header.getValue();
      }
    }
    return "";
  }
}
