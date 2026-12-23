package com.projecttheme.goals.application.port.in;

import com.projecttheme.goals.domain.Goal;
import com.projecttheme.goals.domain.LinkedComponent;
import java.time.LocalDate;

public interface CreateGoal {

  Goal createGoal(String title, LocalDate targetDate, LinkedComponent linkedComponent);
}
