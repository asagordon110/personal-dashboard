package com.projecttheme.quarterly.application;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.quarterly.domain.WeeklyTrainingCount;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;

class QuarterlyTrainingChartTest {

  @Test
  void bucketsTrainingDaysByTheWeekTheyFallIn() {
    LocalDate quarterStart = LocalDate.of(2026, 10, 1);
    LocalDate quarterEnd = LocalDate.of(2026, 10, 14);
    List<LocalDate> trainingDays =
        List.of(
            LocalDate.of(2026, 10, 1),
            LocalDate.of(2026, 10, 2),
            LocalDate.of(2026, 10, 3),
            LocalDate.of(2026, 10, 12));

    List<WeeklyTrainingCount> counts =
        QuarterlyTrainingChart.bucketByWeek(quarterStart, quarterEnd, trainingDays);

    assertThat(counts)
        .containsExactly(
            new WeeklyTrainingCount(LocalDate.of(2026, 9, 28), 3),
            new WeeklyTrainingCount(LocalDate.of(2026, 10, 5), 0),
            new WeeklyTrainingCount(LocalDate.of(2026, 10, 12), 1));
  }

  @Test
  void returnsZeroCountWeeksWhenNothingWasTrained() {
    List<WeeklyTrainingCount> counts =
        QuarterlyTrainingChart.bucketByWeek(
            LocalDate.of(2026, 10, 1), LocalDate.of(2026, 10, 7), List.of());

    assertThat(counts)
        .containsExactly(
            new WeeklyTrainingCount(LocalDate.of(2026, 9, 28), 0),
            new WeeklyTrainingCount(LocalDate.of(2026, 10, 5), 0));
  }
}
