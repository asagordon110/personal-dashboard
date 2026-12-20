package com.projecttheme.today.adapter.in.web;

import com.projecttheme.today.domain.TodaySummary;
import java.time.LocalDate;

public record TodaySummaryResponse(LocalDate date) {

  public static TodaySummaryResponse from(TodaySummary summary) {
    return new TodaySummaryResponse(summary.date());
  }
}
