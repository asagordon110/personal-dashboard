package com.projecttheme.training.application;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.training.application.port.out.TrainingSetRepository;
import com.projecttheme.training.domain.TrainingSet;
import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class GetTodaysTrainingLogServiceTest {

  private static final Clock FIXED_CLOCK =
      Clock.fixed(Instant.parse("2026-12-20T12:00:00Z"), ZoneId.of("America/Chicago"));

  @Test
  void returnsTheSetsLoggedForTodaysDate() {
    FakeTrainingSetRepository repository = new FakeTrainingSetRepository();
    TrainingSet todaysSet =
        new TrainingSet(
            LocalDate.of(2026, 12, 20), "Bench Press", 1, 10, BigDecimal.valueOf(135), 8, 10);
    repository.byDate = List.of(todaysSet);
    GetTodaysTrainingLogService service = new GetTodaysTrainingLogService(repository, FIXED_CLOCK);

    List<TrainingSet> result = service.getTodaysTrainingLog();

    assertThat(result).containsExactly(todaysSet);
    assertThat(repository.requestedDate).isEqualTo(LocalDate.of(2026, 12, 20));
  }

  @Test
  void isEmptyWhenNothingLoggedToday() {
    FakeTrainingSetRepository repository = new FakeTrainingSetRepository();
    repository.byDate = List.of();
    GetTodaysTrainingLogService service = new GetTodaysTrainingLogService(repository, FIXED_CLOCK);

    assertThat(service.getTodaysTrainingLog()).isEmpty();
  }

  private static final class FakeTrainingSetRepository implements TrainingSetRepository {
    List<TrainingSet> byDate = new ArrayList<>();
    LocalDate requestedDate;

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
      throw new UnsupportedOperationException();
    }

    @Override
    public List<TrainingSet> findBySessionDate(LocalDate date) {
      requestedDate = date;
      return byDate;
    }

    @Override
    public List<LocalDate> findDistinctSessionDatesBetween(LocalDate start, LocalDate end) {
      throw new UnsupportedOperationException();
    }
  }
}
