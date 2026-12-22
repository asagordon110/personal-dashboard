package com.projecttheme.morningbrief.adapter.out.gmail;

import static com.github.tomakehurst.wiremock.client.WireMock.aResponse;
import static com.github.tomakehurst.wiremock.client.WireMock.configureFor;
import static com.github.tomakehurst.wiremock.client.WireMock.equalTo;
import static com.github.tomakehurst.wiremock.client.WireMock.get;
import static com.github.tomakehurst.wiremock.client.WireMock.getRequestedFor;
import static com.github.tomakehurst.wiremock.client.WireMock.okJson;
import static com.github.tomakehurst.wiremock.client.WireMock.post;
import static com.github.tomakehurst.wiremock.client.WireMock.stubFor;
import static com.github.tomakehurst.wiremock.client.WireMock.urlPathEqualTo;
import static com.github.tomakehurst.wiremock.client.WireMock.verify;
import static org.assertj.core.api.Assertions.assertThat;

import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.core.WireMockConfiguration;
import com.google.api.client.auth.oauth2.AuthorizationCodeFlow;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.projecttheme.morningbrief.domain.NotableEmail;
import com.projecttheme.shared.google.GoogleOAuthConfig;
import com.projecttheme.shared.google.GoogleOAuthProperties;
import com.projecttheme.shared.google.GoogleOAuthService;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class GmailNotableEmailsAdapterTest {

  private WireMockServer wireMockServer;
  private GoogleOAuthService oAuthService;
  private GmailNotableEmailsAdapter adapter;

  @TempDir private Path tokenStoreDirectory;

  @BeforeEach
  void setUp() throws IOException {
    wireMockServer = new WireMockServer(WireMockConfiguration.options().dynamicPort());
    wireMockServer.start();
    configureFor("localhost", wireMockServer.port());

    GoogleOAuthProperties oAuthProperties =
        new GoogleOAuthProperties(
            "test-client-id",
            "test-client-secret",
            wireMockServer.baseUrl() + "/o/oauth2/v2/auth",
            wireMockServer.baseUrl() + "/token",
            List.of("https://www.googleapis.com/auth/gmail.readonly"),
            tokenStoreDirectory.toString(),
            "http://127.0.0.1:8080/google/oauth2callback");
    AuthorizationCodeFlow flow = GoogleOAuthConfig.buildFlow(oAuthProperties);
    oAuthService = new GoogleOAuthService(flow, oAuthProperties);
    GmailApiProperties gmailApiProperties = new GmailApiProperties(wireMockServer.baseUrl() + "/");
    adapter =
        new GmailNotableEmailsAdapter(
            oAuthService,
            gmailApiProperties,
            new NetHttpTransport(),
            GsonFactory.getDefaultInstance());
  }

  @AfterEach
  void tearDown() {
    wireMockServer.stop();
  }

  @Test
  void returnsNoEmailsWhenNotConnected() {
    assertThat(adapter.findRecentPrimaryUnread()).isEmpty();
  }

  @Test
  void queriesThePrimaryTabForUnreadMailFromTheLastDayAndFetchesSenderAndSubjectOnly() {
    storeFakeCredential();
    stubFor(
        get(urlPathEqualTo("/gmail/v1/users/me/messages"))
            .withQueryParam("q", equalTo("category:primary is:unread newer_than:1d"))
            .willReturn(
                okJson(
                    """
                    {"messages": [{"id": "msg-1"}, {"id": "msg-2"}]}
                    """)));
    stubFor(
        get(urlPathEqualTo("/gmail/v1/users/me/messages/msg-1"))
            .willReturn(
                okJson(
                    """
                    {"id": "msg-1", "payload": {"headers": [
                      {"name": "From", "value": "boss@work.com"},
                      {"name": "Subject", "value": "Project update"}
                    ]}}
                    """)));
    stubFor(
        get(urlPathEqualTo("/gmail/v1/users/me/messages/msg-2"))
            .willReturn(
                okJson(
                    """
                    {"id": "msg-2", "payload": {"headers": [
                      {"name": "From", "value": "friend@example.com"},
                      {"name": "Subject", "value": "Lunch?"}
                    ]}}
                    """)));

    List<NotableEmail> notableEmails = adapter.findRecentPrimaryUnread();

    assertThat(notableEmails)
        .containsExactly(
            new NotableEmail("boss@work.com", "Project update"),
            new NotableEmail("friend@example.com", "Lunch?"));
    verify(
        getRequestedFor(urlPathEqualTo("/gmail/v1/users/me/messages/msg-1"))
            .withQueryParam("format", equalTo("metadata"))
            .withQueryParam("metadataHeaders", equalTo("From"))
            .withQueryParam("metadataHeaders", equalTo("Subject")));
  }

  private void storeFakeCredential() {
    stubFor(
        post(urlPathEqualTo("/token"))
            .willReturn(
                aResponse()
                    .withHeader("Content-Type", "application/json")
                    .withBody(
                        """
                        {"access_token":"test-access-token","refresh_token":"test-refresh-token",\
                        "expires_in":3600,"token_type":"Bearer"}\
                        """)));
    oAuthService.exchangeAuthorizationCode("test-auth-code");
  }
}
