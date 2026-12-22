package com.projecttheme.habits.adapter.in.web;

import com.projecttheme.habits.domain.HabitWeek;
import java.time.LocalDate;
import java.util.List;

public record HabitWeekResponse(long id, String name, List<LocalDate> checkedDates) {

  public static HabitWeekResponse from(HabitWeek habitWeek) {
    return new HabitWeekResponse(
        habitWeek.habit().id(), habitWeek.habit().name(), habitWeek.checkedDates());
  }
}
