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

class AddWeeklyWinServiceTest {

  private static final Clock FIXED_CLOCK =
      Clock.fixed(Instant.parse("2026-12-22T12:00:00Z"), ZoneId.of("America/Chicago"));

  @Test
  void addsAWinForTheCurrentWeekAndReturnsTheUpdatedSummary() {
    FakeWeeklyReviewRepository repository = new FakeWeeklyReviewRepository();
    FakeGetWeeklyReview getWeeklyReview = new FakeGetWeeklyReview();
    AddWeeklyWinService service = new AddWeeklyWinService(repository, getWeeklyReview, FIXED_CLOCK);

    WeeklyReviewSummary result = service.addWeeklyWin("Hit every workout");

    assertThat(repository.savedWeekStart).isEqualTo(LocalDate.of(2026, 12, 21));
    assertThat(repository.savedText).isEqualTo("Hit every workout");
    assertThat(result).isSameAs(getWeeklyReview.summary);
  }

  private static final class FakeWeeklyReviewRepository implements WeeklyReviewRepository {
    LocalDate savedWeekStart;
    String savedText;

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
      throw new UnsupportedOperationException();
    }

    @Override
    public List<String> findWins(LocalDate weekStart) {
      throw new UnsupportedOperationException();
    }

    @Override
    public void addWin(LocalDate weekStart, String text) {
      savedWeekStart = weekStart;
      savedText = text;
    }
  }

  private static final class FakeGetWeeklyReview implements GetWeeklyReview {
    final WeeklyReviewSummary summary =
        new WeeklyReviewSummary(
            LocalDate.of(2026, 12, 21), "", "", List.of("Hit every workout"), List.of());

    @Override
    public WeeklyReviewSummary getWeeklyReview() {
      return summary;
    }
  }
}
