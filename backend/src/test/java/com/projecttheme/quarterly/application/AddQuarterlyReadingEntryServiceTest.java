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

class AddQuarterlyReadingEntryServiceTest {

  private static final Clock FIXED_CLOCK =
      Clock.fixed(Instant.parse("2026-12-20T12:00:00Z"), ZoneId.of("America/Chicago"));

  @Test
  void appendsAReadingEntryForTheCurrentQuarterAndReturnsTheUpdatedReview() {
    FakeQuarterlyReviewRepository repository = new FakeQuarterlyReviewRepository();
    FakeGetQuarterlyReview getQuarterlyReview = new FakeGetQuarterlyReview();
    AddQuarterlyReadingEntryService service =
        new AddQuarterlyReadingEntryService(repository, getQuarterlyReview, FIXED_CLOCK);

    QuarterlyReview updated = service.addQuarterlyReadingEntry("Reading Atomic Habits");

    assertThat(repository.entries.get(QuarterlyNotePanel.READING))
        .containsExactly("Reading Atomic Habits");
    assertThat(updated).isSameAs(getQuarterlyReview.review);
  }

  private static final class FakeGetQuarterlyReview implements GetQuarterlyReview {
    final QuarterlyReview review =
        new QuarterlyReview(
            2026, 4, List.of("Reading Atomic Habits"), List.of(), List.of(), List.of(), List.of());

    @Override
    public QuarterlyReview getQuarterlyReview() {
      return review;
    }
  }
}
