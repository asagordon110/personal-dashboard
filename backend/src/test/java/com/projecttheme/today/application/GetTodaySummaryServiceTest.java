package com.projecttheme.today.application;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.today.domain.TodaySummary;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import org.junit.jupiter.api.Test;

class GetTodaySummaryServiceTest {

  @Test
  void returnsTodaysDateFromTheInjectedClock() {
    Clock fixedClock =
        Clock.fixed(Instant.parse("2026-12-20T05:00:00Z"), ZoneId.of("America/Chicago"));
    GetTodaySummaryService service = new GetTodaySummaryService(fixedClock);

    TodaySummary summary = service.getTodaySummary();

    assertThat(summary.date()).isEqualTo(LocalDate.of(2026, 12, 19));
  }
}
