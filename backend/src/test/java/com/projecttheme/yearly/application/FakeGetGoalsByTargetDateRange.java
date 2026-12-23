package com.projecttheme.yearly.application;

import com.projecttheme.goals.application.port.in.GetGoalsByTargetDateRange;
import com.projecttheme.goals.domain.Goal;
import java.time.LocalDate;
import java.util.List;

class FakeGetGoalsByTargetDateRange implements GetGoalsByTargetDateRange {

  List<Goal> goals = List.of();
  LocalDate requestedStart;
  LocalDate requestedEnd;

  @Override
  public List<Goal> getGoalsByTargetDateRange(LocalDate start, LocalDate end) {
    requestedStart = start;
    requestedEnd = end;
    return goals;
  }
}
