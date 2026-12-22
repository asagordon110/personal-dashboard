package com.projecttheme.yearly.application;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.yearly.domain.YearlyVisionBoard;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;
import org.junit.jupiter.api.Test;

class UpdateYearlyGoalsServiceTest {

  private static final Clock CLOCK =
      Clock.fixed(Instant.parse("2026-06-15T00:00:00Z"), ZoneId.of("UTC"));

  @Test
  void savesTheTextAndReturnsTheRefreshedBoard() {
    FakeYearlyVisionBoardRepository boardRepository = new FakeYearlyVisionBoardRepository();
    GetYearlyVisionBoardService getYearlyVisionBoard =
        new GetYearlyVisionBoardService(
            boardRepository, new FakeYearlyWinRepository(), new FakeFocusBucketRepository(), CLOCK);
    UpdateYearlyGoalsService service =
        new UpdateYearlyGoalsService(boardRepository, getYearlyVisionBoard, CLOCK);

    YearlyVisionBoard board = service.updateYearlyGoals("Run a marathon");

    assertThat(boardRepository.getYearlyGoals(2026)).isEqualTo("Run a marathon");
    assertThat(board.yearlyGoals()).isEqualTo("Run a marathon");
  }
}
