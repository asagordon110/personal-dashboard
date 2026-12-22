package com.projecttheme.quarterly.application;

import com.projecttheme.quarterly.application.port.in.GetQuarterlyReview;
import com.projecttheme.quarterly.application.port.out.QuarterlyReviewRepository;
import com.projecttheme.quarterly.domain.CurrentQuarter;
import com.projecttheme.quarterly.domain.QuarterlyReview;
import java.time.Clock;
import java.time.LocalDate;
import org.springframework.stereotype.Service;

@Service
public class GetQuarterlyReviewService implements GetQuarterlyReview {

  private final QuarterlyReviewRepository quarterlyReviewRepository;
  private final Clock clock;

  public GetQuarterlyReviewService(
      QuarterlyReviewRepository quarterlyReviewRepository, Clock clock) {
    this.quarterlyReviewRepository = quarterlyReviewRepository;
    this.clock = clock;
  }

  @Override
  public QuarterlyReview getQuarterlyReview() {
    LocalDate today = LocalDate.now(clock);
    int year = CurrentQuarter.yearOf(today);
    int quarter = CurrentQuarter.quarterOf(today);
    String reading = quarterlyReviewRepository.findReading(year, quarter).orElse("");
    return new QuarterlyReview(
        year, quarter, reading, quarterlyReviewRepository.findWins(year, quarter));
  }
}
