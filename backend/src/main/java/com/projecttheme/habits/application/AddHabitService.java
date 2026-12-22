package com.projecttheme.habits.application;

import com.projecttheme.habits.application.port.in.AddHabit;
import com.projecttheme.habits.application.port.out.HabitRepository;
import com.projecttheme.habits.domain.Habit;
import org.springframework.stereotype.Service;

@Service
public class AddHabitService implements AddHabit {

  private final HabitRepository habitRepository;

  public AddHabitService(HabitRepository habitRepository) {
    this.habitRepository = habitRepository;
  }

  @Override
  public Habit addHabit(String name) {
    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("name must not be blank");
    }
    return habitRepository.addHabit(name);
  }
}
