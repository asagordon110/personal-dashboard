package com.projecttheme.weekly.application;

import java.time.Clock;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;

final class CurrentWeek {

  private CurrentWeek() {}

  static LocalDate mondayOf(Clock clock) {
    return LocalDate.now(clock).with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
  }
}
