package com.projecttheme.goals.application.port.in;

import com.projecttheme.goals.domain.Goal;
import java.util.List;

public interface GetGoals {

  List<Goal> getGoals();
}
