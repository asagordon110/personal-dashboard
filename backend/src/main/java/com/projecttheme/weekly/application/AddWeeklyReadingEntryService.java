package com.projecttheme.weekly.application;

import com.projecttheme.weekly.application.port.in.AddWeeklyReadingEntry;
import com.projecttheme.weekly.application.port.in.GetWeeklyReview;
import com.projecttheme.weekly.application.port.out.WeeklyReviewRepository;
import com.projecttheme.weekly.domain.WeeklyNotePanel;
import com.projecttheme.weekly.domain.WeeklyReviewSummary;
import java.time.Clock;
import org.springframework.stereotype.Service;

@Service
public class AddWeeklyReadingEntryService implements AddWeeklyReadingEntry {

  private final WeeklyReviewRepository weeklyReviewRepository;
  private final GetWeeklyReview getWeeklyReview;
  private final Clock clock;

  public AddWeeklyReadingEntryService(
      WeeklyReviewRepository weeklyReviewRepository, GetWeeklyReview getWeeklyReview, Clock clock) {
    this.weeklyReviewRepository = weeklyReviewRepository;
    this.getWeeklyReview = getWeeklyReview;
    this.clock = clock;
  }

  @Override
  public WeeklyReviewSummary addWeeklyReadingEntry(String text) {
    weeklyReviewRepository.addNoteEntry(CurrentWeek.mondayOf(clock), WeeklyNotePanel.READING, text);
    return getWeeklyReview.getWeeklyReview();
  }
}
