package com.projecttheme.training.adapter.in.web;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.assertj.MockMvcTester.create;

import com.projecttheme.training.application.port.in.BuildWeeklyPlan;
import com.projecttheme.training.application.port.in.GetDeloadStatus;
import com.projecttheme.training.application.port.in.GetExerciseHistory;
import com.projecttheme.training.application.port.in.LogTrainingSet;
import com.projecttheme.training.domain.ExerciseHistory;
import com.projecttheme.training.domain.SessionType;
import com.projecttheme.training.domain.TrainingGoal;
import com.projecttheme.training.domain.TrainingSet;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(TrainingController.class)
class TrainingControllerTest {

  @Autowired private MockMvc mockMvc;

  @MockitoBean private BuildWeeklyPlan buildWeeklyPlan;

  @MockitoBean private GetDeloadStatus getDeloadStatus;

  @MockitoBean private LogTrainingSet logTrainingSet;

  @MockitoBean private GetExerciseHistory getExerciseHistory;

  @Test
  void buildsAWeeklyPlan() {
    given(buildWeeklyPlan.buildWeeklyPlan(TrainingGoal.MUSCLE, 5, 2))
        .willReturn(
            List.of(
                SessionType.BOXING_CARDIO,
                SessionType.PUSH,
                SessionType.PULL,
                SessionType.ZONE2_CARDIO,
                SessionType.LEGS,
                SessionType.UPPER,
                SessionType.LOWER));

    create(mockMvc)
        .get()
        .uri("/training/plan?goal=MUSCLE&liftDays=5&cardioDays=2&week=1")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$.sessions[0]")
        .isEqualTo(SessionType.BOXING_CARDIO.name());
  }

  @Test
  void flagsDeloadWeeks() {
    given(buildWeeklyPlan.buildWeeklyPlan(TrainingGoal.MUSCLE, 3, 0))
        .willReturn(List.of(SessionType.FULL_BODY, SessionType.FULL_BODY, SessionType.FULL_BODY));
    given(getDeloadStatus.isDeloadWeek(5)).willReturn(true);

    create(mockMvc)
        .get()
        .uri("/training/plan?goal=MUSCLE&liftDays=3&cardioDays=0&week=5")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$.deloadWeek")
        .isEqualTo(true);
  }

  @Test
  void rejectsOutOfRangeLiftDays() {
    create(mockMvc)
        .get()
        .uri("/training/plan?goal=MUSCLE&liftDays=2&cardioDays=0&week=1")
        .assertThat()
        .hasStatus(HttpStatus.BAD_REQUEST);
  }

  @Test
  void logsATrainingSet() {
    TrainingSet saved =
        new TrainingSet(
            LocalDate.of(2026, 12, 20), "Bench Press", 1, 10, BigDecimal.valueOf(135), 8, 10);
    given(logTrainingSet.logTrainingSet(any())).willReturn(saved);

    create(mockMvc)
        .post()
        .uri("/training/sets")
        .contentType(MediaType.APPLICATION_JSON)
        .content(
            "{\"date\":\"2026-12-20\",\"exerciseName\":\"Bench Press\",\"setNumber\":1,"
                + "\"reps\":10,\"weightLb\":135,\"repRangeLow\":8,\"repRangeHigh\":10}")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$.exerciseName")
        .isEqualTo("Bench Press");
  }

  @Test
  void returnsExerciseHistoryWithSuggestion() {
    given(getExerciseHistory.getExerciseHistory("Bench Press"))
        .willReturn(new ExerciseHistory(List.of(), Optional.of(BigDecimal.valueOf(140))));

    create(mockMvc)
        .get()
        .uri("/training/sets?exercise=Bench Press")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$.suggestedNextWeightLb")
        .isEqualTo(140);
  }
}
