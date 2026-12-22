package com.projecttheme.weekly.adapter.in.web;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.assertj.MockMvcTester.create;

import com.projecttheme.weekly.application.port.in.AddWeeklyWin;
import com.projecttheme.weekly.application.port.in.GetWeeklyReview;
import com.projecttheme.weekly.application.port.in.UpdateWeeklyMainFocus;
import com.projecttheme.weekly.application.port.in.UpdateWeeklyReading;
import com.projecttheme.weekly.domain.WeeklyReviewSummary;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(WeeklyReviewController.class)
class WeeklyReviewControllerTest {

  @Autowired private MockMvc mockMvc;

  @MockitoBean private GetWeeklyReview getWeeklyReview;

  @MockitoBean private UpdateWeeklyMainFocus updateWeeklyMainFocus;

  @MockitoBean private UpdateWeeklyReading updateWeeklyReading;

  @MockitoBean private AddWeeklyWin addWeeklyWin;

  private static final WeeklyReviewSummary SUMMARY =
      new WeeklyReviewSummary(
          LocalDate.of(2026, 12, 21),
          "Ship the weekly review",
          "Atomic Habits, ch. 3",
          List.of("Hit every workout"),
          List.of(LocalDate.of(2026, 12, 21), LocalDate.of(2026, 12, 23)));

  @Test
  void returnsTheCurrentWeeksReview() {
    given(getWeeklyReview.getWeeklyReview()).willReturn(SUMMARY);

    create(mockMvc)
        .get()
        .uri("/weekly")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$.mainFocus")
        .isEqualTo("Ship the weekly review");
  }

  @Test
  void updatesTheMainFocus() {
    given(updateWeeklyMainFocus.updateWeeklyMainFocus("New focus")).willReturn(SUMMARY);

    create(mockMvc)
        .patch()
        .uri("/weekly/main-focus")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"text\":\"New focus\"}")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$.mainFocus")
        .isEqualTo("Ship the weekly review");
  }

  @Test
  void updatesTheReadingNotes() {
    given(updateWeeklyReading.updateWeeklyReading("New reading")).willReturn(SUMMARY);

    create(mockMvc)
        .patch()
        .uri("/weekly/reading")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"text\":\"New reading\"}")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$.reading")
        .isEqualTo("Atomic Habits, ch. 3");
  }

  @Test
  void addsAWin() {
    given(addWeeklyWin.addWeeklyWin("Hit every workout")).willReturn(SUMMARY);

    create(mockMvc)
        .post()
        .uri("/weekly/wins")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"text\":\"Hit every workout\"}")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$.wins[0]")
        .isEqualTo("Hit every workout");
  }

  @Test
  void rejectsABlankText() {
    create(mockMvc)
        .post()
        .uri("/weekly/wins")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"text\":\"\"}")
        .assertThat()
        .hasStatus(HttpStatus.BAD_REQUEST);
  }
}
