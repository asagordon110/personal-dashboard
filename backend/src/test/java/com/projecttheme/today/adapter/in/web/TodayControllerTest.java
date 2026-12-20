package com.projecttheme.today.adapter.in.web;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.assertj.MockMvcTester.create;

import com.projecttheme.today.application.port.in.GetTodaySummary;
import com.projecttheme.today.domain.TodaySummary;
import java.time.LocalDate;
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
  void returnsTodaysDateAsJson() {
    given(getTodaySummary.getTodaySummary())
        .willReturn(new TodaySummary(LocalDate.of(2026, 12, 20)));

    MockMvcTester mvc = create(mockMvc);

    mvc.get()
        .uri("/today")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$.date")
        .isEqualTo("2026-12-20");
  }
}
