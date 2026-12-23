package com.projecttheme.quarterly.adapter.in.web;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.assertj.MockMvcTester.create;

import com.projecttheme.quarterly.application.port.in.AddQuarterlyImprovementEntry;
import com.projecttheme.quarterly.application.port.in.AddQuarterlyReadingEntry;
import com.projecttheme.quarterly.application.port.in.AddQuarterlyWin;
import com.projecttheme.quarterly.application.port.in.GetQuarterlyReview;
import com.projecttheme.quarterly.domain.QuarterlyReview;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(QuarterlyController.class)
class QuarterlyControllerTest {

  @Autowired private MockMvc mockMvc;

  @MockitoBean private GetQuarterlyReview getQuarterlyReview;

  @MockitoBean private AddQuarterlyReadingEntry addQuarterlyReadingEntry;

  @MockitoBean private AddQuarterlyImprovementEntry addQuarterlyImprovementEntry;

  @MockitoBean private AddQuarterlyWin addQuarterlyWin;

  @Test
  void getsTheCurrentQuarterlyReview() {
    given(getQuarterlyReview.getQuarterlyReview())
        .willReturn(
            new QuarterlyReview(
                2026,
                4,
                List.of("Reading Atomic Habits"),
                List.of(),
                List.of("Shipped dashboard"),
                List.of(),
                List.of()));

    create(mockMvc)
        .get()
        .uri("/quarterly")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$.readingEntries[0]")
        .isEqualTo("Reading Atomic Habits");
  }

  @Test
  void addsAReadingEntry() {
    given(addQuarterlyReadingEntry.addQuarterlyReadingEntry("New notes"))
        .willReturn(
            new QuarterlyReview(
                2026, 4, List.of("New notes"), List.of(), List.of(), List.of(), List.of()));

    create(mockMvc)
        .post()
        .uri("/quarterly/reading-entries")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"text\":\"New notes\"}")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$.readingEntries[0]")
        .isEqualTo("New notes");
  }

  @Test
  void addsAnImprovementEntry() {
    given(addQuarterlyImprovementEntry.addQuarterlyImprovementEntry("Sleep earlier"))
        .willReturn(
            new QuarterlyReview(
                2026, 4, List.of(), List.of("Sleep earlier"), List.of(), List.of(), List.of()));

    create(mockMvc)
        .post()
        .uri("/quarterly/improvement-entries")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"text\":\"Sleep earlier\"}")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$.improvementEntries[0]")
        .isEqualTo("Sleep earlier");
  }

  @Test
  void addsAWin() {
    given(addQuarterlyWin.addQuarterlyWin("Ran a 10k"))
        .willReturn(
            new QuarterlyReview(
                2026, 4, List.of(), List.of(), List.of("Ran a 10k"), List.of(), List.of()));

    create(mockMvc)
        .post()
        .uri("/quarterly/wins")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"text\":\"Ran a 10k\"}")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$.wins[0]")
        .isEqualTo("Ran a 10k");
  }

  @Test
  void rejectsABlankWin() {
    create(mockMvc)
        .post()
        .uri("/quarterly/wins")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"text\":\"\"}")
        .assertThat()
        .hasStatus(HttpStatus.BAD_REQUEST);
  }
}
