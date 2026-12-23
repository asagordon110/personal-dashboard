package com.projecttheme.quarterly.application;

import com.projecttheme.quarterly.application.port.in.AddQuarterlyWin;
import com.projecttheme.quarterly.application.port.in.GetQuarterlyReview;
import com.projecttheme.quarterly.application.port.out.QuarterlyReviewRepository;
import com.projecttheme.quarterly.domain.CurrentQuarter;
import com.projecttheme.quarterly.domain.QuarterlyReview;
import java.time.Clock;
import java.time.LocalDate;
import org.springframework.stereotype.Service;

@Service
public class AddQuarterlyWinService implements AddQuarterlyWin {

  private final QuarterlyReviewRepository quarterlyReviewRepository;
  private final GetQuarterlyReview getQuarterlyReview;
  private final Clock clock;

  public AddQuarterlyWinService(
      QuarterlyReviewRepository quarterlyReviewRepository,
      GetQuarterlyReview getQuarterlyReview,
      Clock clock) {
    this.quarterlyReviewRepository = quarterlyReviewRepository;
    this.getQuarterlyReview = getQuarterlyReview;
    this.clock = clock;
  }

  @Override
  public QuarterlyReview addQuarterlyWin(String text) {
    if (text == null || text.isBlank()) {
      throw new IllegalArgumentException("text must not be blank");
    }
    LocalDate today = LocalDate.now(clock);
    int year = CurrentQuarter.yearOf(today);
    int quarter = CurrentQuarter.quarterOf(today);
    quarterlyReviewRepository.addWin(year, quarter, text);
    return getQuarterlyReview.getQuarterlyReview();
  }
}
