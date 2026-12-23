package com.projecttheme.weekly.adapter.in.web;

import com.projecttheme.goals.adapter.in.web.GoalResponse;
import com.projecttheme.weekly.domain.WeeklyReviewSummary;
import java.time.LocalDate;
import java.util.List;

public record WeeklyReviewResponse(
    LocalDate weekStart,
    List<String> focusEntries,
    List<String> readingEntries,
    List<String> todoEntries,
    List<String> wins,
    List<LocalDate> gymDays,
    List<GoalResponse> goals) {

  public static WeeklyReviewResponse from(WeeklyReviewSummary summary) {
    return new WeeklyReviewResponse(
        summary.weekStart(),
        summary.focusEntries(),
        summary.readingEntries(),
        summary.todoEntries(),
        summary.wins(),
        summary.gymDays(),
        summary.goals().stream().map(GoalResponse::from).toList());
  }
}
