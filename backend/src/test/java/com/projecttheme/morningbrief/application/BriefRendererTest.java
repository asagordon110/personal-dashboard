package com.projecttheme.morningbrief.application;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.calendar.domain.CalendarEvent;
import com.projecttheme.calendar.domain.CalendarProvider;
import com.projecttheme.calendar.domain.CalendarView;
import com.projecttheme.goals.domain.Goal;
import com.projecttheme.goals.domain.LinkedComponent;
import com.projecttheme.morningbrief.domain.NotableEmail;
import com.projecttheme.nutrition.domain.NutritionTargets;
import com.projecttheme.today.domain.TodaySummary;
import com.projecttheme.training.domain.TrainingSet;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;

class BriefRendererTest {

  private static final LocalDate TODAY = LocalDate.of(2026, 12, 22);

  @Test
  void rendersASubjectContainingTheDate() {
    assertThat(BriefRenderer.renderSubject(TODAY)).isEqualTo("Morning brief - 2026-12-22");
  }

  @Test
  void rendersAllSectionsWhenEverythingIsPresent() {
    TodaySummary summary =
        new TodaySummary(
            TODAY,
            new CalendarView(
                List.of(
                    new CalendarEvent(
                        "e1",
                        "Dentist",
                        Instant.parse("2026-12-22T15:00:00Z"),
                        Instant.parse("2026-12-22T16:00:00Z"),
                        CalendarProvider.GOOGLE)),
                List.of()),
            List.of(new TrainingSet(TODAY, "Bench Press", 1, 8, new BigDecimal("135"), 6, 10)),
            new NutritionTargets(3000, 180, 428, 63),
            List.of(
                new Goal(
                    1L,
                    "Save $10k",
                    LocalDate.of(2027, 12, 31),
                    LinkedComponent.MONEY,
                    40,
                    false)));
    List<NotableEmail> notableEmails = List.of(new NotableEmail("boss@work.com", "Project update"));

    String body = BriefRenderer.renderBody(summary, notableEmails);

    assertThat(body).contains("Dentist");
    assertThat(body).contains("Bench Press");
    assertThat(body).contains("8 reps");
    assertThat(body).contains("135");
    assertThat(body).contains("3000 kcal");
    assertThat(body).contains("180g protein");
    assertThat(body).contains("Save $10k");
    assertThat(body).contains("40%");
    assertThat(body).contains("boss@work.com");
    assertThat(body).contains("Project update");
  }

  @Test
  void rendersFriendlyPlaceholdersWhenEverythingIsEmpty() {
    TodaySummary summary =
        new TodaySummary(
            TODAY,
            new CalendarView(List.of(), List.of()),
            List.of(),
            new NutritionTargets(3000, 180, 428, 63),
            List.of());

    String body = BriefRenderer.renderBody(summary, List.of());

    assertThat(body).contains("No events today");
    assertThat(body).contains("No training logged yet today");
    assertThat(body).contains("No notable emails");
  }
}
