package com.projecttheme.today.adapter.in.web;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.assertj.MockMvcTester.create;

import com.projecttheme.calendar.domain.CalendarView;
import com.projecttheme.goals.domain.Goal;
import com.projecttheme.goals.domain.LinkedComponent;
import com.projecttheme.nutrition.domain.NutritionTargets;
import com.projecttheme.today.application.port.in.GetTodaySummary;
import com.projecttheme.today.domain.TodaySummary;
import com.projecttheme.training.domain.TrainingSet;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

@WebMvcTest(TodayController.class)
class TodayControllerTest {

  @Autowired private MockMvc mockMvc;

  @MockitoBean private GetTodaySummary getTodaySummary;

  @Test
  void returnsTodaysAggregatedSummaryAsJson() {
    TrainingSet trainingSet =
        new TrainingSet(
            LocalDate.of(2026, 12, 20), "Bench Press", 1, 10, BigDecimal.valueOf(135), 8, 10);
    Goal goal =
        new Goal(1, "Bench 225", LocalDate.of(2027, 6, 1), LinkedComponent.TRAINING, 40, false);
    given(getTodaySummary.getTodaySummary())
        .willReturn(
            new TodaySummary(
                LocalDate.of(2026, 12, 20),
                new CalendarView(List.of(), List.of()),
                List.of(trainingSet),
                new NutritionTargets(2200, 180, 200, 70),
                List.of(goal)));

    MockMvcTester mvc = create(mockMvc);

    mvc.get()
        .uri("/today")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$.date")
        .isEqualTo("2026-12-20");

    mvc.get()
        .uri("/today")
        .assertThat()
        .bodyJson()
        .extractingPath("$.todaysTrainingSets[0].exerciseName")
        .isEqualTo("Bench Press");

    mvc.get()
        .uri("/today")
        .assertThat()
        .bodyJson()
        .extractingPath("$.nutritionTargets.kcal")
        .isEqualTo(2200);

    mvc.get()
        .uri("/today")
        .assertThat()
        .bodyJson()
        .extractingPath("$.goals[0].title")
        .isEqualTo("Bench 225");
  }
}
