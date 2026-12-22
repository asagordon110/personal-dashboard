package com.projecttheme.calendar.adapter.out.google;

import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.util.DateTime;
import com.google.api.services.calendar.Calendar;
import com.google.api.services.calendar.model.Event;
import com.google.api.services.calendar.model.EventDateTime;
import com.google.api.services.calendar.model.Events;
import com.projecttheme.calendar.application.port.out.CalendarSource;
import com.projecttheme.calendar.domain.CalendarEvent;
import com.projecttheme.calendar.domain.CalendarProvider;
import com.projecttheme.shared.google.GoogleOAuthService;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.time.Instant;
import java.util.List;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@EnableConfigurationProperties(CalendarApiProperties.class)
public class GoogleCalendarSourceAdapter implements CalendarSource {

  private static final String PRIMARY_CALENDAR_ID = "primary";

  private final GoogleOAuthService oAuthService;
  private final CalendarApiProperties properties;
  private final HttpTransport httpTransport;
  private final JsonFactory jsonFactory;

  public GoogleCalendarSourceAdapter(
      GoogleOAuthService oAuthService,
      CalendarApiProperties properties,
      HttpTransport httpTransport,
      JsonFactory jsonFactory) {
    this.oAuthService = oAuthService;
    this.properties = properties;
    this.httpTransport = httpTransport;
    this.jsonFactory = jsonFactory;
  }

  @Override
  public CalendarProvider provider() {
    return CalendarProvider.GOOGLE;
  }

  @Override
  public boolean isConnected() {
    return oAuthService.hasStoredCredentials();
  }

  @Override
  public List<CalendarEvent> findEvents(Instant start, Instant end) {
    if (!isConnected()) {
      return List.of();
    }
    try {
      Credential credential = oAuthService.loadCredential();
      Calendar calendarClient =
          new Calendar.Builder(httpTransport, jsonFactory, credential)
              .setApplicationName("Project Theme")
              .setRootUrl(properties.apiRootUrl())
              .build();
      Events events =
          calendarClient
              .events()
              .list(PRIMARY_CALENDAR_ID)
              .setTimeMin(new DateTime(start.toEpochMilli()))
              .setTimeMax(new DateTime(end.toEpochMilli()))
              .setSingleEvents(true)
              .setOrderBy("startTime")
              .execute();
      return events.getItems().stream().map(this::toDomain).toList();
    } catch (IOException e) {
      throw new UncheckedIOException(e);
    }
  }

  private CalendarEvent toDomain(Event event) {
    return new CalendarEvent(
        event.getId(),
        event.getSummary(),
        toInstant(event.getStart()),
        toInstant(event.getEnd()),
        CalendarProvider.GOOGLE);
  }

  private static Instant toInstant(EventDateTime eventDateTime) {
    DateTime dateTime =
        eventDateTime.getDateTime() != null ? eventDateTime.getDateTime() : eventDateTime.getDate();
    return Instant.ofEpochMilli(dateTime.getValue());
  }
}
