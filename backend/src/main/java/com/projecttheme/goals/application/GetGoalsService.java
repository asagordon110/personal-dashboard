package com.projecttheme.goals.application;

import com.projecttheme.goals.application.port.in.GetGoals;
import com.projecttheme.goals.application.port.out.GoalRepository;
import com.projecttheme.goals.domain.Goal;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class GetGoalsService implements GetGoals {

  private final GoalRepository goalRepository;

  public GetGoalsService(GoalRepository goalRepository) {
    this.goalRepository = goalRepository;
  }

  @Override
  public List<Goal> getGoals() {
    return goalRepository.findAll().stream().filter(goal -> !goal.completed()).toList();
  }
}
