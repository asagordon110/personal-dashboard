package com.projecttheme.weekly.application;

import com.projecttheme.weekly.application.port.in.AddWeeklyTodoEntry;
import com.projecttheme.weekly.application.port.in.GetWeeklyReview;
import com.projecttheme.weekly.application.port.out.WeeklyReviewRepository;
import com.projecttheme.weekly.domain.WeeklyNotePanel;
import com.projecttheme.weekly.domain.WeeklyReviewSummary;
import java.time.Clock;
import org.springframework.stereotype.Service;

@Service
public class AddWeeklyTodoEntryService implements AddWeeklyTodoEntry {

  private final WeeklyReviewRepository weeklyReviewRepository;
  private final GetWeeklyReview getWeeklyReview;
  private final Clock clock;

  public AddWeeklyTodoEntryService(
      WeeklyReviewRepository weeklyReviewRepository, GetWeeklyReview getWeeklyReview, Clock clock) {
    this.weeklyReviewRepository = weeklyReviewRepository;
    this.getWeeklyReview = getWeeklyReview;
    this.clock = clock;
  }

  @Override
  public WeeklyReviewSummary addWeeklyTodoEntry(String text) {
    weeklyReviewRepository.addNoteEntry(CurrentWeek.mondayOf(clock), WeeklyNotePanel.TODO, text);
    return getWeeklyReview.getWeeklyReview();
  }
}
