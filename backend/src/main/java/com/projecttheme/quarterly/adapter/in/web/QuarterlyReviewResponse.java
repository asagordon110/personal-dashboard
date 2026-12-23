package com.projecttheme.quarterly.adapter.in.web;

import com.projecttheme.goals.adapter.in.web.GoalResponse;
import com.projecttheme.quarterly.domain.QuarterlyReview;
import java.time.LocalDate;
import java.util.List;

public record QuarterlyReviewResponse(
    int year,
    int quarter,
    List<String> readingEntries,
    List<String> improvementEntries,
    List<String> wins,
    List<GoalResponse> goals,
    List<WeeklyTrainingCountResponse> weeklyTrainingCounts) {

  public static QuarterlyReviewResponse from(QuarterlyReview review) {
    return new QuarterlyReviewResponse(
        review.year(),
        review.quarter(),
        review.readingEntries(),
        review.improvementEntries(),
        review.wins(),
        review.goals().stream().map(GoalResponse::from).toList(),
        review.weeklyTrainingCounts().stream().map(WeeklyTrainingCountResponse::from).toList());
  }

  public record WeeklyTrainingCountResponse(LocalDate weekStart, int daysTrained) {

    public static WeeklyTrainingCountResponse from(
        com.projecttheme.quarterly.domain.WeeklyTrainingCount count) {
      return new WeeklyTrainingCountResponse(count.weekStart(), count.daysTrained());
    }
  }
}
