package com.projecttheme.yearly.application;

import com.projecttheme.yearly.application.port.in.GetYearlyVisionBoard;
import com.projecttheme.yearly.application.port.in.UpdateFocusNeeded;
import com.projecttheme.yearly.application.port.out.YearlyVisionBoardRepository;
import com.projecttheme.yearly.domain.YearlyVisionBoard;
import java.time.Clock;
import java.time.Year;
import org.springframework.stereotype.Service;

@Service
public class UpdateFocusNeededService implements UpdateFocusNeeded {

  private final YearlyVisionBoardRepository boardRepository;
  private final GetYearlyVisionBoard getYearlyVisionBoard;
  private final Clock clock;

  public UpdateFocusNeededService(
      YearlyVisionBoardRepository boardRepository,
      GetYearlyVisionBoard getYearlyVisionBoard,
      Clock clock) {
    this.boardRepository = boardRepository;
    this.getYearlyVisionBoard = getYearlyVisionBoard;
    this.clock = clock;
  }

  @Override
  public YearlyVisionBoard updateFocusNeeded(String text) {
    if (text == null) {
      throw new IllegalArgumentException("text must not be null");
    }
    boardRepository.setFocusNeeded(Year.now(clock).getValue(), text);
    return getYearlyVisionBoard.getYearlyVisionBoard();
  }
}
