package com.projecttheme.goals.application;

import com.projecttheme.goals.application.port.in.CompleteGoal;
import com.projecttheme.goals.application.port.out.GoalRepository;
import com.projecttheme.goals.domain.Goal;
import org.springframework.stereotype.Service;

@Service
public class CompleteGoalService implements CompleteGoal {

  private final GoalRepository goalRepository;

  public CompleteGoalService(GoalRepository goalRepository) {
    this.goalRepository = goalRepository;
  }

  @Override
  public Goal completeGoal(long id) {
    goalRepository.complete(id);
    return goalRepository
        .findById(id)
        .orElseThrow(() -> new IllegalStateException("Goal not found after completion: " + id));
  }
}
