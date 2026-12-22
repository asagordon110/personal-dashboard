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

class UpdateWeeklyMainFocusServiceTest {

  private static final Clock FIXED_CLOCK =
      Clock.fixed(Instant.parse("2026-12-22T12:00:00Z"), ZoneId.of("America/Chicago"));

  @Test
  void savesTheMainFocusForTheCurrentWeekAndReturnsTheUpdatedSummary() {
    FakeWeeklyReviewRepository repository = new FakeWeeklyReviewRepository();
    FakeGetWeeklyReview getWeeklyReview = new FakeGetWeeklyReview();
    UpdateWeeklyMainFocusService service =
        new UpdateWeeklyMainFocusService(repository, getWeeklyReview, FIXED_CLOCK);

    WeeklyReviewSummary result = service.updateWeeklyMainFocus("Ship the weekly review");

    assertThat(repository.savedWeekStart).isEqualTo(LocalDate.of(2026, 12, 21));
    assertThat(repository.savedMainFocus).isEqualTo("Ship the weekly review");
    assertThat(result).isSameAs(getWeeklyReview.summary);
  }

  private static final class FakeWeeklyReviewRepository implements WeeklyReviewRepository {
    LocalDate savedWeekStart;
    String savedMainFocus;

    @Override
    public Optional<String> findMainFocus(LocalDate weekStart) {
      throw new UnsupportedOperationException();
    }

    @Override
    public void saveMainFocus(LocalDate weekStart, String mainFocus) {
      savedWeekStart = weekStart;
      savedMainFocus = mainFocus;
    }

    @Override
    public Optional<String> findReading(LocalDate weekStart) {
      throw new UnsupportedOperationException();
    }

    @Override
    public void saveReading(LocalDate weekStart, String reading) {
      throw new UnsupportedOperationException();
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
            LocalDate.of(2026, 12, 21), "Ship the weekly review", "", List.of(), List.of());

    @Override
    public WeeklyReviewSummary getWeeklyReview() {
      return summary;
    }
  }
}
