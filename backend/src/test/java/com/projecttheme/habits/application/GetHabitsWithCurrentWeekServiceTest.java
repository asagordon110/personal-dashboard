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

class GetHabitsWithCurrentWeekServiceTest {

  private static final Clock FIXED_CLOCK =
      Clock.fixed(Instant.parse("2026-12-23T12:00:00Z"), ZoneId.of("America/Chicago"));

  @Test
  void returnsEachHabitWithItsCheckedDatesForTheCurrentMondayToSundayWeek() {
    FakeHabitRepository repository = new FakeHabitRepository();
    repository.habits.add(new Habit(1, "Read"));
    repository.checkedDates.put(
        1L, List.of(LocalDate.of(2026, 12, 21), LocalDate.of(2026, 12, 22)));
    GetHabitsWithCurrentWeekService service =
        new GetHabitsWithCurrentWeekService(repository, FIXED_CLOCK);

    List<HabitWeek> result = service.getHabitsWithCurrentWeek();

    assertThat(result).hasSize(1);
    assertThat(result.get(0).habit().name()).isEqualTo("Read");
    assertThat(result.get(0).checkedDates())
        .containsExactly(LocalDate.of(2026, 12, 21), LocalDate.of(2026, 12, 22));
    assertThat(repository.lastRequestedStart).isEqualTo(LocalDate.of(2026, 12, 21));
    assertThat(repository.lastRequestedEnd).isEqualTo(LocalDate.of(2026, 12, 27));
  }

  private static final class FakeHabitRepository implements HabitRepository {
    List<Habit> habits = new ArrayList<>();
    java.util.Map<Long, List<LocalDate>> checkedDates = new java.util.HashMap<>();
    LocalDate lastRequestedStart;
    LocalDate lastRequestedEnd;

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
      throw new UnsupportedOperationException();
    }

    @Override
    public List<LocalDate> findCheckedDates(long habitId, LocalDate start, LocalDate end) {
      lastRequestedStart = start;
      lastRequestedEnd = end;
      return checkedDates.getOrDefault(habitId, List.of());
    }
  }
}
