package com.projecttheme.yearly.application;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.projecttheme.yearly.domain.YearlyVisionBoard;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;
import org.junit.jupiter.api.Test;

class AddYearlyWinServiceTest {

  private static final Clock CLOCK =
      Clock.fixed(Instant.parse("2026-06-15T00:00:00Z"), ZoneId.of("UTC"));

  @Test
  void addsAWinAndReturnsTheRefreshedBoard() {
    FakeYearlyWinRepository winRepository = new FakeYearlyWinRepository();
    GetYearlyVisionBoardService getYearlyVisionBoard =
        new GetYearlyVisionBoardService(
            new FakeYearlyVisionBoardRepository(),
            winRepository,
            new FakeFocusBucketRepository(),
            new FakeGetGoalsByTargetDateRange(),
            CLOCK);
    AddYearlyWinService service =
        new AddYearlyWinService(winRepository, getYearlyVisionBoard, CLOCK);

    YearlyVisionBoard board = service.addYearlyWin("Paid off the car");

    assertThat(winRepository.findAllForYear(2026)).containsExactly("Paid off the car");
    assertThat(board.wins()).containsExactly("Paid off the car");
  }

  @Test
  void rejectsABlankWin() {
    FakeYearlyWinRepository winRepository = new FakeYearlyWinRepository();
    GetYearlyVisionBoardService getYearlyVisionBoard =
        new GetYearlyVisionBoardService(
            new FakeYearlyVisionBoardRepository(),
            winRepository,
            new FakeFocusBucketRepository(),
            new FakeGetGoalsByTargetDateRange(),
            CLOCK);
    AddYearlyWinService service =
        new AddYearlyWinService(winRepository, getYearlyVisionBoard, CLOCK);

    assertThatThrownBy(() -> service.addYearlyWin("  "))
        .isInstanceOf(IllegalArgumentException.class);
  }
}
