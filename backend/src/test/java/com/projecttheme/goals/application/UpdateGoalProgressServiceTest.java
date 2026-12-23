package com.projecttheme.goals.application;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.projecttheme.goals.application.port.out.GoalRepository;
import com.projecttheme.goals.domain.Goal;
import com.projecttheme.goals.domain.LinkedComponent;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class UpdateGoalProgressServiceTest {

  @Test
  void updatesProgressViaTheRepository() {
    FakeGoalRepository repository = new FakeGoalRepository();
    repository.goal =
        new Goal(
            1, "Save toward $10k", LocalDate.of(2027, 12, 31), LinkedComponent.MONEY, 0, false);
    UpdateGoalProgressService service = new UpdateGoalProgressService(repository);

    Goal updated = service.updateGoalProgress(1, 40);

    assertThat(updated.progressPercent()).isEqualTo(40);
    assertThat(repository.lastUpdatedId).isEqualTo(1L);
    assertThat(repository.lastUpdatedProgress).isEqualTo(40);
  }

  @Test
  void rejectsProgressOutsideZeroToOneHundred() {
    FakeGoalRepository repository = new FakeGoalRepository();
    UpdateGoalProgressService service = new UpdateGoalProgressService(repository);

    assertThatThrownBy(() -> service.updateGoalProgress(1, -1))
        .isInstanceOf(IllegalArgumentException.class);
    assertThatThrownBy(() -> service.updateGoalProgress(1, 101))
        .isInstanceOf(IllegalArgumentException.class);
  }

  private static final class FakeGoalRepository implements GoalRepository {
    Goal goal;
    Long lastUpdatedId;
    Integer lastUpdatedProgress;

    @Override
    public List<Goal> findAll() {
      return List.of(goal);
    }

    @Override
    public Optional<Goal> findById(long id) {
      return Optional.ofNullable(goal)
          .filter(g -> g.id() == id)
          .map(g ->
              lastUpdatedProgress == null
                  ? g
                  : new Goal(
                      g.id(),
                      g.title(),
                      g.targetDate(),
                      g.linkedComponent(),
                      lastUpdatedProgress,
                      g.completed()));
    }

    @Override
    public void updateProgress(long id, int progressPercent) {
      lastUpdatedId = id;
      lastUpdatedProgress = progressPercent;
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
      throw new UnsupportedOperationException();
    }
  }
}
