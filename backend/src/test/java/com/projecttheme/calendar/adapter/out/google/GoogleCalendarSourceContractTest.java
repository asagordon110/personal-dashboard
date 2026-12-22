package com.projecttheme.calendar.adapter.out.google;

import static com.github.tomakehurst.wiremock.client.WireMock.aResponse;
import static com.github.tomakehurst.wiremock.client.WireMock.configureFor;
import static com.github.tomakehurst.wiremock.client.WireMock.get;
import static com.github.tomakehurst.wiremock.client.WireMock.okJson;
import static com.github.tomakehurst.wiremock.client.WireMock.post;
import static com.github.tomakehurst.wiremock.client.WireMock.stubFor;
import static com.github.tomakehurst.wiremock.client.WireMock.urlPathEqualTo;
import static com.github.tomakehurst.wiremock.client.WireMock.urlPathMatching;

import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.core.WireMockConfiguration;
import com.google.api.client.auth.oauth2.AuthorizationCodeFlow;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.projecttheme.calendar.application.port.out.CalendarSource;
import com.projecttheme.calendar.application.port.out.CalendarSourceContractTest;
import com.projecttheme.shared.google.GoogleOAuthConfig;
import com.projecttheme.shared.google.GoogleOAuthProperties;
import com.projecttheme.shared.google.GoogleOAuthService;
import java.io.IOException;
import java.nio.file.Path;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.io.TempDir;

class GoogleCalendarSourceContractTest extends CalendarSourceContractTest {

  private WireMockServer wireMockServer;
  private GoogleOAuthService oAuthService;
  private GoogleCalendarSourceAdapter adapter;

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
            List.of("https://www.googleapis.com/auth/calendar.readonly"),
            tokenStoreDirectory.toString(),
            "http://127.0.0.1:8080/google/oauth2callback");
    AuthorizationCodeFlow flow = GoogleOAuthConfig.buildFlow(oAuthProperties);
    oAuthService = new GoogleOAuthService(flow, oAuthProperties);
    CalendarApiProperties calendarApiProperties =
        new CalendarApiProperties(wireMockServer.baseUrl() + "/");
    adapter =
        new GoogleCalendarSourceAdapter(
            oAuthService,
            calendarApiProperties,
            new NetHttpTransport(),
            GsonFactory.getDefaultInstance());
  }

  @AfterEach
  void tearDown() {
    wireMockServer.stop();
  }

  @Override
  protected CalendarSource calendarSource() {
    return adapter;
  }

  @Override
  protected void givenNotConnected() {
    // No credentials ever stored in the fresh @TempDir token store - already "not connected".
  }

  @Override
  protected void givenConnectedWithEvents(List<StubEvent> events) {
    storeFakeCredential();
    // Simulates Google's own server-side timeMin/timeMax filtering (for a RANGE_START/RANGE_END
    // query) and orderBy=startTime sorting, since the stub otherwise has no way to know what the
    // adapter will ask for and returns items in whatever order the test fixture built them in.
    String items =
        events.stream()
            .filter(
                event -> !event.start().isBefore(RANGE_START) && event.start().isBefore(RANGE_END))
            .sorted(Comparator.comparing(StubEvent::start))
            .map(event ->
                """
                {
                  "id": "%s",
                  "summary": "%s",
                  "start": {"dateTime": "%s"},
                  "end": {"dateTime": "%s"}
                }
                """
                    .formatted(
                        event.id(),
                        event.title(),
                        DateTimeFormatter.ISO_INSTANT.format(event.start()),
                        DateTimeFormatter.ISO_INSTANT.format(event.end())))
            .collect(Collectors.joining(","));
    stubFor(
        get(urlPathMatching("/calendar/v3/calendars/primary/events"))
            .willReturn(okJson("{\"items\": [" + items + "]}")));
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
