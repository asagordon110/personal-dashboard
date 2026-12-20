package com.projecttheme.today.application;

import com.projecttheme.today.application.port.in.GetTodaySummary;
import com.projecttheme.today.domain.TodaySummary;
import java.time.Clock;
import java.time.LocalDate;
import org.springframework.stereotype.Service;

@Service
public class GetTodaySummaryService implements GetTodaySummary {

  private final Clock clock;

  public GetTodaySummaryService(Clock clock) {
    this.clock = clock;
  }

  @Override
  public TodaySummary getTodaySummary() {
    return new TodaySummary(LocalDate.now(clock));
  }
}
