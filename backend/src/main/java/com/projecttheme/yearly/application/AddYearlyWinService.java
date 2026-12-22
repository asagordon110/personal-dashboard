package com.projecttheme.yearly.application;

import com.projecttheme.yearly.application.port.in.AddYearlyWin;
import com.projecttheme.yearly.application.port.in.GetYearlyVisionBoard;
import com.projecttheme.yearly.application.port.out.YearlyWinRepository;
import com.projecttheme.yearly.domain.YearlyVisionBoard;
import java.time.Clock;
import java.time.Year;
import org.springframework.stereotype.Service;

@Service
public class AddYearlyWinService implements AddYearlyWin {

  private final YearlyWinRepository winRepository;
  private final GetYearlyVisionBoard getYearlyVisionBoard;
  private final Clock clock;

  public AddYearlyWinService(
      YearlyWinRepository winRepository, GetYearlyVisionBoard getYearlyVisionBoard, Clock clock) {
    this.winRepository = winRepository;
    this.getYearlyVisionBoard = getYearlyVisionBoard;
    this.clock = clock;
  }

  @Override
  public YearlyVisionBoard addYearlyWin(String text) {
    if (text == null || text.isBlank()) {
      throw new IllegalArgumentException("text must not be blank");
    }
    winRepository.add(Year.now(clock).getValue(), text);
    return getYearlyVisionBoard.getYearlyVisionBoard();
  }
}
