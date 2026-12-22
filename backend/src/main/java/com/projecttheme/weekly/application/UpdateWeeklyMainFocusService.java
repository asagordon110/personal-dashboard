package com.projecttheme.weekly.application;

import com.projecttheme.weekly.application.port.in.GetWeeklyReview;
import com.projecttheme.weekly.application.port.in.UpdateWeeklyMainFocus;
import com.projecttheme.weekly.application.port.out.WeeklyReviewRepository;
import com.projecttheme.weekly.domain.WeeklyReviewSummary;
import java.time.Clock;
import org.springframework.stereotype.Service;

@Service
public class UpdateWeeklyMainFocusService implements UpdateWeeklyMainFocus {

  private final WeeklyReviewRepository weeklyReviewRepository;
  private final GetWeeklyReview getWeeklyReview;
  private final Clock clock;

  public UpdateWeeklyMainFocusService(
      WeeklyReviewRepository weeklyReviewRepository, GetWeeklyReview getWeeklyReview, Clock clock) {
    this.weeklyReviewRepository = weeklyReviewRepository;
    this.getWeeklyReview = getWeeklyReview;
    this.clock = clock;
  }

  @Override
  public WeeklyReviewSummary updateWeeklyMainFocus(String mainFocus) {
    weeklyReviewRepository.saveMainFocus(CurrentWeek.mondayOf(clock), mainFocus);
    return getWeeklyReview.getWeeklyReview();
  }
}
