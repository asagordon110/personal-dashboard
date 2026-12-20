package com.projecttheme.training.domain;

/**
 * Flags deload weeks (SPEC.md 4.3: "every 4-6 weeks"), splitting that range down the middle.
 * Deliberately doesn't prescribe what changes during one yet - that's a judgment call for once
 * there's real training history to look at.
 */
public class DeloadSchedule {

  private static final int DELOAD_INTERVAL_WEEKS = 5;

  public boolean isDeloadWeek(int weekNumber) {
    return weekNumber % DELOAD_INTERVAL_WEEKS == 0;
  }
}
