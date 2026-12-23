package com.projecttheme.quarterly.domain;

import java.time.LocalDate;

/** The calendar quarter (1-4) and year a date falls in. */
public final class CurrentQuarter {

  private CurrentQuarter() {}

  public static int yearOf(LocalDate date) {
    return date.getYear();
  }

  public static int quarterOf(LocalDate date) {
    return ((date.getMonthValue() - 1) / 3) + 1;
  }

  public static LocalDate startOf(int year, int quarter) {
    int startMonth = ((quarter - 1) * 3) + 1;
    return LocalDate.of(year, startMonth, 1);
  }

  public static LocalDate endOf(int year, int quarter) {
    return startOf(year, quarter).plusMonths(3).minusDays(1);
  }
}
