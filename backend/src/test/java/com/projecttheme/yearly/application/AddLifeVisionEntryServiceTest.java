package com.projecttheme.yearly.application;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.yearly.domain.YearlyNotePanel;
import com.projecttheme.yearly.domain.YearlyVisionBoard;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;
import org.junit.jupiter.api.Test;

class AddLifeVisionEntryServiceTest {

  private static final Clock CLOCK =
      Clock.fixed(Instant.parse("2026-06-15T00:00:00Z"), ZoneId.of("UTC"));

  @Test
  void appendsALifeVisionEntryAndReturnsTheRefreshedBoard() {
    FakeYearlyVisionBoardRepository boardRepository = new FakeYearlyVisionBoardRepository();
    GetYearlyVisionBoardService getYearlyVisionBoard =
        new GetYearlyVisionBoardService(
            boardRepository,
            new FakeYearlyWinRepository(),
            new FakeFocusBucketRepository(),
            new FakeGetGoalsByTargetDateRange(),
            CLOCK);
    AddLifeVisionEntryService service =
        new AddLifeVisionEntryService(boardRepository, getYearlyVisionBoard, CLOCK);

    YearlyVisionBoard board = service.addLifeVisionEntry("See the world");

    assertThat(boardRepository.findNoteEntries(2026, YearlyNotePanel.LIFE_VISION))
        .containsExactly("See the world");
    assertThat(board.lifeVisionEntries()).containsExactly("See the world");
  }
}
