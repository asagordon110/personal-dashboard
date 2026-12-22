package com.projecttheme.yearly.application;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.yearly.domain.YearlyVisionBoard;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;
import org.junit.jupiter.api.Test;

class GetYearlyVisionBoardServiceTest {

  private static final Clock CLOCK =
      Clock.fixed(Instant.parse("2026-06-15T00:00:00Z"), ZoneId.of("UTC"));

  @Test
  void returnsEmptyDefaultsWhenNothingHasBeenSavedForTheCurrentYear() {
    GetYearlyVisionBoardService service =
        new GetYearlyVisionBoardService(
            new FakeYearlyVisionBoardRepository(),
            new FakeYearlyWinRepository(),
            new FakeFocusBucketRepository(),
            CLOCK);

    YearlyVisionBoard board = service.getYearlyVisionBoard();

    assertThat(board.year()).isEqualTo(2026);
    assertThat(board.lifeVision()).isEmpty();
    assertThat(board.wins()).isEmpty();
    assertThat(board.focusBuckets()).isEmpty();
  }

  @Test
  void composesSavedPanelsWinsAndFocusBucketsForTheCurrentYear() {
    FakeYearlyVisionBoardRepository boardRepository = new FakeYearlyVisionBoardRepository();
    boardRepository.setLifeVision(2026, "Build something lasting");
    FakeYearlyWinRepository winRepository = new FakeYearlyWinRepository();
    winRepository.add(2026, "Shipped the dashboard");
    FakeFocusBucketRepository focusBucketRepository = new FakeFocusBucketRepository();

    GetYearlyVisionBoardService service =
        new GetYearlyVisionBoardService(
            boardRepository, winRepository, focusBucketRepository, CLOCK);

    YearlyVisionBoard board = service.getYearlyVisionBoard();

    assertThat(board.lifeVision()).isEqualTo("Build something lasting");
    assertThat(board.wins()).containsExactly("Shipped the dashboard");
  }
}
