package com.projecttheme.yearly.application;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.projecttheme.yearly.domain.FocusBucket;
import com.projecttheme.yearly.domain.YearlyVisionBoard;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;
import org.junit.jupiter.api.Test;

class AddFocusBucketServiceTest {

  private static final Clock CLOCK =
      Clock.fixed(Instant.parse("2026-06-15T00:00:00Z"), ZoneId.of("UTC"));

  @Test
  void addsAFocusBucketAndReturnsTheRefreshedBoard() {
    FakeFocusBucketRepository focusBucketRepository = new FakeFocusBucketRepository();
    GetYearlyVisionBoardService getYearlyVisionBoard =
        new GetYearlyVisionBoardService(
            new FakeYearlyVisionBoardRepository(),
            new FakeYearlyWinRepository(),
            focusBucketRepository,
            new FakeGetGoalsByTargetDateRange(),
            CLOCK);
    AddFocusBucketService service =
        new AddFocusBucketService(focusBucketRepository, getYearlyVisionBoard, CLOCK);

    YearlyVisionBoard board = service.addFocusBucket("Health", "Lift three times a week");

    assertThat(board.focusBuckets()).extracting(FocusBucket::title).containsExactly("Health");
    assertThat(board.focusBuckets().get(0).information()).isEqualTo("Lift three times a week");
    assertThat(board.focusBuckets().get(0).createdDate().getYear()).isEqualTo(2026);
  }

  @Test
  void rejectsABlankTitle() {
    FakeFocusBucketRepository focusBucketRepository = new FakeFocusBucketRepository();
    GetYearlyVisionBoardService getYearlyVisionBoard =
        new GetYearlyVisionBoardService(
            new FakeYearlyVisionBoardRepository(),
            new FakeYearlyWinRepository(),
            focusBucketRepository,
            new FakeGetGoalsByTargetDateRange(),
            CLOCK);
    AddFocusBucketService service =
        new AddFocusBucketService(focusBucketRepository, getYearlyVisionBoard, CLOCK);

    assertThatThrownBy(() -> service.addFocusBucket(" ", "info"))
        .isInstanceOf(IllegalArgumentException.class);
  }
}
