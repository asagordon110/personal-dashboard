package com.projecttheme.morningbrief.application;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.calendar.domain.CalendarView;
import com.projecttheme.goals.domain.Goal;
import com.projecttheme.goals.domain.LinkedComponent;
import com.projecttheme.morningbrief.domain.MorningBriefPreview;
import com.projecttheme.morningbrief.domain.NotableEmail;
import com.projecttheme.nutrition.domain.NutritionTargets;
import com.projecttheme.today.application.port.in.GetTodaySummary;
import com.projecttheme.today.domain.TodaySummary;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import org.junit.jupiter.api.Test;

class PreviewMorningBriefServiceTest {

  private static final Clock FIXED_CLOCK =
      Clock.fixed(Instant.parse("2026-12-22T11:00:00Z"), ZoneId.of("America/Chicago"));
  private static final LocalDate TODAY = LocalDate.of(2026, 12, 22);

  private final GetTodaySummary getTodaySummary =
      () ->
          new TodaySummary(
              TODAY,
              new CalendarView(List.of(), List.of()),
              List.of(),
              new NutritionTargets(3000, 180, 428, 63),
              List.of(
                  new Goal(
                      1L,
                      "Save $10k",
                      LocalDate.of(2027, 12, 31),
                      LinkedComponent.MONEY,
                      40,
                      false)));

  @Test
  void rendersTheBriefWithoutSendingOrRecordingDelivery() {
    PreviewMorningBriefService service =
        new PreviewMorningBriefService(
            new MorningBriefComposer(
                FIXED_CLOCK,
                getTodaySummary,
                () -> List.of(new NotableEmail("boss@work.com", "Project update"))));

    MorningBriefPreview preview = service.previewMorningBrief();

    assertThat(preview.subject()).isEqualTo("Morning brief - 2026-12-22");
    assertThat(preview.body()).contains("Save $10k", "boss@work.com", "Project update");
  }

  @Test
  void worksEvenWhenTodaysBriefAlreadySent() {
    // No delivery-repository dependency at all - previewing must always work, with no dedup check.
    PreviewMorningBriefService service =
        new PreviewMorningBriefService(
            new MorningBriefComposer(FIXED_CLOCK, getTodaySummary, List::of));

    MorningBriefPreview preview = service.previewMorningBrief();

    assertThat(preview.subject()).isEqualTo("Morning brief - 2026-12-22");
  }
}
