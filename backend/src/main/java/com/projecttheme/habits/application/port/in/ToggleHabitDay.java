package com.projecttheme.habits.application.port.in;

import com.projecttheme.habits.domain.HabitWeek;
import java.time.LocalDate;

public interface ToggleHabitDay {

  HabitWeek toggleHabitDay(long habitId, LocalDate date);
}
