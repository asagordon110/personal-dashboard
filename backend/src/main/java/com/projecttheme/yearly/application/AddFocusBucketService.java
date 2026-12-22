package com.projecttheme.yearly.application;

import com.projecttheme.yearly.application.port.in.AddFocusBucket;
import com.projecttheme.yearly.application.port.in.GetYearlyVisionBoard;
import com.projecttheme.yearly.application.port.out.FocusBucketRepository;
import com.projecttheme.yearly.domain.FocusBucket;
import com.projecttheme.yearly.domain.YearlyVisionBoard;
import java.time.Clock;
import java.time.LocalDate;
import java.time.Year;
import org.springframework.stereotype.Service;

@Service
public class AddFocusBucketService implements AddFocusBucket {

  private final FocusBucketRepository focusBucketRepository;
  private final GetYearlyVisionBoard getYearlyVisionBoard;
  private final Clock clock;

  public AddFocusBucketService(
      FocusBucketRepository focusBucketRepository,
      GetYearlyVisionBoard getYearlyVisionBoard,
      Clock clock) {
    this.focusBucketRepository = focusBucketRepository;
    this.getYearlyVisionBoard = getYearlyVisionBoard;
    this.clock = clock;
  }

  @Override
  public YearlyVisionBoard addFocusBucket(String title, String information) {
    if (title == null || title.isBlank()) {
      throw new IllegalArgumentException("title must not be blank");
    }
    int year = Year.now(clock).getValue();
    focusBucketRepository.add(new FocusBucket(0, year, title, information, LocalDate.now(clock)));
    return getYearlyVisionBoard.getYearlyVisionBoard();
  }
}
