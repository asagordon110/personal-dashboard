package com.projecttheme.weekly.application;

import com.projecttheme.weekly.application.port.in.GetWeeklyReview;
import com.projecttheme.weekly.application.port.in.UpdateWeeklyReading;
import com.projecttheme.weekly.application.port.out.WeeklyReviewRepository;
import com.projecttheme.weekly.domain.WeeklyReviewSummary;
import java.time.Clock;
import org.springframework.stereotype.Service;

@Service
public class UpdateWeeklyReadingService implements UpdateWeeklyReading {

  private final WeeklyReviewRepository weeklyReviewRepository;
  private final GetWeeklyReview getWeeklyReview;
  private final Clock clock;

  public UpdateWeeklyReadingService(
      WeeklyReviewRepository weeklyReviewRepository, GetWeeklyReview getWeeklyReview, Clock clock) {
    this.weeklyReviewRepository = weeklyReviewRepository;
    this.getWeeklyReview = getWeeklyReview;
    this.clock = clock;
  }

  @Override
  public WeeklyReviewSummary updateWeeklyReading(String reading) {
    weeklyReviewRepository.saveReading(CurrentWeek.mondayOf(clock), reading);
    return getWeeklyReview.getWeeklyReview();
  }
}
