package com.projecttheme.yearly.application;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.goals.domain.Goal;
import com.projecttheme.yearly.domain.YearlyNotePanel;
import com.projecttheme.yearly.domain.YearlyVisionBoard;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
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
            new FakeGetGoalsByTargetDateRange(),
            CLOCK);

    YearlyVisionBoard board = service.getYearlyVisionBoard();

    assertThat(board.year()).isEqualTo(2026);
    assertThat(board.lifeVisionEntries()).isEmpty();
    assertThat(board.wins()).isEmpty();
    assertThat(board.focusBuckets()).isEmpty();
    assertThat(board.goals()).isEmpty();
  }

  @Test
  void composesSavedPanelsWinsFocusBucketsAndGoalsForTheCurrentYear() {
    FakeYearlyVisionBoardRepository boardRepository = new FakeYearlyVisionBoardRepository();
    boardRepository.addNoteEntry(2026, YearlyNotePanel.LIFE_VISION, "Build something lasting");
    FakeYearlyWinRepository winRepository = new FakeYearlyWinRepository();
    winRepository.add(2026, "Shipped the dashboard");
    FakeFocusBucketRepository focusBucketRepository = new FakeFocusBucketRepository();
    FakeGetGoalsByTargetDateRange goalsInRange = new FakeGetGoalsByTargetDateRange();
    Goal goal = new Goal(1, "Read 12 books", LocalDate.of(2026, 11, 1), null, 0, false);
    goalsInRange.goals = java.util.List.of(goal);

    GetYearlyVisionBoardService service =
        new GetYearlyVisionBoardService(
            boardRepository, winRepository, focusBucketRepository, goalsInRange, CLOCK);

    YearlyVisionBoard board = service.getYearlyVisionBoard();

    assertThat(board.lifeVisionEntries()).containsExactly("Build something lasting");
    assertThat(board.wins()).containsExactly("Shipped the dashboard");
    assertThat(board.goals()).containsExactly(goal);
    assertThat(goalsInRange.requestedStart).isEqualTo(LocalDate.of(2026, 1, 1));
    assertThat(goalsInRange.requestedEnd).isEqualTo(LocalDate.of(2026, 12, 31));
  }
}
