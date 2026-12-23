package com.projecttheme.yearly.application;

import com.projecttheme.yearly.application.port.in.AddYearlyGoalEntry;
import com.projecttheme.yearly.application.port.in.GetYearlyVisionBoard;
import com.projecttheme.yearly.application.port.out.YearlyVisionBoardRepository;
import com.projecttheme.yearly.domain.YearlyNotePanel;
import com.projecttheme.yearly.domain.YearlyVisionBoard;
import java.time.Clock;
import java.time.Year;
import org.springframework.stereotype.Service;

@Service
public class AddYearlyGoalEntryService implements AddYearlyGoalEntry {

  private final YearlyVisionBoardRepository boardRepository;
  private final GetYearlyVisionBoard getYearlyVisionBoard;
  private final Clock clock;

  public AddYearlyGoalEntryService(
      YearlyVisionBoardRepository boardRepository,
      GetYearlyVisionBoard getYearlyVisionBoard,
      Clock clock) {
    this.boardRepository = boardRepository;
    this.getYearlyVisionBoard = getYearlyVisionBoard;
    this.clock = clock;
  }

  @Override
  public YearlyVisionBoard addYearlyGoalEntry(String text) {
    boardRepository.addNoteEntry(Year.now(clock).getValue(), YearlyNotePanel.YEARLY_GOALS, text);
    return getYearlyVisionBoard.getYearlyVisionBoard();
  }
}
