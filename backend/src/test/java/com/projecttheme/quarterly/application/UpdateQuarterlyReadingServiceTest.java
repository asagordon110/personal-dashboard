package com.projecttheme.quarterly.application;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.quarterly.application.GetQuarterlyReviewServiceTest.FakeQuarterlyReviewRepository;
import com.projecttheme.quarterly.domain.QuarterlyReview;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;
import org.junit.jupiter.api.Test;

class UpdateQuarterlyReadingServiceTest {

  private static final Clock FIXED_CLOCK =
      Clock.fixed(Instant.parse("2026-12-20T12:00:00Z"), ZoneId.of("America/Chicago"));

  @Test
  void savesTheReadingForTheCurrentQuarterAndReturnsTheUpdatedReview() {
    FakeQuarterlyReviewRepository repository = new FakeQuarterlyReviewRepository();
    UpdateQuarterlyReadingService service =
        new UpdateQuarterlyReadingService(repository, FIXED_CLOCK);

    QuarterlyReview updated = service.updateQuarterlyReading("Reading Atomic Habits");

    assertThat(updated.year()).isEqualTo(2026);
    assertThat(updated.quarter()).isEqualTo(4);
    assertThat(updated.reading()).isEqualTo("Reading Atomic Habits");
    assertThat(repository.reading.get("2026-Q4")).isEqualTo("Reading Atomic Habits");
  }

  @Test
  void allowsClearingTheReadingToBlank() {
    FakeQuarterlyReviewRepository repository = new FakeQuarterlyReviewRepository();
    UpdateQuarterlyReadingService service =
        new UpdateQuarterlyReadingService(repository, FIXED_CLOCK);

    QuarterlyReview updated = service.updateQuarterlyReading("");

    assertThat(updated.reading()).isEmpty();
  }
}
