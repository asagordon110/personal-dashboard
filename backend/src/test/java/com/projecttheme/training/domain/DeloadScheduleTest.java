package com.projecttheme.training.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class DeloadScheduleTest {

  private final DeloadSchedule deloadSchedule = new DeloadSchedule();

  @Test
  void weeksOneThroughFourAreNotDeload() {
    for (int week = 1; week <= 4; week++) {
      assertThat(deloadSchedule.isDeloadWeek(week)).as("week %d", week).isFalse();
    }
  }

  @Test
  void everyFifthWeekIsDeload() {
    assertThat(deloadSchedule.isDeloadWeek(5)).isTrue();
    assertThat(deloadSchedule.isDeloadWeek(10)).isTrue();
    assertThat(deloadSchedule.isDeloadWeek(15)).isTrue();
  }

  @Test
  void weeksBetweenDeloadsAreNotDeload() {
    assertThat(deloadSchedule.isDeloadWeek(6)).isFalse();
    assertThat(deloadSchedule.isDeloadWeek(9)).isFalse();
  }
}
