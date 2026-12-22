package com.projecttheme.calendar.application;

import com.projecttheme.calendar.application.port.in.GetCalendarEvents;
import com.projecttheme.calendar.application.port.out.CalendarSource;
import com.projecttheme.calendar.domain.CalendarEvent;
import com.projecttheme.calendar.domain.CalendarSourceStatus;
import com.projecttheme.calendar.domain.CalendarView;
import java.time.Instant;
import java.util.Comparator;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * Merges every registered {@link CalendarSource} into one view (SPEC.md 4.2). Spring injects every
 * bean implementing the port automatically, so adding a provider (Outlook, later) needs no change
 * here.
 */
@Service
public class GetCalendarEventsService implements GetCalendarEvents {

  private final List<CalendarSource> calendarSources;

  public GetCalendarEventsService(List<CalendarSource> calendarSources) {
    this.calendarSources = calendarSources;
  }

  @Override
  public CalendarView getEvents(Instant start, Instant end) {
    List<CalendarEvent> events =
        calendarSources.stream()
            .filter(CalendarSource::isConnected)
            .flatMap(source -> source.findEvents(start, end).stream())
            .sorted(Comparator.comparing(CalendarEvent::start))
            .toList();

    List<CalendarSourceStatus> sourceStatuses =
        calendarSources.stream()
            .map(source -> new CalendarSourceStatus(source.provider(), source.isConnected()))
            .toList();

    return new CalendarView(events, sourceStatuses);
  }
}
