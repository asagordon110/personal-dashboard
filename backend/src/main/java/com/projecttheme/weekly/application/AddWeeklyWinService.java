package com.projecttheme.weekly.application;

import com.projecttheme.weekly.application.port.in.AddWeeklyWin;
import com.projecttheme.weekly.application.port.in.GetWeeklyReview;
import com.projecttheme.weekly.application.port.out.WeeklyReviewRepository;
import com.projecttheme.weekly.domain.WeeklyReviewSummary;
import java.time.Clock;
import org.springframework.stereotype.Service;

@Service
public class AddWeeklyWinService implements AddWeeklyWin {

  private final WeeklyReviewRepository weeklyReviewRepository;
  private final GetWeeklyReview getWeeklyReview;
  private final Clock clock;

  public AddWeeklyWinService(
      WeeklyReviewRepository weeklyReviewRepository, GetWeeklyReview getWeeklyReview, Clock clock) {
    this.weeklyReviewRepository = weeklyReviewRepository;
    this.getWeeklyReview = getWeeklyReview;
    this.clock = clock;
  }

  @Override
  public WeeklyReviewSummary addWeeklyWin(String text) {
    weeklyReviewRepository.addWin(CurrentWeek.mondayOf(clock), text);
    return getWeeklyReview.getWeeklyReview();
  }
}
