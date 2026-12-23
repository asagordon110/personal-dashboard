package com.projecttheme.yearly.application;

import com.projecttheme.yearly.application.port.in.AddFocusNeededEntry;
import com.projecttheme.yearly.application.port.in.GetYearlyVisionBoard;
import com.projecttheme.yearly.application.port.out.YearlyVisionBoardRepository;
import com.projecttheme.yearly.domain.YearlyNotePanel;
import com.projecttheme.yearly.domain.YearlyVisionBoard;
import java.time.Clock;
import java.time.Year;
import org.springframework.stereotype.Service;

@Service
public class AddFocusNeededEntryService implements AddFocusNeededEntry {

  private final YearlyVisionBoardRepository boardRepository;
  private final GetYearlyVisionBoard getYearlyVisionBoard;
  private final Clock clock;

  public AddFocusNeededEntryService(
      YearlyVisionBoardRepository boardRepository,
      GetYearlyVisionBoard getYearlyVisionBoard,
      Clock clock) {
    this.boardRepository = boardRepository;
    this.getYearlyVisionBoard = getYearlyVisionBoard;
    this.clock = clock;
  }

  @Override
  public YearlyVisionBoard addFocusNeededEntry(String text) {
    boardRepository.addNoteEntry(Year.now(clock).getValue(), YearlyNotePanel.FOCUS_NEEDED, text);
    return getYearlyVisionBoard.getYearlyVisionBoard();
  }
}
