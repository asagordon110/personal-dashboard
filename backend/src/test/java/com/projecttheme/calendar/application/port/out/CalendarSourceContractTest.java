package com.projecttheme.calendar.application.port.out;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.calendar.domain.CalendarEvent;
import java.time.Instant;
import java.util.List;
import org.junit.jupiter.api.Test;

/**
 * The shared contract every {@link CalendarSource} implementation must satisfy (SPEC.md 6.2/8.2),
 * so a new provider (Outlook, later) can be added without changing anything that depends on this
 * port.
 */
public abstract class CalendarSourceContractTest {

  /**
   * The range every test queries with. Exposed so a remote-API-backed adapter's {@link
   * #givenConnectedWithEvents} can simulate the provider's own server-side range filtering against
   * the exact same bounds, instead of returning everything regardless of range.
   */
  protected static final Instant RANGE_START = Instant.parse("2026-12-21T00:00:00Z");

  protected static final Instant RANGE_END = Instant.parse("2026-12-22T00:00:00Z");

  protected abstract CalendarSource calendarSource();

  protected abstract void givenNotConnected();

  /**
   * Registers the given events as what the provider will return for a {@link #RANGE_START}/{@link
   * #RANGE_END} query.
   */
  protected abstract void givenConnectedWithEvents(List<StubEvent> events);

  @Test
  void reportsNotConnectedWithNoEventsWhenNoCredentialsAreStored() {
    givenNotConnected();

    assertThat(calendarSource().isConnected()).isFalse();
    assertThat(calendarSource().findEvents(RANGE_START, RANGE_END)).isEmpty();
  }

  @Test
  void returnsOnlyEventsWithinTheRequestedRangeSortedByStart() {
    StubEvent inRangeLater =
        new StubEvent(
            "2", "Dentist", RANGE_START.plusSeconds(7200), RANGE_START.plusSeconds(10800));
    StubEvent inRangeEarlier =
        new StubEvent("1", "Standup", RANGE_START.plusSeconds(3600), RANGE_START.plusSeconds(5400));
    StubEvent outOfRange =
        new StubEvent("3", "Next week", RANGE_END.plusSeconds(3600), RANGE_END.plusSeconds(7200));
    givenConnectedWithEvents(List.of(inRangeLater, inRangeEarlier, outOfRange));

    List<CalendarEvent> events = calendarSource().findEvents(RANGE_START, RANGE_END);

    assertThat(events).extracting(CalendarEvent::id).containsExactly("1", "2");
    assertThat(events)
        .allSatisfy(event -> assertThat(event.source()).isEqualTo(calendarSource().provider()));
  }

  /** A provider-agnostic event fixture for {@link #givenConnectedWithEvents}. */
  public record StubEvent(String id, String title, Instant start, Instant end) {}
}
