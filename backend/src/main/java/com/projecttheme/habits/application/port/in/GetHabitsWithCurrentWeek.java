package com.projecttheme.habits.application.port.in;

import com.projecttheme.habits.domain.HabitWeek;
import java.util.List;

public interface GetHabitsWithCurrentWeek {

  List<HabitWeek> getHabitsWithCurrentWeek();
}
