package com.projecttheme.yearly.application;

import com.projecttheme.yearly.application.port.in.GetYearlyVisionBoard;
import com.projecttheme.yearly.application.port.out.FocusBucketRepository;
import com.projecttheme.yearly.application.port.out.YearlyVisionBoardRepository;
import com.projecttheme.yearly.application.port.out.YearlyWinRepository;
import com.projecttheme.yearly.domain.YearlyVisionBoard;
import java.time.Clock;
import java.time.Year;
import org.springframework.stereotype.Service;

@Service
public class GetYearlyVisionBoardService implements GetYearlyVisionBoard {

  private final YearlyVisionBoardRepository boardRepository;
  private final YearlyWinRepository winRepository;
  private final FocusBucketRepository focusBucketRepository;
  private final Clock clock;

  public GetYearlyVisionBoardService(
      YearlyVisionBoardRepository boardRepository,
      YearlyWinRepository winRepository,
      FocusBucketRepository focusBucketRepository,
      Clock clock) {
    this.boardRepository = boardRepository;
    this.winRepository = winRepository;
    this.focusBucketRepository = focusBucketRepository;
    this.clock = clock;
  }

  @Override
  public YearlyVisionBoard getYearlyVisionBoard() {
    int year = Year.now(clock).getValue();
    return new YearlyVisionBoard(
        year,
        boardRepository.getLifeVision(year),
        boardRepository.getYearlyGoals(year),
        boardRepository.getFocusNeeded(year),
        boardRepository.getChangesNeeded(year),
        boardRepository.getReading(year),
        winRepository.findAllForYear(year),
        focusBucketRepository.findAllForYear(year));
  }
}
