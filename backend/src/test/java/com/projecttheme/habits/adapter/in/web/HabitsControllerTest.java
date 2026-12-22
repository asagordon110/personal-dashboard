package com.projecttheme.habits.adapter.in.web;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.assertj.MockMvcTester.create;

import com.projecttheme.habits.application.port.in.AddHabit;
import com.projecttheme.habits.application.port.in.GetHabitsWithCurrentWeek;
import com.projecttheme.habits.application.port.in.ToggleHabitDay;
import com.projecttheme.habits.domain.Habit;
import com.projecttheme.habits.domain.HabitWeek;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(HabitsController.class)
class HabitsControllerTest {

  @Autowired private MockMvc mockMvc;

  @MockitoBean private GetHabitsWithCurrentWeek getHabitsWithCurrentWeek;

  @MockitoBean private AddHabit addHabit;

  @MockitoBean private ToggleHabitDay toggleHabitDay;

  @Test
  void listsHabitsWithCurrentWeekCheckedDates() {
    given(getHabitsWithCurrentWeek.getHabitsWithCurrentWeek())
        .willReturn(
            List.of(new HabitWeek(new Habit(1, "Read"), List.of(LocalDate.of(2026, 12, 21)))));

    create(mockMvc)
        .get()
        .uri("/habits")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$[0].name")
        .isEqualTo("Read");
  }

  @Test
  void addsAHabit() {
    given(addHabit.addHabit("Read")).willReturn(new Habit(1, "Read"));

    create(mockMvc)
        .post()
        .uri("/habits")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"name\":\"Read\"}")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$.name")
        .isEqualTo("Read");
  }

  @Test
  void rejectsABlankName() {
    create(mockMvc)
        .post()
        .uri("/habits")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"name\":\"\"}")
        .assertThat()
        .hasStatus(HttpStatus.BAD_REQUEST);
  }

  @Test
  void togglesADay() {
    given(toggleHabitDay.toggleHabitDay(1, LocalDate.of(2026, 12, 21)))
        .willReturn(new HabitWeek(new Habit(1, "Read"), List.of(LocalDate.of(2026, 12, 21))));

    create(mockMvc)
        .patch()
        .uri("/habits/1/days/2026-12-21/toggle")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$.checkedDates[0]")
        .isEqualTo("2026-12-21");
  }
}
