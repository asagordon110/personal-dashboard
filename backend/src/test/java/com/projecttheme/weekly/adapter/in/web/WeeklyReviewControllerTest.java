package com.projecttheme.weekly.adapter.in.web;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.assertj.MockMvcTester.create;

import com.projecttheme.weekly.application.port.in.AddWeeklyFocusEntry;
import com.projecttheme.weekly.application.port.in.AddWeeklyReadingEntry;
import com.projecttheme.weekly.application.port.in.AddWeeklyTodoEntry;
import com.projecttheme.weekly.application.port.in.AddWeeklyWin;
import com.projecttheme.weekly.application.port.in.GetWeeklyReview;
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

  @MockitoBean private AddWeeklyFocusEntry addWeeklyFocusEntry;

  @MockitoBean private AddWeeklyReadingEntry addWeeklyReadingEntry;

  @MockitoBean private AddWeeklyTodoEntry addWeeklyTodoEntry;

  @MockitoBean private AddWeeklyWin addWeeklyWin;

  private static final WeeklyReviewSummary SUMMARY =
      new WeeklyReviewSummary(
          LocalDate.of(2026, 12, 21),
          List.of("Ship the weekly review"),
          List.of("Atomic Habits, ch. 3"),
          List.of("Finish the taxes"),
          List.of("Hit every workout"),
          List.of(LocalDate.of(2026, 12, 21), LocalDate.of(2026, 12, 23)),
          List.of());

  @Test
  void returnsTheCurrentWeeksReview() {
    given(getWeeklyReview.getWeeklyReview()).willReturn(SUMMARY);

    create(mockMvc)
        .get()
        .uri("/weekly")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$.focusEntries[0]")
        .isEqualTo("Ship the weekly review");
  }

  @Test
  void addsAFocusEntry() {
    given(addWeeklyFocusEntry.addWeeklyFocusEntry("New focus")).willReturn(SUMMARY);

    create(mockMvc)
        .post()
        .uri("/weekly/focus-entries")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"text\":\"New focus\"}")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$.focusEntries[0]")
        .isEqualTo("Ship the weekly review");
  }

  @Test
  void addsAReadingEntry() {
    given(addWeeklyReadingEntry.addWeeklyReadingEntry("New reading")).willReturn(SUMMARY);

    create(mockMvc)
        .post()
        .uri("/weekly/reading-entries")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"text\":\"New reading\"}")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$.readingEntries[0]")
        .isEqualTo("Atomic Habits, ch. 3");
  }

  @Test
  void addsATodoEntry() {
    given(addWeeklyTodoEntry.addWeeklyTodoEntry("Finish the taxes")).willReturn(SUMMARY);

    create(mockMvc)
        .post()
        .uri("/weekly/todo-entries")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"text\":\"Finish the taxes\"}")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$.todoEntries[0]")
        .isEqualTo("Finish the taxes");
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
