package com.projecttheme.habits.adapter.in.web;

import com.projecttheme.habits.application.port.in.AddHabit;
import com.projecttheme.habits.application.port.in.GetHabitsWithCurrentWeek;
import com.projecttheme.habits.application.port.in.ToggleHabitDay;
import com.projecttheme.habits.domain.Habit;
import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/habits", produces = MediaType.APPLICATION_JSON_VALUE)
public class HabitsController {

  private final GetHabitsWithCurrentWeek getHabitsWithCurrentWeek;
  private final AddHabit addHabit;
  private final ToggleHabitDay toggleHabitDay;

  public HabitsController(
      GetHabitsWithCurrentWeek getHabitsWithCurrentWeek,
      AddHabit addHabit,
      ToggleHabitDay toggleHabitDay) {
    this.getHabitsWithCurrentWeek = getHabitsWithCurrentWeek;
    this.addHabit = addHabit;
    this.toggleHabitDay = toggleHabitDay;
  }

  @GetMapping
  public List<HabitWeekResponse> listHabits() {
    return getHabitsWithCurrentWeek.getHabitsWithCurrentWeek().stream()
        .map(HabitWeekResponse::from)
        .toList();
  }

  @PostMapping
  public HabitWeekResponse addHabit(@Valid @RequestBody AddHabitRequest request) {
    Habit habit = addHabit.addHabit(request.name());
    return new HabitWeekResponse(habit.id(), habit.name(), List.of());
  }

  @PatchMapping("/{id}/days/{date}/toggle")
  public HabitWeekResponse toggleHabitDay(@PathVariable long id, @PathVariable LocalDate date) {
    return HabitWeekResponse.from(toggleHabitDay.toggleHabitDay(id, date));
  }
}
