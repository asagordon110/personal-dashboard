package com.projecttheme.quarterly.application;

import com.projecttheme.quarterly.domain.WeeklyTrainingCount;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

final class QuarterlyTrainingChart {

  private QuarterlyTrainingChart() {}

  static List<WeeklyTrainingCount> bucketByWeek(
      LocalDate quarterStart, LocalDate quarterEnd, List<LocalDate> trainingDays) {
    Map<LocalDate, Long> countsByWeekStart =
        trainingDays.stream()
            .collect(
                Collectors.groupingBy(
                    date -> date.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)),
                    Collectors.counting()));

    List<WeeklyTrainingCount> counts = new ArrayList<>();
    LocalDate weekStart = quarterStart.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
    while (!weekStart.isAfter(quarterEnd)) {
      counts.add(
          new WeeklyTrainingCount(
              weekStart, countsByWeekStart.getOrDefault(weekStart, 0L).intValue()));
      weekStart = weekStart.plusWeeks(1);
    }
    return counts;
  }
}
