package com.projecttheme.weekly.application;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.goals.application.port.in.GetGoalsByTargetDateRange;
import com.projecttheme.goals.domain.Goal;
import com.projecttheme.goals.domain.LinkedComponent;
import com.projecttheme.training.application.port.in.GetTrainingDaysInRange;
import com.projecttheme.weekly.application.port.out.WeeklyReviewRepository;
import com.projecttheme.weekly.domain.WeeklyNotePanel;
import com.projecttheme.weekly.domain.WeeklyReviewSummary;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class GetWeeklyReviewServiceTest {

  private static final Clock FIXED_CLOCK =
      Clock.fixed(Instant.parse("2026-12-22T12:00:00Z"), ZoneId.of("America/Chicago"));

  @Test
  void composesTheCurrentWeeksEntriesWinsDerivedGymDaysAndGoals() {
    FakeWeeklyReviewRepository repository = new FakeWeeklyReviewRepository();
    repository.entries.put(WeeklyNotePanel.FOCUS, List.of("Ship the weekly review"));
    repository.entries.put(WeeklyNotePanel.READING, List.of("Atomic Habits, ch. 3"));
    repository.entries.put(WeeklyNotePanel.TODO, List.of("Finish the taxes"));
    repository.wins = List.of("Hit every workout");
    FakeGetTrainingDaysInRange trainingDays = new FakeGetTrainingDaysInRange();
    trainingDays.days = List.of(LocalDate.of(2026, 12, 21), LocalDate.of(2026, 12, 23));
    FakeGetGoalsByTargetDateRange goalsInRange = new FakeGetGoalsByTargetDateRange();
    Goal goal =
        new Goal(1, "Hit the gym", LocalDate.of(2026, 12, 23), LinkedComponent.TRAINING, 0, false);
    goalsInRange.goals = List.of(goal);
    GetWeeklyReviewService service =
        new GetWeeklyReviewService(repository, trainingDays, goalsInRange, FIXED_CLOCK);

    WeeklyReviewSummary summary = service.getWeeklyReview();

    assertThat(summary.weekStart()).isEqualTo(LocalDate.of(2026, 12, 21));
    assertThat(summary.focusEntries()).containsExactly("Ship the weekly review");
    assertThat(summary.readingEntries()).containsExactly("Atomic Habits, ch. 3");
    assertThat(summary.todoEntries()).containsExactly("Finish the taxes");
    assertThat(summary.wins()).containsExactly("Hit every workout");
    assertThat(summary.gymDays())
        .containsExactly(LocalDate.of(2026, 12, 21), LocalDate.of(2026, 12, 23));
    assertThat(summary.goals()).containsExactly(goal);
    assertThat(trainingDays.requestedStart).isEqualTo(LocalDate.of(2026, 12, 21));
    assertThat(trainingDays.requestedEnd).isEqualTo(LocalDate.of(2026, 12, 27));
    assertThat(goalsInRange.requestedStart).isEqualTo(LocalDate.of(2026, 12, 21));
    assertThat(goalsInRange.requestedEnd).isEqualTo(LocalDate.of(2026, 12, 27));
  }

  @Test
  void defaultsToEmptyListsWhenNothingSavedYet() {
    FakeWeeklyReviewRepository repository = new FakeWeeklyReviewRepository();
    FakeGetTrainingDaysInRange trainingDays = new FakeGetTrainingDaysInRange();
    FakeGetGoalsByTargetDateRange goalsInRange = new FakeGetGoalsByTargetDateRange();
    GetWeeklyReviewService service =
        new GetWeeklyReviewService(repository, trainingDays, goalsInRange, FIXED_CLOCK);

    WeeklyReviewSummary summary = service.getWeeklyReview();

    assertThat(summary.focusEntries()).isEmpty();
    assertThat(summary.readingEntries()).isEmpty();
    assertThat(summary.todoEntries()).isEmpty();
    assertThat(summary.wins()).isEmpty();
    assertThat(summary.gymDays()).isEmpty();
    assertThat(summary.goals()).isEmpty();
  }

  private static final class FakeWeeklyReviewRepository implements WeeklyReviewRepository {
    Map<WeeklyNotePanel, List<String>> entries = new EnumMap<>(WeeklyNotePanel.class);
    List<String> wins = List.of();

    @Override
    public List<String> findNoteEntries(LocalDate weekStart, WeeklyNotePanel panel) {
      return entries.getOrDefault(panel, List.of());
    }

    @Override
    public void addNoteEntry(LocalDate weekStart, WeeklyNotePanel panel, String text) {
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

  private static final class FakeGetGoalsByTargetDateRange implements GetGoalsByTargetDateRange {
    List<Goal> goals = List.of();
    LocalDate requestedStart;
    LocalDate requestedEnd;

    @Override
    public List<Goal> getGoalsByTargetDateRange(LocalDate start, LocalDate end) {
      requestedStart = start;
      requestedEnd = end;
      return goals;
    }
  }
}
