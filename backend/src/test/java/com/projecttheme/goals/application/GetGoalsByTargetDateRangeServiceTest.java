package com.projecttheme.goals.application;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.goals.application.port.out.GoalRepository;
import com.projecttheme.goals.domain.Goal;
import com.projecttheme.goals.domain.LinkedComponent;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class GetGoalsByTargetDateRangeServiceTest {

  @Test
  void returnsOnlyIncompleteGoalsInRange() {
    Goal open =
        new Goal(1, "Open goal", LocalDate.of(2026, 12, 25), LinkedComponent.MONEY, 0, false);
    Goal done =
        new Goal(2, "Done goal", LocalDate.of(2026, 12, 25), LinkedComponent.MONEY, 100, true);
    FakeGoalRepository repository = new FakeGoalRepository();
    repository.inRange = List.of(open, done);
    GetGoalsByTargetDateRangeService service = new GetGoalsByTargetDateRangeService(repository);

    List<Goal> result =
        service.getGoalsByTargetDateRange(LocalDate.of(2026, 12, 21), LocalDate.of(2026, 12, 27));

    assertThat(result).containsExactly(open);
    assertThat(repository.lastStart).isEqualTo(LocalDate.of(2026, 12, 21));
    assertThat(repository.lastEnd).isEqualTo(LocalDate.of(2026, 12, 27));
  }

  private static final class FakeGoalRepository implements GoalRepository {
    List<Goal> inRange = List.of();
    LocalDate lastStart;
    LocalDate lastEnd;

    @Override
    public List<Goal> findAll() {
      return List.of();
    }

    @Override
    public Optional<Goal> findById(long id) {
      return Optional.empty();
    }

    @Override
    public void updateProgress(long id, int progressPercent) {
      throw new UnsupportedOperationException();
    }

    @Override
    public Goal create(String title, LocalDate targetDate, LinkedComponent linkedComponent) {
      throw new UnsupportedOperationException();
    }

    @Override
    public void complete(long id) {
      throw new UnsupportedOperationException();
    }

    @Override
    public List<Goal> findByTargetDateBetween(LocalDate start, LocalDate end) {
      lastStart = start;
      lastEnd = end;
      return inRange;
    }
  }
}
