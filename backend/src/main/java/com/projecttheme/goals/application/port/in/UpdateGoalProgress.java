package com.projecttheme.goals.application.port.in;

import com.projecttheme.goals.domain.Goal;

public interface UpdateGoalProgress {

  Goal updateGoalProgress(long goalId, int progressPercent);
}
