package com.projecttheme.yearly.adapter.in.web;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.assertj.MockMvcTester.create;

import com.projecttheme.yearly.application.port.in.AddChangesNeededEntry;
import com.projecttheme.yearly.application.port.in.AddFocusBucket;
import com.projecttheme.yearly.application.port.in.AddFocusNeededEntry;
import com.projecttheme.yearly.application.port.in.AddLifeVisionEntry;
import com.projecttheme.yearly.application.port.in.AddYearlyGoalEntry;
import com.projecttheme.yearly.application.port.in.AddYearlyReadingEntry;
import com.projecttheme.yearly.application.port.in.AddYearlyWin;
import com.projecttheme.yearly.application.port.in.GetYearlyVisionBoard;
import com.projecttheme.yearly.domain.FocusBucket;
import com.projecttheme.yearly.domain.YearlyVisionBoard;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(YearlyController.class)
class YearlyControllerTest {

  @Autowired private MockMvc mockMvc;

  @MockitoBean private GetYearlyVisionBoard getYearlyVisionBoard;
  @MockitoBean private AddLifeVisionEntry addLifeVisionEntry;
  @MockitoBean private AddYearlyGoalEntry addYearlyGoalEntry;
  @MockitoBean private AddFocusNeededEntry addFocusNeededEntry;
  @MockitoBean private AddChangesNeededEntry addChangesNeededEntry;
  @MockitoBean private AddYearlyReadingEntry addYearlyReadingEntry;
  @MockitoBean private AddYearlyWin addYearlyWin;
  @MockitoBean private AddFocusBucket addFocusBucket;

  private static YearlyVisionBoard aBoard() {
    return new YearlyVisionBoard(
        2026,
        List.of("See the world"),
        List.of("Run a marathon"),
        List.of("Deep work blocks"),
        List.of("Fewer late nights"),
        List.of("Atomic Habits"),
        List.of("Shipped the dashboard"),
        List.of(
            new FocusBucket(
                1, 2026, "Health", "Lift three times a week", LocalDate.of(2026, 1, 1))),
        List.of());
  }

  @Test
  void returnsTheCurrentYearsBoard() {
    given(getYearlyVisionBoard.getYearlyVisionBoard()).willReturn(aBoard());

    create(mockMvc)
        .get()
        .uri("/yearly")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$.lifeVisionEntries[0]")
        .isEqualTo("See the world");
  }

  @Test
  void addsALifeVisionEntry() {
    given(addLifeVisionEntry.addLifeVisionEntry("New vision")).willReturn(aBoard());

    create(mockMvc)
        .post()
        .uri("/yearly/life-vision-entries")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"text\":\"New vision\"}")
        .assertThat()
        .hasStatusOk();
  }

  @Test
  void addsAYearlyGoalEntry() {
    given(addYearlyGoalEntry.addYearlyGoalEntry("New goals")).willReturn(aBoard());

    create(mockMvc)
        .post()
        .uri("/yearly/yearly-goal-entries")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"text\":\"New goals\"}")
        .assertThat()
        .hasStatusOk();
  }

  @Test
  void addsAFocusNeededEntry() {
    given(addFocusNeededEntry.addFocusNeededEntry("New focus")).willReturn(aBoard());

    create(mockMvc)
        .post()
        .uri("/yearly/focus-needed-entries")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"text\":\"New focus\"}")
        .assertThat()
        .hasStatusOk();
  }

  @Test
  void addsAChangesNeededEntry() {
    given(addChangesNeededEntry.addChangesNeededEntry("New changes")).willReturn(aBoard());

    create(mockMvc)
        .post()
        .uri("/yearly/changes-needed-entries")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"text\":\"New changes\"}")
        .assertThat()
        .hasStatusOk();
  }

  @Test
  void addsAReadingEntry() {
    given(addYearlyReadingEntry.addYearlyReadingEntry("New book")).willReturn(aBoard());

    create(mockMvc)
        .post()
        .uri("/yearly/reading-entries")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"text\":\"New book\"}")
        .assertThat()
        .hasStatusOk();
  }

  @Test
  void rejectsAMissingTextFieldWhenAddingAnEntry() {
    create(mockMvc)
        .post()
        .uri("/yearly/life-vision-entries")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{}")
        .assertThat()
        .hasStatus(HttpStatus.BAD_REQUEST);
  }

  @Test
  void addsAWin() {
    given(addYearlyWin.addYearlyWin("Paid off the car")).willReturn(aBoard());

    create(mockMvc)
        .post()
        .uri("/yearly/wins")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"text\":\"Paid off the car\"}")
        .assertThat()
        .hasStatusOk();
  }

  @Test
  void rejectsABlankWin() {
    create(mockMvc)
        .post()
        .uri("/yearly/wins")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"text\":\"\"}")
        .assertThat()
        .hasStatus(HttpStatus.BAD_REQUEST);
  }

  @Test
  void addsAFocusBucket() {
    given(addFocusBucket.addFocusBucket("Health", "Lift three times a week")).willReturn(aBoard());

    create(mockMvc)
        .post()
        .uri("/yearly/focus-buckets")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"title\":\"Health\",\"information\":\"Lift three times a week\"}")
        .assertThat()
        .hasStatusOk();
  }

  @Test
  void rejectsABlankFocusBucketTitle() {
    create(mockMvc)
        .post()
        .uri("/yearly/focus-buckets")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"title\":\"\",\"information\":\"info\"}")
        .assertThat()
        .hasStatus(HttpStatus.BAD_REQUEST);
  }
}
