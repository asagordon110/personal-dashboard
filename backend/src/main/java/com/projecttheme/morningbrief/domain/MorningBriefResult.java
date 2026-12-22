package com.projecttheme.morningbrief.domain;

import java.time.LocalDate;

public record MorningBriefResult(MorningBriefOutcome outcome, LocalDate date) {

  public static MorningBriefResult sent(LocalDate date) {
    return new MorningBriefResult(MorningBriefOutcome.SENT, date);
  }

  public static MorningBriefResult alreadySentToday(LocalDate date) {
    return new MorningBriefResult(MorningBriefOutcome.ALREADY_SENT_TODAY, date);
  }
}
