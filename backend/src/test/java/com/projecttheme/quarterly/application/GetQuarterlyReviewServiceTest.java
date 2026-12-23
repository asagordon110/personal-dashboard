package com.projecttheme.quarterly.application;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.goals.application.port.in.GetGoalsByTargetDateRange;
import com.projecttheme.goals.domain.Goal;
import com.projecttheme.quarterly.application.port.out.QuarterlyReviewRepository;
import com.projecttheme.quarterly.domain.QuarterlyNotePanel;
import com.projecttheme.quarterly.domain.QuarterlyReview;
import com.projecttheme.training.application.port.in.GetTrainingDaysInRange;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class GetQuarterlyReviewServiceTest {

  private static final Clock FIXED_CLOCK =
      Clock.fixed(Instant.parse("2026-12-20T12:00:00Z"), ZoneId.of("America/Chicago"));

  @Test
  void returnsTheCurrentQuartersEntriesWinsGoalsAndTrainingChart() {
    FakeQuarterlyReviewRepository repository = new FakeQuarterlyReviewRepository();
    repository.entries.put(QuarterlyNotePanel.READING, List.of("Reading Atomic Habits"));
    repository.entries.put(QuarterlyNotePanel.IMPROVEMENT, List.of("Sleep earlier"));
    repository.wins.put("2026-Q4", List.of("Shipped the dashboard"));
    FakeGetTrainingDaysInRange trainingDays = new FakeGetTrainingDaysInRange();
    trainingDays.days = List.of(LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 2));
    FakeGetGoalsByTargetDateRange goalsInRange = new FakeGetGoalsByTargetDateRange();
    Goal goal = new Goal(1, "Read 12 books", LocalDate.of(2026, 11, 1), null, 0, false);
    goalsInRange.goals = List.of(goal);
    GetQuarterlyReviewService service =
        new GetQuarterlyReviewService(repository, trainingDays, goalsInRange, FIXED_CLOCK);

    QuarterlyReview review = service.getQuarterlyReview();

    assertThat(review.year()).isEqualTo(2026);
    assertThat(review.quarter()).isEqualTo(4);
    assertThat(review.readingEntries()).containsExactly("Reading Atomic Habits");
    assertThat(review.improvementEntries()).containsExactly("Sleep earlier");
    assertThat(review.wins()).containsExactly("Shipped the dashboard");
    assertThat(review.goals()).containsExactly(goal);
    assertThat(trainingDays.requestedStart).isEqualTo(LocalDate.of(2026, 10, 1));
    assertThat(trainingDays.requestedEnd).isEqualTo(LocalDate.of(2026, 12, 31));
    assertThat(goalsInRange.requestedStart).isEqualTo(LocalDate.of(2026, 10, 1));
    assertThat(goalsInRange.requestedEnd).isEqualTo(LocalDate.of(2026, 12, 31));
    assertThat(review.weeklyTrainingCounts()).isNotEmpty();
  }

  @Test
  void defaultsToEmptyEntriesAndWinsWhenNoneStoredYet() {
    FakeQuarterlyReviewRepository repository = new FakeQuarterlyReviewRepository();
    FakeGetTrainingDaysInRange trainingDays = new FakeGetTrainingDaysInRange();
    FakeGetGoalsByTargetDateRange goalsInRange = new FakeGetGoalsByTargetDateRange();
    GetQuarterlyReviewService service =
        new GetQuarterlyReviewService(repository, trainingDays, goalsInRange, FIXED_CLOCK);

    QuarterlyReview review = service.getQuarterlyReview();

    assertThat(review.readingEntries()).isEmpty();
    assertThat(review.improvementEntries()).isEmpty();
    assertThat(review.wins()).isEmpty();
    assertThat(review.goals()).isEmpty();
  }

  static final class FakeQuarterlyReviewRepository implements QuarterlyReviewRepository {
    final Map<QuarterlyNotePanel, List<String>> entries = new HashMap<>();
    final Map<String, List<String>> wins = new HashMap<>();

    @Override
    public List<String> findNoteEntries(int year, int quarter, QuarterlyNotePanel panel) {
      return entries.getOrDefault(panel, List.of());
    }

    @Override
    public void addNoteEntry(int year, int quarter, QuarterlyNotePanel panel, String text) {
      String key = key(year, quarter);
      List<String> updated = new ArrayList<>(entries.getOrDefault(panel, List.of()));
      updated.add(text);
      entries.put(panel, updated);
    }

    @Override
    public List<String> findWins(int year, int quarter) {
      return wins.getOrDefault(key(year, quarter), List.of());
    }

    @Override
    public void addWin(int year, int quarter, String text) {
      String key = key(year, quarter);
      List<String> updated = new ArrayList<>(wins.getOrDefault(key, List.of()));
      updated.add(text);
      wins.put(key, updated);
    }

    private static String key(int year, int quarter) {
      return year + "-Q" + quarter;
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
