package com.projecttheme.goals.adapter.in.web;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.assertj.MockMvcTester.create;

import com.projecttheme.goals.application.port.in.CompleteGoal;
import com.projecttheme.goals.application.port.in.CreateGoal;
import com.projecttheme.goals.application.port.in.GetGoals;
import com.projecttheme.goals.application.port.in.UpdateGoalProgress;
import com.projecttheme.goals.domain.Goal;
import com.projecttheme.goals.domain.LinkedComponent;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(GoalsController.class)
class GoalsControllerTest {

  @Autowired private MockMvc mockMvc;

  @MockitoBean private GetGoals getGoals;

  @MockitoBean private CreateGoal createGoal;

  @MockitoBean private UpdateGoalProgress updateGoalProgress;

  @MockitoBean private CompleteGoal completeGoal;

  @Test
  void listsGoals() {
    given(getGoals.getGoals())
        .willReturn(
            List.of(
                new Goal(
                    1,
                    "Save toward $10k",
                    LocalDate.of(2027, 12, 31),
                    LinkedComponent.MONEY,
                    0,
                    false)));

    create(mockMvc)
        .get()
        .uri("/goals")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$[0].title")
        .isEqualTo("Save toward $10k");
  }

  @Test
  void createsAGoal() {
    given(createGoal.createGoal("Learn Spanish", LocalDate.of(2026, 12, 31), null))
        .willReturn(new Goal(2, "Learn Spanish", LocalDate.of(2026, 12, 31), null, 0, false));

    create(mockMvc)
        .post()
        .uri("/goals")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"title\":\"Learn Spanish\",\"targetDate\":\"2026-12-31\"}")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$.title")
        .isEqualTo("Learn Spanish");
  }

  @Test
  void rejectsABlankTitleWhenCreating() {
    create(mockMvc)
        .post()
        .uri("/goals")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"title\":\"\",\"targetDate\":\"2026-12-31\"}")
        .assertThat()
        .hasStatus(HttpStatus.BAD_REQUEST);
  }

  @Test
  void updatesProgress() {
    given(updateGoalProgress.updateGoalProgress(1, 40))
        .willReturn(
            new Goal(
                1,
                "Save toward $10k",
                LocalDate.of(2027, 12, 31),
                LinkedComponent.MONEY,
                40,
                false));

    create(mockMvc)
        .patch()
        .uri("/goals/1/progress")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"progressPercent\":40}")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$.progressPercent")
        .isEqualTo(40);
  }

  @Test
  void rejectsOutOfRangeProgress() {
    create(mockMvc)
        .patch()
        .uri("/goals/1/progress")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"progressPercent\":101}")
        .assertThat()
        .hasStatus(HttpStatus.BAD_REQUEST);
  }

  @Test
  void completesAGoal() {
    given(completeGoal.completeGoal(1))
        .willReturn(
            new Goal(
                1,
                "Save toward $10k",
                LocalDate.of(2027, 12, 31),
                LinkedComponent.MONEY,
                40,
                true));

    create(mockMvc)
        .patch()
        .uri("/goals/1/complete")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$.completed")
        .isEqualTo(true);
  }
}
