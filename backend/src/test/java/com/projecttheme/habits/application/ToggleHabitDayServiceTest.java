package com.projecttheme.habits.application;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.habits.application.port.out.HabitRepository;
import com.projecttheme.habits.domain.Habit;
import com.projecttheme.habits.domain.HabitWeek;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class ToggleHabitDayServiceTest {

  private static final Clock FIXED_CLOCK =
      Clock.fixed(Instant.parse("2026-12-23T12:00:00Z"), ZoneId.of("America/Chicago"));

  @Test
  void togglesViaTheRepositoryAndReturnsTheUpdatedWeek() {
    FakeHabitRepository repository = new FakeHabitRepository();
    repository.habits.add(new Habit(1, "Read"));
    repository.checkedDates.add(LocalDate.of(2026, 12, 22));
    ToggleHabitDayService service = new ToggleHabitDayService(repository, FIXED_CLOCK);

    HabitWeek updated = service.toggleHabitDay(1, LocalDate.of(2026, 12, 21));

    assertThat(repository.toggledHabitId).isEqualTo(1L);
    assertThat(repository.toggledDate).isEqualTo(LocalDate.of(2026, 12, 21));
    assertThat(updated.habit().name()).isEqualTo("Read");
    assertThat(updated.checkedDates()).containsExactly(LocalDate.of(2026, 12, 22));
  }

  private static final class FakeHabitRepository implements HabitRepository {
    List<Habit> habits = new ArrayList<>();
    List<LocalDate> checkedDates = new ArrayList<>();
    Long toggledHabitId;
    LocalDate toggledDate;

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
      throw new UnsupportedOperationException();
    }

    @Override
    public void toggleCheckIn(long habitId, LocalDate date) {
      toggledHabitId = habitId;
      toggledDate = date;
    }

    @Override
    public List<LocalDate> findCheckedDates(long habitId, LocalDate start, LocalDate end) {
      return checkedDates;
    }
  }
}
