package com.projecttheme.goals.adapter.in.web;

import com.projecttheme.goals.domain.Goal;
import com.projecttheme.goals.domain.LinkedComponent;
import java.time.LocalDate;

public record GoalResponse(
    long id,
    String title,
    LocalDate targetDate,
    LinkedComponent linkedComponent,
    int progressPercent,
    boolean completed) {

  public static GoalResponse from(Goal goal) {
    return new GoalResponse(
        goal.id(),
        goal.title(),
        goal.targetDate(),
        goal.linkedComponent(),
        goal.progressPercent(),
        goal.completed());
  }
}
