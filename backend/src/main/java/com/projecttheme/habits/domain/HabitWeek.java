package com.projecttheme.habits.domain;

import java.time.LocalDate;
import java.util.List;

public record HabitWeek(Habit habit, List<LocalDate> checkedDates) {}
