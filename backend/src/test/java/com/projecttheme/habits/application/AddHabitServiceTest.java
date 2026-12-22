package com.projecttheme.habits.application;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.projecttheme.habits.application.port.out.HabitRepository;
import com.projecttheme.habits.domain.Habit;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class AddHabitServiceTest {

  @Test
  void addsAHabitViaTheRepository() {
    FakeHabitRepository repository = new FakeHabitRepository();
    AddHabitService service = new AddHabitService(repository);

    Habit added = service.addHabit("Read");

    assertThat(added.name()).isEqualTo("Read");
    assertThat(repository.habits).extracting(Habit::name).containsExactly("Read");
  }

  @Test
  void rejectsABlankName() {
    FakeHabitRepository repository = new FakeHabitRepository();
    AddHabitService service = new AddHabitService(repository);

    assertThatThrownBy(() -> service.addHabit("  ")).isInstanceOf(IllegalArgumentException.class);
  }

  private static final class FakeHabitRepository implements HabitRepository {
    List<Habit> habits = new ArrayList<>();
    long nextId = 1;

    @Override
    public List<Habit> findAllHabits() {
      return habits;
    }

    @Override
    public Optional<Habit> findHabitById(long id) {
      return habits.stream().filter(h -> h.id() == id).findFirst();
    }

    @Override
    public Habit addHabit(String name) {
      Habit habit = new Habit(nextId++, name);
      habits.add(habit);
      return habit;
    }

    @Override
    public void toggleCheckIn(long habitId, LocalDate date) {
      throw new UnsupportedOperationException();
    }

    @Override
    public List<LocalDate> findCheckedDates(long habitId, LocalDate start, LocalDate end) {
      throw new UnsupportedOperationException();
    }
  }
}
