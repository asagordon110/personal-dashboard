package com.projecttheme.quarterly.application;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.quarterly.application.GetQuarterlyReviewServiceTest.FakeQuarterlyReviewRepository;
import com.projecttheme.quarterly.application.port.in.GetQuarterlyReview;
import com.projecttheme.quarterly.domain.QuarterlyNotePanel;
import com.projecttheme.quarterly.domain.QuarterlyReview;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;
import java.util.List;
import org.junit.jupiter.api.Test;

class AddQuarterlyImprovementEntryServiceTest {

  private static final Clock FIXED_CLOCK =
      Clock.fixed(Instant.parse("2026-12-20T12:00:00Z"), ZoneId.of("America/Chicago"));

  @Test
  void appendsAnImprovementEntryForTheCurrentQuarterAndReturnsTheUpdatedReview() {
    FakeQuarterlyReviewRepository repository = new FakeQuarterlyReviewRepository();
    FakeGetQuarterlyReview getQuarterlyReview = new FakeGetQuarterlyReview();
    AddQuarterlyImprovementEntryService service =
        new AddQuarterlyImprovementEntryService(repository, getQuarterlyReview, FIXED_CLOCK);

    QuarterlyReview updated = service.addQuarterlyImprovementEntry("Sleep earlier");

    assertThat(repository.entries.get(QuarterlyNotePanel.IMPROVEMENT))
        .containsExactly("Sleep earlier");
    assertThat(updated).isSameAs(getQuarterlyReview.review);
  }

  private static final class FakeGetQuarterlyReview implements GetQuarterlyReview {
    final QuarterlyReview review =
        new QuarterlyReview(
            2026, 4, List.of(), List.of("Sleep earlier"), List.of(), List.of(), List.of());

    @Override
    public QuarterlyReview getQuarterlyReview() {
      return review;
    }
  }
}
