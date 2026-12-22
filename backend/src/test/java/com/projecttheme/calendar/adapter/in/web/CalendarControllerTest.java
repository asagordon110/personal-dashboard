package com.projecttheme.calendar.adapter.in.web;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.assertj.MockMvcTester.create;

import com.projecttheme.calendar.application.port.in.GetCalendarEvents;
import com.projecttheme.calendar.domain.CalendarEvent;
import com.projecttheme.calendar.domain.CalendarProvider;
import com.projecttheme.calendar.domain.CalendarSourceStatus;
import com.projecttheme.calendar.domain.CalendarView;
import java.time.Instant;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(CalendarController.class)
class CalendarControllerTest {

  @Autowired private MockMvc mockMvc;

  @MockitoBean private GetCalendarEvents getCalendarEvents;

  @Test
  void returnsMergedEventsAndSourceStatuses() {
    CalendarEvent event =
        new CalendarEvent(
            "1",
            "Standup",
            Instant.parse("2026-12-21T15:00:00Z"),
            Instant.parse("2026-12-21T15:30:00Z"),
            CalendarProvider.GOOGLE);
    given(
            getCalendarEvents.getEvents(
                Instant.parse("2026-12-21T00:00:00Z"), Instant.parse("2026-12-22T00:00:00Z")))
        .willReturn(
            new CalendarView(
                List.of(event), List.of(new CalendarSourceStatus(CalendarProvider.GOOGLE, true))));

    create(mockMvc)
        .get()
        .uri("/calendar/events?start=2026-12-21T00:00:00Z&end=2026-12-22T00:00:00Z")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$.events[0].title")
        .isEqualTo("Standup");
  }

  @Test
  void reportsADisconnectedSource() {
    given(
            getCalendarEvents.getEvents(
                Instant.parse("2026-12-21T00:00:00Z"), Instant.parse("2026-12-22T00:00:00Z")))
        .willReturn(
            new CalendarView(
                List.of(), List.of(new CalendarSourceStatus(CalendarProvider.GOOGLE, false))));

    create(mockMvc)
        .get()
        .uri("/calendar/events?start=2026-12-21T00:00:00Z&end=2026-12-22T00:00:00Z")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$.sourceStatuses[0].connected")
        .isEqualTo(false);
  }
}
