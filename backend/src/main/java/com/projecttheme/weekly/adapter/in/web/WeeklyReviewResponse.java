package com.projecttheme.weekly.adapter.in.web;

import com.projecttheme.weekly.domain.WeeklyReviewSummary;
import java.time.LocalDate;
import java.util.List;

public record WeeklyReviewResponse(
    LocalDate weekStart,
    String mainFocus,
    String reading,
    List<String> wins,
    List<LocalDate> gymDays) {

  public static WeeklyReviewResponse from(WeeklyReviewSummary summary) {
    return new WeeklyReviewResponse(
        summary.weekStart(),
        summary.mainFocus(),
        summary.reading(),
        summary.wins(),
        summary.gymDays());
  }
}
