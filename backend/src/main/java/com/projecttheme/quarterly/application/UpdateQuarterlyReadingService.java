package com.projecttheme.quarterly.application;

import com.projecttheme.quarterly.application.port.in.UpdateQuarterlyReading;
import com.projecttheme.quarterly.application.port.out.QuarterlyReviewRepository;
import com.projecttheme.quarterly.domain.CurrentQuarter;
import com.projecttheme.quarterly.domain.QuarterlyReview;
import java.time.Clock;
import java.time.LocalDate;
import org.springframework.stereotype.Service;

@Service
public class UpdateQuarterlyReadingService implements UpdateQuarterlyReading {

  private final QuarterlyReviewRepository quarterlyReviewRepository;
  private final Clock clock;

  public UpdateQuarterlyReadingService(
      QuarterlyReviewRepository quarterlyReviewRepository, Clock clock) {
    this.quarterlyReviewRepository = quarterlyReviewRepository;
    this.clock = clock;
  }

  @Override
  public QuarterlyReview updateQuarterlyReading(String text) {
    LocalDate today = LocalDate.now(clock);
    int year = CurrentQuarter.yearOf(today);
    int quarter = CurrentQuarter.quarterOf(today);
    quarterlyReviewRepository.saveReading(year, quarter, text);
    return new QuarterlyReview(
        year, quarter, text, quarterlyReviewRepository.findWins(year, quarter));
  }
}
