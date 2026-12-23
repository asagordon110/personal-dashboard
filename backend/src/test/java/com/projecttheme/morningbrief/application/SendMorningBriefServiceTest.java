package com.projecttheme.morningbrief.application;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.calendar.domain.CalendarView;
import com.projecttheme.goals.domain.Goal;
import com.projecttheme.goals.domain.LinkedComponent;
import com.projecttheme.morningbrief.domain.MorningBriefOutcome;
import com.projecttheme.morningbrief.domain.MorningBriefResult;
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

class SendMorningBriefServiceTest {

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
  void sendsTheBriefAndRecordsDeliveryWhenNotAlreadySentToday() {
    FakeBriefDeliveryRepository deliveryRepository = new FakeBriefDeliveryRepository();
    String[] sent = new String[2];
    SendMorningBriefService service =
        new SendMorningBriefService(
            FIXED_CLOCK,
            new MorningBriefComposer(FIXED_CLOCK, getTodaySummary, () -> List.of()),
            deliveryRepository,
            (subject, body) -> {
              sent[0] = subject;
              sent[1] = body;
            });

    MorningBriefResult result = service.sendMorningBrief();

    assertThat(result).isEqualTo(MorningBriefResult.sent(TODAY));
    assertThat(sent[0]).isEqualTo("Morning brief - 2026-12-22");
    assertThat(sent[1]).contains("Save $10k");
    assertThat(deliveryRepository.existsForDate(TODAY)).isTrue();
  }

  @Test
  void doesNothingWhenAlreadySentToday() {
    FakeBriefDeliveryRepository deliveryRepository = new FakeBriefDeliveryRepository();
    deliveryRepository.recordDelivery(TODAY, Instant.now());
    SendMorningBriefService service =
        new SendMorningBriefService(
            FIXED_CLOCK,
            new MorningBriefComposer(FIXED_CLOCK, getTodaySummary, () -> List.of()),
            deliveryRepository,
            (subject, body) -> {
              throw new AssertionError("Notifier should not be called when already sent today");
            });

    MorningBriefResult result = service.sendMorningBrief();

    assertThat(result.outcome()).isEqualTo(MorningBriefOutcome.ALREADY_SENT_TODAY);
    assertThat(result.date()).isEqualTo(TODAY);
  }

  @Test
  void includesNotableEmailsInTheSentBody() {
    FakeBriefDeliveryRepository deliveryRepository = new FakeBriefDeliveryRepository();
    String[] sent = new String[2];
    SendMorningBriefService service =
        new SendMorningBriefService(
            FIXED_CLOCK,
            new MorningBriefComposer(
                FIXED_CLOCK,
                getTodaySummary,
                () -> List.of(new NotableEmail("boss@work.com", "Project update"))),
            deliveryRepository,
            (subject, body) -> {
              sent[0] = subject;
              sent[1] = body;
            });

    service.sendMorningBrief();

    assertThat(sent[1]).contains("boss@work.com", "Project update");
  }
}
