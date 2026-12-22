package com.projecttheme.calendar.application;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.calendar.application.port.out.CalendarSource;
import com.projecttheme.calendar.domain.CalendarEvent;
import com.projecttheme.calendar.domain.CalendarProvider;
import com.projecttheme.calendar.domain.CalendarSourceStatus;
import com.projecttheme.calendar.domain.CalendarView;
import java.time.Instant;
import java.util.List;
import org.junit.jupiter.api.Test;

class GetCalendarEventsServiceTest {

  private static final Instant RANGE_START = Instant.parse("2026-12-21T00:00:00Z");
  private static final Instant RANGE_END = Instant.parse("2026-12-22T00:00:00Z");

  @Test
  void sortsEventsFromAConnectedSourceByStartAndReportsItConnected() {
    CalendarEvent later =
        new CalendarEvent(
            "g2",
            "Dentist",
            RANGE_START.plusSeconds(7200),
            RANGE_START.plusSeconds(10800),
            CalendarProvider.GOOGLE);
    CalendarEvent earlier =
        new CalendarEvent(
            "g1",
            "Standup",
            RANGE_START.plusSeconds(3600),
            RANGE_START.plusSeconds(5400),
            CalendarProvider.GOOGLE);
    FakeCalendarSource connected =
        new FakeCalendarSource(CalendarProvider.GOOGLE, true, List.of(later, earlier));
    GetCalendarEventsService service = new GetCalendarEventsService(List.of(connected));

    CalendarView view = service.getEvents(RANGE_START, RANGE_END);

    assertThat(view.events()).extracting(CalendarEvent::id).containsExactly("g1", "g2");
    assertThat(view.sourceStatuses())
        .containsExactly(new CalendarSourceStatus(CalendarProvider.GOOGLE, true));
  }

  @Test
  void reportsANotConnectedSourceWithNoEvents() {
    FakeCalendarSource notConnected =
        new FakeCalendarSource(CalendarProvider.GOOGLE, false, List.of());
    GetCalendarEventsService service = new GetCalendarEventsService(List.of(notConnected));

    CalendarView view = service.getEvents(RANGE_START, RANGE_END);

    assertThat(view.events()).isEmpty();
    assertThat(view.sourceStatuses())
        .containsExactly(new CalendarSourceStatus(CalendarProvider.GOOGLE, false));
  }

  private record FakeCalendarSource(
      CalendarProvider provider, boolean connected, List<CalendarEvent> events)
      implements CalendarSource {

    @Override
    public boolean isConnected() {
      return connected;
    }

    @Override
    public List<CalendarEvent> findEvents(Instant start, Instant end) {
      return connected ? events : List.of();
    }
  }
}
