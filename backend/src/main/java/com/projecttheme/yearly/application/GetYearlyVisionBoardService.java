package com.projecttheme.yearly.application;

import com.projecttheme.goals.application.port.in.GetGoalsByTargetDateRange;
import com.projecttheme.yearly.application.port.in.GetYearlyVisionBoard;
import com.projecttheme.yearly.application.port.out.FocusBucketRepository;
import com.projecttheme.yearly.application.port.out.YearlyVisionBoardRepository;
import com.projecttheme.yearly.application.port.out.YearlyWinRepository;
import com.projecttheme.yearly.domain.YearlyNotePanel;
import com.projecttheme.yearly.domain.YearlyVisionBoard;
import java.time.Clock;
import java.time.LocalDate;
import java.time.Year;
import org.springframework.stereotype.Service;

@Service
public class GetYearlyVisionBoardService implements GetYearlyVisionBoard {

  private final YearlyVisionBoardRepository boardRepository;
  private final YearlyWinRepository winRepository;
  private final FocusBucketRepository focusBucketRepository;
  private final GetGoalsByTargetDateRange getGoalsByTargetDateRange;
  private final Clock clock;

  public GetYearlyVisionBoardService(
      YearlyVisionBoardRepository boardRepository,
      YearlyWinRepository winRepository,
      FocusBucketRepository focusBucketRepository,
      GetGoalsByTargetDateRange getGoalsByTargetDateRange,
      Clock clock) {
    this.boardRepository = boardRepository;
    this.winRepository = winRepository;
    this.focusBucketRepository = focusBucketRepository;
    this.getGoalsByTargetDateRange = getGoalsByTargetDateRange;
    this.clock = clock;
  }

  @Override
  public YearlyVisionBoard getYearlyVisionBoard() {
    int year = Year.now(clock).getValue();
    return new YearlyVisionBoard(
        year,
        boardRepository.findNoteEntries(year, YearlyNotePanel.LIFE_VISION),
        boardRepository.findNoteEntries(year, YearlyNotePanel.YEARLY_GOALS),
        boardRepository.findNoteEntries(year, YearlyNotePanel.FOCUS_NEEDED),
        boardRepository.findNoteEntries(year, YearlyNotePanel.CHANGES_NEEDED),
        boardRepository.findNoteEntries(year, YearlyNotePanel.READING),
        winRepository.findAllForYear(year),
        focusBucketRepository.findAllForYear(year),
        getGoalsByTargetDateRange.getGoalsByTargetDateRange(
            LocalDate.of(year, 1, 1), LocalDate.of(year, 12, 31)));
  }
}
