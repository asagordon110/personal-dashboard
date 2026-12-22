package com.projecttheme.habits.application.port.out;

import com.projecttheme.habits.domain.Habit;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface HabitRepository {

  List<Habit> findAllHabits();

  Optional<Habit> findHabitById(long id);

  Habit addHabit(String name);

  void toggleCheckIn(long habitId, LocalDate date);

  List<LocalDate> findCheckedDates(long habitId, LocalDate start, LocalDate end);
}
