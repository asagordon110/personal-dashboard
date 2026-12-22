package com.projecttheme.calendar.application.port.in;

import com.projecttheme.calendar.domain.CalendarView;
import java.time.Instant;

public interface GetCalendarEvents {

  CalendarView getEvents(Instant start, Instant end);
}
