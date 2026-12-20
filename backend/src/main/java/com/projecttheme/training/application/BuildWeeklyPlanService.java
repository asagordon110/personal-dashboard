package com.projecttheme.training.application;

import com.projecttheme.training.application.port.in.BuildWeeklyPlan;
import com.projecttheme.training.domain.SessionType;
import com.projecttheme.training.domain.SplitBuilder;
import com.projecttheme.training.domain.TrainingGoal;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class BuildWeeklyPlanService implements BuildWeeklyPlan {

  private final SplitBuilder splitBuilder;

  public BuildWeeklyPlanService(SplitBuilder splitBuilder) {
    this.splitBuilder = splitBuilder;
  }

  @Override
  public List<SessionType> buildWeeklyPlan(TrainingGoal goal, int liftDays, int cardioDays) {
    return splitBuilder.buildWeeklyPlan(goal, liftDays, cardioDays);
  }
}
