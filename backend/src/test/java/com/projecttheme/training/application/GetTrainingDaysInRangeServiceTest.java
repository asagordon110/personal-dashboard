package com.projecttheme.training.application;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.training.application.port.out.TrainingSetRepository;
import com.projecttheme.training.domain.TrainingSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class GetTrainingDaysInRangeServiceTest {

  @Test
  void returnsTheDistinctSessionDatesInTheGivenRange() {
    FakeTrainingSetRepository repository = new FakeTrainingSetRepository();
    repository.datesInRange = List.of(LocalDate.of(2026, 12, 21), LocalDate.of(2026, 12, 23));
    GetTrainingDaysInRangeService service = new GetTrainingDaysInRangeService(repository);

    List<LocalDate> result =
        service.getTrainingDaysInRange(LocalDate.of(2026, 12, 21), LocalDate.of(2026, 12, 27));

    assertThat(result).containsExactly(LocalDate.of(2026, 12, 21), LocalDate.of(2026, 12, 23));
    assertThat(repository.requestedStart).isEqualTo(LocalDate.of(2026, 12, 21));
    assertThat(repository.requestedEnd).isEqualTo(LocalDate.of(2026, 12, 27));
  }

  @Test
  void isEmptyWhenNothingLoggedInRange() {
    FakeTrainingSetRepository repository = new FakeTrainingSetRepository();
    repository.datesInRange = List.of();
    GetTrainingDaysInRangeService service = new GetTrainingDaysInRangeService(repository);

    assertThat(
            service.getTrainingDaysInRange(LocalDate.of(2026, 12, 21), LocalDate.of(2026, 12, 27)))
        .isEmpty();
  }

  private static final class FakeTrainingSetRepository implements TrainingSetRepository {
    List<LocalDate> datesInRange = new ArrayList<>();
    LocalDate requestedStart;
    LocalDate requestedEnd;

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
      throw new UnsupportedOperationException();
    }

    @Override
    public List<LocalDate> findDistinctSessionDatesBetween(LocalDate start, LocalDate end) {
      requestedStart = start;
      requestedEnd = end;
      return datesInRange;
    }
  }
}
