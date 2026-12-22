package com.projecttheme.calendar.application.port.out;

import com.projecttheme.calendar.domain.CalendarEvent;
import com.projecttheme.calendar.domain.CalendarProvider;
import java.time.Instant;
import java.util.List;

/**
 * One calendar provider (SPEC.md 6.2). Every implementation passes {@link
 * CalendarSourceContractTest} so new providers (Outlook, later) can be added without changing
 * anything that depends on this port.
 */
public interface CalendarSource {

  CalendarProvider provider();

  boolean isConnected();

  List<CalendarEvent> findEvents(Instant start, Instant end);
}
