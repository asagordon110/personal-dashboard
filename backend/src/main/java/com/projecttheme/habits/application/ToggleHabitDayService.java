package com.projecttheme.habits.application;

import com.projecttheme.habits.application.port.in.ToggleHabitDay;
import com.projecttheme.habits.application.port.out.HabitRepository;
import com.projecttheme.habits.domain.Habit;
import com.projecttheme.habits.domain.HabitWeek;
import java.time.Clock;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import org.springframework.stereotype.Service;

@Service
public class ToggleHabitDayService implements ToggleHabitDay {

  private final HabitRepository habitRepository;
  private final Clock clock;

  public ToggleHabitDayService(HabitRepository habitRepository, Clock clock) {
    this.habitRepository = habitRepository;
    this.clock = clock;
  }

  @Override
  public HabitWeek toggleHabitDay(long habitId, LocalDate date) {
    habitRepository.toggleCheckIn(habitId, date);
    Habit habit =
        habitRepository
            .findHabitById(habitId)
            .orElseThrow(() -> new IllegalStateException("Habit not found: " + habitId));
    LocalDate weekStart =
        LocalDate.now(clock).with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
    LocalDate weekEnd = weekStart.plusDays(6);
    return new HabitWeek(habit, habitRepository.findCheckedDates(habitId, weekStart, weekEnd));
  }
}
