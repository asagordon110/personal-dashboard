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

class CreateGoalServiceTest {

  @Test
  void createsAGoalViaTheRepository() {
    FakeGoalRepository repository = new FakeGoalRepository();
    CreateGoalService service = new CreateGoalService(repository);

    Goal created = service.createGoal("Learn Spanish", LocalDate.of(2026, 12, 31), null);

    assertThat(created.title()).isEqualTo("Learn Spanish");
    assertThat(repository.lastTitle).isEqualTo("Learn Spanish");
    assertThat(repository.lastTargetDate).isEqualTo(LocalDate.of(2026, 12, 31));
  }

  @Test
  void rejectsABlankTitle() {
    CreateGoalService service = new CreateGoalService(new FakeGoalRepository());

    assertThatThrownBy(() -> service.createGoal(" ", LocalDate.of(2026, 12, 31), null))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  void rejectsAMissingTargetDate() {
    CreateGoalService service = new CreateGoalService(new FakeGoalRepository());

    assertThatThrownBy(() -> service.createGoal("Learn Spanish", null, null))
        .isInstanceOf(IllegalArgumentException.class);
  }

  private static final class FakeGoalRepository implements GoalRepository {
    String lastTitle;
    LocalDate lastTargetDate;
    LinkedComponent lastLinkedComponent;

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
      lastTitle = title;
      lastTargetDate = targetDate;
      lastLinkedComponent = linkedComponent;
      return new Goal(1, title, targetDate, linkedComponent, 0, false);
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
