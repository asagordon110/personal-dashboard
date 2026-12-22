package com.projecttheme.habits.application;

import com.projecttheme.habits.application.port.in.GetHabitsWithCurrentWeek;
import com.projecttheme.habits.application.port.out.HabitRepository;
import com.projecttheme.habits.domain.HabitWeek;
import java.time.Clock;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class GetHabitsWithCurrentWeekService implements GetHabitsWithCurrentWeek {

  private final HabitRepository habitRepository;
  private final Clock clock;

  public GetHabitsWithCurrentWeekService(HabitRepository habitRepository, Clock clock) {
    this.habitRepository = habitRepository;
    this.clock = clock;
  }

  @Override
  public List<HabitWeek> getHabitsWithCurrentWeek() {
    LocalDate weekStart =
        LocalDate.now(clock).with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
    LocalDate weekEnd = weekStart.plusDays(6);
    return habitRepository.findAllHabits().stream()
        .map(habit ->
            new HabitWeek(habit, habitRepository.findCheckedDates(habit.id(), weekStart, weekEnd)))
        .toList();
  }
}
