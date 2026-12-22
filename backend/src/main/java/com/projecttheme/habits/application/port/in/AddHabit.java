package com.projecttheme.habits.application.port.in;

import com.projecttheme.habits.domain.Habit;

public interface AddHabit {

  Habit addHabit(String name);
}
