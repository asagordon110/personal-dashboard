package com.projecttheme.morningbrief.application;

import com.projecttheme.morningbrief.application.port.out.NotableEmailSource;
import com.projecttheme.today.application.port.in.GetTodaySummary;
import java.time.Clock;
import java.time.LocalDate;
import org.springframework.stereotype.Component;

/**
 * Shared by {@link SendMorningBriefService} and {@link PreviewMorningBriefService} so the
 * compose-then-render pipeline exists in exactly one place.
 */
@Component
class MorningBriefComposer {

  private final Clock clock;
  private final GetTodaySummary getTodaySummary;
  private final NotableEmailSource notableEmailSource;

  MorningBriefComposer(
      Clock clock, GetTodaySummary getTodaySummary, NotableEmailSource notableEmailSource) {
    this.clock = clock;
    this.getTodaySummary = getTodaySummary;
    this.notableEmailSource = notableEmailSource;
  }

  ComposedBrief compose() {
    LocalDate today = LocalDate.now(clock);
    String subject = BriefRenderer.renderSubject(today);
    String body =
        BriefRenderer.renderBody(
            getTodaySummary.getTodaySummary(), notableEmailSource.findRecentPrimaryUnread());
    return new ComposedBrief(today, subject, body);
  }

  record ComposedBrief(LocalDate date, String subject, String body) {}
}
