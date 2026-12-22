package com.projecttheme.calendar.adapter.in.web;

import com.projecttheme.calendar.application.port.in.GetCalendarEvents;
import java.time.Instant;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/calendar", produces = MediaType.APPLICATION_JSON_VALUE)
public class CalendarController {

  private final GetCalendarEvents getCalendarEvents;

  public CalendarController(GetCalendarEvents getCalendarEvents) {
    this.getCalendarEvents = getCalendarEvents;
  }

  @GetMapping("/events")
  public CalendarViewResponse events(
      @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant start,
      @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant end) {
    return CalendarViewResponse.from(getCalendarEvents.getEvents(start, end));
  }
}
