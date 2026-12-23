package com.projecttheme.quarterly.application;

import com.projecttheme.goals.application.port.in.GetGoalsByTargetDateRange;
import com.projecttheme.quarterly.application.port.in.GetQuarterlyReview;
import com.projecttheme.quarterly.application.port.out.QuarterlyReviewRepository;
import com.projecttheme.quarterly.domain.CurrentQuarter;
import com.projecttheme.quarterly.domain.QuarterlyNotePanel;
import com.projecttheme.quarterly.domain.QuarterlyReview;
import com.projecttheme.training.application.port.in.GetTrainingDaysInRange;
import java.time.Clock;
import java.time.LocalDate;
import org.springframework.stereotype.Service;

@Service
public class GetQuarterlyReviewService implements GetQuarterlyReview {

  private final QuarterlyReviewRepository quarterlyReviewRepository;
  private final GetTrainingDaysInRange getTrainingDaysInRange;
  private final GetGoalsByTargetDateRange getGoalsByTargetDateRange;
  private final Clock clock;

  public GetQuarterlyReviewService(
      QuarterlyReviewRepository quarterlyReviewRepository,
      GetTrainingDaysInRange getTrainingDaysInRange,
      GetGoalsByTargetDateRange getGoalsByTargetDateRange,
      Clock clock) {
    this.quarterlyReviewRepository = quarterlyReviewRepository;
    this.getTrainingDaysInRange = getTrainingDaysInRange;
    this.getGoalsByTargetDateRange = getGoalsByTargetDateRange;
    this.clock = clock;
  }

  @Override
  public QuarterlyReview getQuarterlyReview() {
    LocalDate today = LocalDate.now(clock);
    int year = CurrentQuarter.yearOf(today);
    int quarter = CurrentQuarter.quarterOf(today);
    LocalDate quarterStart = CurrentQuarter.startOf(year, quarter);
    LocalDate quarterEnd = CurrentQuarter.endOf(year, quarter);

    return new QuarterlyReview(
        year,
        quarter,
        quarterlyReviewRepository.findNoteEntries(year, quarter, QuarterlyNotePanel.READING),
        quarterlyReviewRepository.findNoteEntries(year, quarter, QuarterlyNotePanel.IMPROVEMENT),
        quarterlyReviewRepository.findWins(year, quarter),
        getGoalsByTargetDateRange.getGoalsByTargetDateRange(quarterStart, quarterEnd),
        QuarterlyTrainingChart.bucketByWeek(
            quarterStart,
            quarterEnd,
            getTrainingDaysInRange.getTrainingDaysInRange(quarterStart, quarterEnd)));
  }
}
