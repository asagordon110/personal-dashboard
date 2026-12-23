package com.projecttheme.today.application;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.calendar.application.port.in.GetCalendarEvents;
import com.projecttheme.calendar.domain.CalendarView;
import com.projecttheme.goals.application.port.in.GetGoals;
import com.projecttheme.goals.domain.Goal;
import com.projecttheme.goals.domain.LinkedComponent;
import com.projecttheme.nutrition.application.port.in.GetNutritionTargets;
import com.projecttheme.nutrition.domain.NutritionTargets;
import com.projecttheme.today.domain.TodaySummary;
import com.projecttheme.training.application.port.in.GetTodaysTrainingLog;
import com.projecttheme.training.domain.TrainingSet;
import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import org.junit.jupiter.api.Test;

class GetTodaySummaryServiceTest {

  private static final Clock FIXED_CLOCK =
      Clock.fixed(Instant.parse("2026-12-20T05:00:00Z"), ZoneId.of("America/Chicago"));

  @Test
  void aggregatesTodaysDataFromAllFourFeatures() {
    CalendarView calendarView = new CalendarView(List.of(), List.of());
    List<TrainingSet> trainingSets =
        List.of(
            new TrainingSet(
                LocalDate.of(2026, 12, 19), "Bench Press", 1, 10, BigDecimal.valueOf(135), 8, 10));
    NutritionTargets nutritionTargets = new NutritionTargets(2200, 180, 200, 70);
    List<Goal> goals =
        List.of(
            new Goal(
                1, "Bench 225", LocalDate.of(2027, 6, 1), LinkedComponent.TRAINING, 40, false));

    GetCalendarEvents getCalendarEvents =
        (start, end) -> {
          assertThat(start).isEqualTo(Instant.parse("2026-12-19T06:00:00Z"));
          assertThat(end).isEqualTo(Instant.parse("2026-12-20T06:00:00Z"));
          return calendarView;
        };
    GetTodaysTrainingLog getTodaysTrainingLog = () -> trainingSets;
    GetNutritionTargets getNutritionTargets = () -> nutritionTargets;
    GetGoals getGoals = () -> goals;

    GetTodaySummaryService service =
        new GetTodaySummaryService(
            FIXED_CLOCK, getCalendarEvents, getTodaysTrainingLog, getNutritionTargets, getGoals);

    TodaySummary summary = service.getTodaySummary();

    assertThat(summary.date()).isEqualTo(LocalDate.of(2026, 12, 19));
    assertThat(summary.calendar()).isSameAs(calendarView);
    assertThat(summary.todaysTrainingSets()).isSameAs(trainingSets);
    assertThat(summary.nutritionTargets()).isSameAs(nutritionTargets);
    assertThat(summary.goals()).isSameAs(goals);
  }
}
