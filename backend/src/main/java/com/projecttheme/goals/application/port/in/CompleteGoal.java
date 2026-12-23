package com.projecttheme.goals.application.port.in;

import com.projecttheme.goals.domain.Goal;

public interface CompleteGoal {

  Goal completeGoal(long id);
}
