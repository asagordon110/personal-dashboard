package com.projecttheme.goals.application;

import com.projecttheme.goals.application.port.in.UpdateGoalProgress;
import com.projecttheme.goals.application.port.out.GoalRepository;
import com.projecttheme.goals.domain.Goal;
import org.springframework.stereotype.Service;

@Service
public class UpdateGoalProgressService implements UpdateGoalProgress {

  private final GoalRepository goalRepository;

  public UpdateGoalProgressService(GoalRepository goalRepository) {
    this.goalRepository = goalRepository;
  }

  @Override
  public Goal updateGoalProgress(long goalId, int progressPercent) {
    if (progressPercent < 0 || progressPercent > 100) {
      throw new IllegalArgumentException("progressPercent must be 0-100: " + progressPercent);
    }
    goalRepository.updateProgress(goalId, progressPercent);
    return goalRepository
        .findById(goalId)
        .orElseThrow(() -> new IllegalStateException("Goal not found after update: " + goalId));
  }
}
