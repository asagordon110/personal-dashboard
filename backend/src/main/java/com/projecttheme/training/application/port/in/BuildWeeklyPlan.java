package com.projecttheme.training.application.port.in;

import com.projecttheme.training.domain.SessionType;
import com.projecttheme.training.domain.TrainingGoal;
import java.util.List;

public interface BuildWeeklyPlan {

  List<SessionType> buildWeeklyPlan(TrainingGoal goal, int liftDays, int cardioDays);
}
