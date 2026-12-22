package com.projecttheme.yearly.adapter.in.web;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.assertj.MockMvcTester.create;

import com.projecttheme.yearly.application.port.in.AddFocusBucket;
import com.projecttheme.yearly.application.port.in.AddYearlyWin;
import com.projecttheme.yearly.application.port.in.GetYearlyVisionBoard;
import com.projecttheme.yearly.application.port.in.UpdateChangesNeeded;
import com.projecttheme.yearly.application.port.in.UpdateFocusNeeded;
import com.projecttheme.yearly.application.port.in.UpdateLifeVision;
import com.projecttheme.yearly.application.port.in.UpdateYearlyGoals;
import com.projecttheme.yearly.application.port.in.UpdateYearlyReading;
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
  @MockitoBean private UpdateLifeVision updateLifeVision;
  @MockitoBean private UpdateYearlyGoals updateYearlyGoals;
  @MockitoBean private UpdateFocusNeeded updateFocusNeeded;
  @MockitoBean private UpdateChangesNeeded updateChangesNeeded;
  @MockitoBean private UpdateYearlyReading updateYearlyReading;
  @MockitoBean private AddYearlyWin addYearlyWin;
  @MockitoBean private AddFocusBucket addFocusBucket;

  private static YearlyVisionBoard aBoard() {
    return new YearlyVisionBoard(
        2026,
        "See the world",
        "Run a marathon",
        "Deep work blocks",
        "Fewer late nights",
        "Atomic Habits",
        List.of("Shipped the dashboard"),
        List.of(
            new FocusBucket(
                1, 2026, "Health", "Lift three times a week", LocalDate.of(2026, 1, 1))));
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
        .extractingPath("$.lifeVision")
        .isEqualTo("See the world");
  }

  @Test
  void updatesLifeVision() {
    given(updateLifeVision.updateLifeVision("New vision")).willReturn(aBoard());

    create(mockMvc)
        .patch()
        .uri("/yearly/life-vision")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"text\":\"New vision\"}")
        .assertThat()
        .hasStatusOk();
  }

  @Test
  void updatesYearlyGoals() {
    given(updateYearlyGoals.updateYearlyGoals("New goals")).willReturn(aBoard());

    create(mockMvc)
        .patch()
        .uri("/yearly/yearly-goals")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"text\":\"New goals\"}")
        .assertThat()
        .hasStatusOk();
  }

  @Test
  void updatesFocusNeeded() {
    given(updateFocusNeeded.updateFocusNeeded("New focus")).willReturn(aBoard());

    create(mockMvc)
        .patch()
        .uri("/yearly/focus-needed")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"text\":\"New focus\"}")
        .assertThat()
        .hasStatusOk();
  }

  @Test
  void updatesChangesNeeded() {
    given(updateChangesNeeded.updateChangesNeeded("New changes")).willReturn(aBoard());

    create(mockMvc)
        .patch()
        .uri("/yearly/changes-needed")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"text\":\"New changes\"}")
        .assertThat()
        .hasStatusOk();
  }

  @Test
  void updatesReading() {
    given(updateYearlyReading.updateYearlyReading("New book")).willReturn(aBoard());

    create(mockMvc)
        .patch()
        .uri("/yearly/reading")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"text\":\"New book\"}")
        .assertThat()
        .hasStatusOk();
  }

  @Test
  void rejectsAMissingTextFieldWhenUpdatingAPanel() {
    create(mockMvc)
        .patch()
        .uri("/yearly/life-vision")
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
