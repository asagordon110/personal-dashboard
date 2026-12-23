package com.projecttheme.goals.application.port.in;

import com.projecttheme.goals.domain.Goal;
import java.time.LocalDate;
import java.util.List;

public interface GetGoalsByTargetDateRange {

  List<Goal> getGoalsByTargetDateRange(LocalDate start, LocalDate end);
}
