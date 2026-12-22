package com.projecttheme.training.application;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.training.application.port.out.TrainingSetRepository;
import com.projecttheme.training.domain.ExerciseHistory;
import com.projecttheme.training.domain.TrainingSet;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class GetExerciseHistoryServiceTest {

  @Test
  void suggestsFivePoundsMoreWhenEverySetHitTheTopOfTheRepRange() {
    FakeTrainingSetRepository repository = new FakeTrainingSetRepository();
    repository.mostRecentSession =
        List.of(
            new TrainingSet(
                LocalDate.of(2026, 12, 20), "Bench Press", 1, 10, BigDecimal.valueOf(135), 8, 10),
            new TrainingSet(
                LocalDate.of(2026, 12, 20), "Bench Press", 2, 10, BigDecimal.valueOf(135), 8, 10),
            new TrainingSet(
                LocalDate.of(2026, 12, 20), "Bench Press", 3, 10, BigDecimal.valueOf(135), 8, 10));
    GetExerciseHistoryService service = new GetExerciseHistoryService(repository);

    ExerciseHistory history = service.getExerciseHistory("Bench Press");

    assertThat(history.suggestedNextWeightLb()).contains(BigDecimal.valueOf(140));
  }

  @Test
  void suggestsTheSameWeightWhenAnySetFellShortOfTheTopOfTheRange() {
    FakeTrainingSetRepository repository = new FakeTrainingSetRepository();
    repository.mostRecentSession =
        List.of(
            new TrainingSet(
                LocalDate.of(2026, 12, 20), "Bench Press", 1, 10, BigDecimal.valueOf(135), 8, 10),
            new TrainingSet(
                LocalDate.of(2026, 12, 20), "Bench Press", 2, 9, BigDecimal.valueOf(135), 8, 10));
    GetExerciseHistoryService service = new GetExerciseHistoryService(repository);

    ExerciseHistory history = service.getExerciseHistory("Bench Press");

    assertThat(history.suggestedNextWeightLb()).contains(BigDecimal.valueOf(135));
  }

  @Test
  void hasNoSuggestionWithoutAnyHistory() {
    FakeTrainingSetRepository repository = new FakeTrainingSetRepository();
    repository.mostRecentSession = List.of();
    GetExerciseHistoryService service = new GetExerciseHistoryService(repository);

    ExerciseHistory history = service.getExerciseHistory("Bench Press");

    assertThat(history.suggestedNextWeightLb()).isEmpty();
    assertThat(history.recentSets()).isEmpty();
  }

  private static final class FakeTrainingSetRepository implements TrainingSetRepository {
    List<TrainingSet> mostRecentSession = new ArrayList<>();

    @Override
    public void save(TrainingSet set) {
      throw new UnsupportedOperationException();
    }

    @Override
    public List<TrainingSet> findRecent(int limit) {
      throw new UnsupportedOperationException();
    }

    @Override
    public List<TrainingSet> findMostRecentSessionSets(String exerciseName) {
      return mostRecentSession;
    }

    @Override
    public List<TrainingSet> findBySessionDate(LocalDate date) {
      throw new UnsupportedOperationException();
    }

    @Override
    public List<LocalDate> findDistinctSessionDatesBetween(LocalDate start, LocalDate end) {
      throw new UnsupportedOperationException();
    }
  }
}
