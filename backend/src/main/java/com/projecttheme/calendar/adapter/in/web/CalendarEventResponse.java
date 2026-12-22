package com.projecttheme.calendar.adapter.in.web;

import com.projecttheme.calendar.domain.CalendarEvent;
import com.projecttheme.calendar.domain.CalendarProvider;
import java.time.Instant;

public record CalendarEventResponse(
    String id, String title, Instant start, Instant end, CalendarProvider source) {

  public static CalendarEventResponse from(CalendarEvent event) {
    return new CalendarEventResponse(
        event.id(), event.title(), event.start(), event.end(), event.source());
  }
}
