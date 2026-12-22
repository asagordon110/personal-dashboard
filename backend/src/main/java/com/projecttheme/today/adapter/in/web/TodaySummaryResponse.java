package com.projecttheme.today.adapter.in.web;

import com.projecttheme.calendar.adapter.in.web.CalendarViewResponse;
import com.projecttheme.goals.adapter.in.web.GoalResponse;
import com.projecttheme.nutrition.adapter.in.web.NutritionTargetsResponse;
import com.projecttheme.today.domain.TodaySummary;
import com.projecttheme.training.adapter.in.web.TrainingSetResponse;
import java.time.LocalDate;
import java.util.List;

public record TodaySummaryResponse(
    LocalDate date,
    CalendarViewResponse calendar,
    List<TrainingSetResponse> todaysTrainingSets,
    NutritionTargetsResponse nutritionTargets,
    List<GoalResponse> goals) {

  public static TodaySummaryResponse from(TodaySummary summary) {
    return new TodaySummaryResponse(
        summary.date(),
        CalendarViewResponse.from(summary.calendar()),
        summary.todaysTrainingSets().stream().map(TrainingSetResponse::from).toList(),
        NutritionTargetsResponse.from(summary.nutritionTargets()),
        summary.goals().stream().map(GoalResponse::from).toList());
  }
}
