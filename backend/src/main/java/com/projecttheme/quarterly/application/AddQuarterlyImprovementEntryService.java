package com.projecttheme.quarterly.application;

import com.projecttheme.quarterly.application.port.in.AddQuarterlyImprovementEntry;
import com.projecttheme.quarterly.application.port.in.GetQuarterlyReview;
import com.projecttheme.quarterly.application.port.out.QuarterlyReviewRepository;
import com.projecttheme.quarterly.domain.CurrentQuarter;
import com.projecttheme.quarterly.domain.QuarterlyNotePanel;
import com.projecttheme.quarterly.domain.QuarterlyReview;
import java.time.Clock;
import java.time.LocalDate;
import org.springframework.stereotype.Service;

@Service
public class AddQuarterlyImprovementEntryService implements AddQuarterlyImprovementEntry {

  private final QuarterlyReviewRepository quarterlyReviewRepository;
  private final GetQuarterlyReview getQuarterlyReview;
  private final Clock clock;

  public AddQuarterlyImprovementEntryService(
      QuarterlyReviewRepository quarterlyReviewRepository,
      GetQuarterlyReview getQuarterlyReview,
      Clock clock) {
    this.quarterlyReviewRepository = quarterlyReviewRepository;
    this.getQuarterlyReview = getQuarterlyReview;
    this.clock = clock;
  }

  @Override
  public QuarterlyReview addQuarterlyImprovementEntry(String text) {
    LocalDate today = LocalDate.now(clock);
    int year = CurrentQuarter.yearOf(today);
    int quarter = CurrentQuarter.quarterOf(today);
    quarterlyReviewRepository.addNoteEntry(year, quarter, QuarterlyNotePanel.IMPROVEMENT, text);
    return getQuarterlyReview.getQuarterlyReview();
  }
}
