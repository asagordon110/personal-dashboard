package com.projecttheme.weekly.application;

import com.projecttheme.weekly.application.port.in.AddWeeklyFocusEntry;
import com.projecttheme.weekly.application.port.in.GetWeeklyReview;
import com.projecttheme.weekly.application.port.out.WeeklyReviewRepository;
import com.projecttheme.weekly.domain.WeeklyNotePanel;
import com.projecttheme.weekly.domain.WeeklyReviewSummary;
import java.time.Clock;
import org.springframework.stereotype.Service;

@Service
public class AddWeeklyFocusEntryService implements AddWeeklyFocusEntry {

  private final WeeklyReviewRepository weeklyReviewRepository;
  private final GetWeeklyReview getWeeklyReview;
  private final Clock clock;

  public AddWeeklyFocusEntryService(
      WeeklyReviewRepository weeklyReviewRepository, GetWeeklyReview getWeeklyReview, Clock clock) {
    this.weeklyReviewRepository = weeklyReviewRepository;
    this.getWeeklyReview = getWeeklyReview;
    this.clock = clock;
  }

  @Override
  public WeeklyReviewSummary addWeeklyFocusEntry(String text) {
    weeklyReviewRepository.addNoteEntry(CurrentWeek.mondayOf(clock), WeeklyNotePanel.FOCUS, text);
    return getWeeklyReview.getWeeklyReview();
  }
}
