package com.projecttheme.yearly.application;

import com.projecttheme.yearly.application.port.in.AddChangesNeededEntry;
import com.projecttheme.yearly.application.port.in.GetYearlyVisionBoard;
import com.projecttheme.yearly.application.port.out.YearlyVisionBoardRepository;
import com.projecttheme.yearly.domain.YearlyNotePanel;
import com.projecttheme.yearly.domain.YearlyVisionBoard;
import java.time.Clock;
import java.time.Year;
import org.springframework.stereotype.Service;

@Service
public class AddChangesNeededEntryService implements AddChangesNeededEntry {

  private final YearlyVisionBoardRepository boardRepository;
  private final GetYearlyVisionBoard getYearlyVisionBoard;
  private final Clock clock;

  public AddChangesNeededEntryService(
      YearlyVisionBoardRepository boardRepository,
      GetYearlyVisionBoard getYearlyVisionBoard,
      Clock clock) {
    this.boardRepository = boardRepository;
    this.getYearlyVisionBoard = getYearlyVisionBoard;
    this.clock = clock;
  }

  @Override
  public YearlyVisionBoard addChangesNeededEntry(String text) {
    boardRepository.addNoteEntry(Year.now(clock).getValue(), YearlyNotePanel.CHANGES_NEEDED, text);
    return getYearlyVisionBoard.getYearlyVisionBoard();
  }
}
