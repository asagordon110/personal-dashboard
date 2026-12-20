package com.projecttheme.nutrition.adapter.in.web;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.assertj.MockMvcTester.create;

import com.projecttheme.nutrition.application.port.in.GetNutritionTargets;
import com.projecttheme.nutrition.application.port.in.GetWeightLog;
import com.projecttheme.nutrition.application.port.in.LogWeightEntry;
import com.projecttheme.nutrition.domain.NutritionTargets;
import com.projecttheme.nutrition.domain.WeightEntry;
import com.projecttheme.nutrition.domain.WeightLogSummary;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(NutritionController.class)
class NutritionControllerTest {

  @Autowired private MockMvc mockMvc;

  @MockitoBean private GetNutritionTargets getNutritionTargets;

  @MockitoBean private GetWeightLog getWeightLog;

  @MockitoBean private LogWeightEntry logWeightEntry;

  @Test
  void returnsCurrentTargets() {
    given(getNutritionTargets.getNutritionTargets())
        .willReturn(new NutritionTargets(3000, 180, 428, 63));

    create(mockMvc)
        .get()
        .uri("/nutrition/targets")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$.kcal")
        .isEqualTo(3000);
  }

  @Test
  void returnsTheWeightLogWithWeeklyAverage() {
    given(getWeightLog.getWeightLog())
        .willReturn(
            new WeightLogSummary(
                List.of(new WeightEntry(LocalDate.of(2026, 12, 20), BigDecimal.valueOf(181.0))),
                Optional.of(BigDecimal.valueOf(181.0))));

    create(mockMvc)
        .get()
        .uri("/nutrition/weight-log")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$.weeklyAverageLb")
        .isEqualTo(181.0);
  }

  @Test
  void logsAWeightEntry() {
    given(logWeightEntry.logWeightEntry(any(), any()))
        .willReturn(new WeightEntry(LocalDate.of(2026, 12, 20), BigDecimal.valueOf(181.5)));

    create(mockMvc)
        .post()
        .uri("/nutrition/weight-log")
        .contentType(org.springframework.http.MediaType.APPLICATION_JSON)
        .content("{\"date\":\"2026-12-20\",\"weightLb\":181.5}")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$.weightLb")
        .isEqualTo(181.5);
  }

  @Test
  void rejectsAnInvalidLogRequest() {
    create(mockMvc)
        .post()
        .uri("/nutrition/weight-log")
        .contentType(org.springframework.http.MediaType.APPLICATION_JSON)
        .content("{\"date\":\"2026-12-20\"}")
        .assertThat()
        .hasStatus(org.springframework.http.HttpStatus.BAD_REQUEST);
  }
}
