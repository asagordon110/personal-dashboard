package com.projecttheme.quarterly.application;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.projecttheme.quarterly.application.GetQuarterlyReviewServiceTest.FakeQuarterlyReviewRepository;
import com.projecttheme.quarterly.application.port.in.GetQuarterlyReview;
import com.projecttheme.quarterly.domain.QuarterlyReview;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;
import java.util.List;
import org.junit.jupiter.api.Test;

class AddQuarterlyWinServiceTest {

  private static final Clock FIXED_CLOCK =
      Clock.fixed(Instant.parse("2026-12-20T12:00:00Z"), ZoneId.of("America/Chicago"));

  @Test
  void appendsAWinForTheCurrentQuarterAndReturnsTheUpdatedReview() {
    FakeQuarterlyReviewRepository repository = new FakeQuarterlyReviewRepository();
    FakeGetQuarterlyReview getQuarterlyReview = new FakeGetQuarterlyReview();
    AddQuarterlyWinService service =
        new AddQuarterlyWinService(repository, getQuarterlyReview, FIXED_CLOCK);

    QuarterlyReview updated = service.addQuarterlyWin("Shipped the dashboard");

    assertThat(repository.wins.get("2026-Q4")).containsExactly("Shipped the dashboard");
    assertThat(updated).isSameAs(getQuarterlyReview.review);
  }

  @Test
  void rejectsABlankWin() {
    FakeQuarterlyReviewRepository repository = new FakeQuarterlyReviewRepository();
    AddQuarterlyWinService service =
        new AddQuarterlyWinService(repository, new FakeGetQuarterlyReview(), FIXED_CLOCK);

    assertThatThrownBy(() -> service.addQuarterlyWin("  "))
        .isInstanceOf(IllegalArgumentException.class);
  }

  private static final class FakeGetQuarterlyReview implements GetQuarterlyReview {
    final QuarterlyReview review =
        new QuarterlyReview(
            2026, 4, List.of(), List.of(), List.of("Shipped the dashboard"), List.of(), List.of());

    @Override
    public QuarterlyReview getQuarterlyReview() {
      return review;
    }
  }
}
