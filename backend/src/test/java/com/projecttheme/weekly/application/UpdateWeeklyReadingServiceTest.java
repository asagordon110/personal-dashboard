package com.projecttheme.weekly.application;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.weekly.application.port.in.GetWeeklyReview;
import com.projecttheme.weekly.application.port.out.WeeklyReviewRepository;
import com.projecttheme.weekly.domain.WeeklyReviewSummary;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class UpdateWeeklyReadingServiceTest {

  private static final Clock FIXED_CLOCK =
      Clock.fixed(Instant.parse("2026-12-22T12:00:00Z"), ZoneId.of("America/Chicago"));

  @Test
  void savesTheReadingNotesForTheCurrentWeekAndReturnsTheUpdatedSummary() {
    FakeWeeklyReviewRepository repository = new FakeWeeklyReviewRepository();
    FakeGetWeeklyReview getWeeklyReview = new FakeGetWeeklyReview();
    UpdateWeeklyReadingService service =
        new UpdateWeeklyReadingService(repository, getWeeklyReview, FIXED_CLOCK);

    WeeklyReviewSummary result = service.updateWeeklyReading("Atomic Habits, ch. 3");

    assertThat(repository.savedWeekStart).isEqualTo(LocalDate.of(2026, 12, 21));
    assertThat(repository.savedReading).isEqualTo("Atomic Habits, ch. 3");
    assertThat(result).isSameAs(getWeeklyReview.summary);
  }

  private static final class FakeWeeklyReviewRepository implements WeeklyReviewRepository {
    LocalDate savedWeekStart;
    String savedReading;

    @Override
    public Optional<String> findMainFocus(LocalDate weekStart) {
      throw new UnsupportedOperationException();
    }

    @Override
    public void saveMainFocus(LocalDate weekStart, String mainFocus) {
      throw new UnsupportedOperationException();
    }

    @Override
    public Optional<String> findReading(LocalDate weekStart) {
      throw new UnsupportedOperationException();
    }

    @Override
    public void saveReading(LocalDate weekStart, String reading) {
      savedWeekStart = weekStart;
      savedReading = reading;
    }

    @Override
    public List<String> findWins(LocalDate weekStart) {
      throw new UnsupportedOperationException();
    }

    @Override
    public void addWin(LocalDate weekStart, String text) {
      throw new UnsupportedOperationException();
    }
  }

  private static final class FakeGetWeeklyReview implements GetWeeklyReview {
    final WeeklyReviewSummary summary =
        new WeeklyReviewSummary(
            LocalDate.of(2026, 12, 21), "", "Atomic Habits, ch. 3", List.of(), List.of());

    @Override
    public WeeklyReviewSummary getWeeklyReview() {
      return summary;
    }
  }
}
