package com.projecttheme.goals.application;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.goals.application.port.out.GoalRepository;
import com.projecttheme.goals.domain.Goal;
import com.projecttheme.goals.domain.LinkedComponent;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class CompleteGoalServiceTest {

  @Test
  void marksTheGoalCompleteViaTheRepository() {
    FakeGoalRepository repository = new FakeGoalRepository();
    repository.goal =
        new Goal(
            1, "Save toward $10k", LocalDate.of(2027, 12, 31), LinkedComponent.MONEY, 40, false);
    CompleteGoalService service = new CompleteGoalService(repository);

    Goal completed = service.completeGoal(1);

    assertThat(completed.completed()).isTrue();
    assertThat(repository.lastCompletedId).isEqualTo(1L);
  }

  private static final class FakeGoalRepository implements GoalRepository {
    Goal goal;
    Long lastCompletedId;

    @Override
    public List<Goal> findAll() {
      return List.of(goal);
    }

    @Override
    public Optional<Goal> findById(long id) {
      return Optional.ofNullable(goal)
          .filter(g -> g.id() == id)
          .map(g ->
              lastCompletedId == null
                  ? g
                  : new Goal(
                      g.id(),
                      g.title(),
                      g.targetDate(),
                      g.linkedComponent(),
                      g.progressPercent(),
                      true));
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
      lastCompletedId = id;
    }

    @Override
    public List<Goal> findByTargetDateBetween(LocalDate start, LocalDate end) {
      throw new UnsupportedOperationException();
    }
  }
}
