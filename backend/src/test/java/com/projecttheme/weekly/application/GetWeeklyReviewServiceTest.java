package com.projecttheme.weekly.application;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.training.application.port.in.GetTrainingDaysInRange;
import com.projecttheme.weekly.application.port.out.WeeklyReviewRepository;
import com.projecttheme.weekly.domain.WeeklyReviewSummary;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class GetWeeklyReviewServiceTest {

  private static final Clock FIXED_CLOCK =
      Clock.fixed(Instant.parse("2026-12-22T12:00:00Z"), ZoneId.of("America/Chicago"));

  @Test
  void composesTheCurrentWeeksFocusReadingWinsAndDerivedGymDays() {
    FakeWeeklyReviewRepository repository = new FakeWeeklyReviewRepository();
    repository.mainFocus = Optional.of("Ship the weekly review");
    repository.reading = Optional.of("Atomic Habits, ch. 3");
    repository.wins = List.of("Hit every workout");
    FakeGetTrainingDaysInRange trainingDays = new FakeGetTrainingDaysInRange();
    trainingDays.days = List.of(LocalDate.of(2026, 12, 21), LocalDate.of(2026, 12, 23));
    GetWeeklyReviewService service =
        new GetWeeklyReviewService(repository, trainingDays, FIXED_CLOCK);

    WeeklyReviewSummary summary = service.getWeeklyReview();

    assertThat(summary.weekStart()).isEqualTo(LocalDate.of(2026, 12, 21));
    assertThat(summary.mainFocus()).isEqualTo("Ship the weekly review");
    assertThat(summary.reading()).isEqualTo("Atomic Habits, ch. 3");
    assertThat(summary.wins()).containsExactly("Hit every workout");
    assertThat(summary.gymDays())
        .containsExactly(LocalDate.of(2026, 12, 21), LocalDate.of(2026, 12, 23));
    assertThat(trainingDays.requestedStart).isEqualTo(LocalDate.of(2026, 12, 21));
    assertThat(trainingDays.requestedEnd).isEqualTo(LocalDate.of(2026, 12, 27));
  }

  @Test
  void defaultsToEmptyTextAndListsWhenNothingSavedYet() {
    FakeWeeklyReviewRepository repository = new FakeWeeklyReviewRepository();
    FakeGetTrainingDaysInRange trainingDays = new FakeGetTrainingDaysInRange();
    GetWeeklyReviewService service =
        new GetWeeklyReviewService(repository, trainingDays, FIXED_CLOCK);

    WeeklyReviewSummary summary = service.getWeeklyReview();

    assertThat(summary.mainFocus()).isEmpty();
    assertThat(summary.reading()).isEmpty();
    assertThat(summary.wins()).isEmpty();
    assertThat(summary.gymDays()).isEmpty();
  }

  private static final class FakeWeeklyReviewRepository implements WeeklyReviewRepository {
    Optional<String> mainFocus = Optional.empty();
    Optional<String> reading = Optional.empty();
    List<String> wins = List.of();

    @Override
    public Optional<String> findMainFocus(LocalDate weekStart) {
      return mainFocus;
    }

    @Override
    public void saveMainFocus(LocalDate weekStart, String mainFocus) {
      throw new UnsupportedOperationException();
    }

    @Override
    public Optional<String> findReading(LocalDate weekStart) {
      return reading;
    }

    @Override
    public void saveReading(LocalDate weekStart, String reading) {
      throw new UnsupportedOperationException();
    }

    @Override
    public List<String> findWins(LocalDate weekStart) {
      return wins;
    }

    @Override
    public void addWin(LocalDate weekStart, String text) {
      throw new UnsupportedOperationException();
    }
  }

  private static final class FakeGetTrainingDaysInRange implements GetTrainingDaysInRange {
    List<LocalDate> days = List.of();
    LocalDate requestedStart;
    LocalDate requestedEnd;

    @Override
    public List<LocalDate> getTrainingDaysInRange(LocalDate start, LocalDate end) {
      requestedStart = start;
      requestedEnd = end;
      return days;
    }
  }
}
