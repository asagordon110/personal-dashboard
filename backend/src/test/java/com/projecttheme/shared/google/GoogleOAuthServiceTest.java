package com.projecttheme.shared.google;

import static com.github.tomakehurst.wiremock.client.WireMock.aResponse;
import static com.github.tomakehurst.wiremock.client.WireMock.configureFor;
import static com.github.tomakehurst.wiremock.client.WireMock.containing;
import static com.github.tomakehurst.wiremock.client.WireMock.post;
import static com.github.tomakehurst.wiremock.client.WireMock.postRequestedFor;
import static com.github.tomakehurst.wiremock.client.WireMock.stubFor;
import static com.github.tomakehurst.wiremock.client.WireMock.urlPathEqualTo;
import static com.github.tomakehurst.wiremock.client.WireMock.verify;
import static org.assertj.core.api.Assertions.assertThat;

import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.core.WireMockConfiguration;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class GoogleOAuthServiceTest {

  private WireMockServer wireMockServer;
  private GoogleOAuthService service;

  @TempDir private Path tokenStoreDirectory;

  @BeforeEach
  void setUp() throws IOException {
    wireMockServer = new WireMockServer(WireMockConfiguration.options().dynamicPort());
    wireMockServer.start();
    configureFor("localhost", wireMockServer.port());

    GoogleOAuthProperties properties =
        new GoogleOAuthProperties(
            "test-client-id",
            "test-client-secret",
            wireMockServer.baseUrl() + "/o/oauth2/v2/auth",
            wireMockServer.baseUrl() + "/token",
            List.of(
                "https://www.googleapis.com/auth/calendar.readonly",
                "https://www.googleapis.com/auth/gmail.readonly"),
            tokenStoreDirectory.toString(),
            "http://127.0.0.1:8080/google/oauth2callback");
    service = new GoogleOAuthService(GoogleOAuthConfig.buildFlow(properties), properties);
  }

  @AfterEach
  void tearDown() {
    wireMockServer.stop();
  }

  @Test
  void buildsAnAuthorizationUrlContainingTheClientIdAndScopes() {
    String url = service.buildAuthorizationUrl();

    assertThat(url).contains("client_id=test-client-id");
    assertThat(url).contains("calendar.readonly");
    assertThat(url).contains("gmail.readonly");
    assertThat(url).startsWith(wireMockServer.baseUrl() + "/o/oauth2/v2/auth");
  }

  @Test
  void hasNoStoredCredentialsBeforeExchangingACode() {
    assertThat(service.hasStoredCredentials()).isFalse();
  }

  @Test
  void exchangingACodeStoresCredentials() throws IOException {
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

    service.exchangeAuthorizationCode("test-auth-code");

    assertThat(service.hasStoredCredentials()).isTrue();
    verify(
        postRequestedFor(urlPathEqualTo("/token"))
            .withRequestBody(containing("code=test-auth-code"))
            .withRequestBody(containing("client_id=test-client-id"))
            .withRequestBody(containing("client_secret=test-client-secret"))
            .withRequestBody(containing("grant_type=authorization_code")));
  }
}
