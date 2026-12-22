package com.projecttheme.weekly.application;

import com.projecttheme.training.application.port.in.GetTrainingDaysInRange;
import com.projecttheme.weekly.application.port.in.GetWeeklyReview;
import com.projecttheme.weekly.application.port.out.WeeklyReviewRepository;
import com.projecttheme.weekly.domain.WeeklyReviewSummary;
import java.time.Clock;
import java.time.LocalDate;
import org.springframework.stereotype.Service;

@Service
public class GetWeeklyReviewService implements GetWeeklyReview {

  private final WeeklyReviewRepository weeklyReviewRepository;
  private final GetTrainingDaysInRange getTrainingDaysInRange;
  private final Clock clock;

  public GetWeeklyReviewService(
      WeeklyReviewRepository weeklyReviewRepository,
      GetTrainingDaysInRange getTrainingDaysInRange,
      Clock clock) {
    this.weeklyReviewRepository = weeklyReviewRepository;
    this.getTrainingDaysInRange = getTrainingDaysInRange;
    this.clock = clock;
  }

  @Override
  public WeeklyReviewSummary getWeeklyReview() {
    LocalDate weekStart = CurrentWeek.mondayOf(clock);
    LocalDate weekEnd = weekStart.plusDays(6);
    return new WeeklyReviewSummary(
        weekStart,
        weeklyReviewRepository.findMainFocus(weekStart).orElse(""),
        weeklyReviewRepository.findReading(weekStart).orElse(""),
        weeklyReviewRepository.findWins(weekStart),
        getTrainingDaysInRange.getTrainingDaysInRange(weekStart, weekEnd));
  }
}
