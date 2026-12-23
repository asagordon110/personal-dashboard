package com.projecttheme.goals.application;

import com.projecttheme.goals.application.port.in.GetGoalsByTargetDateRange;
import com.projecttheme.goals.application.port.out.GoalRepository;
import com.projecttheme.goals.domain.Goal;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class GetGoalsByTargetDateRangeService implements GetGoalsByTargetDateRange {

  private final GoalRepository goalRepository;

  public GetGoalsByTargetDateRangeService(GoalRepository goalRepository) {
    this.goalRepository = goalRepository;
  }

  @Override
  public List<Goal> getGoalsByTargetDateRange(LocalDate start, LocalDate end) {
    return goalRepository.findByTargetDateBetween(start, end).stream()
        .filter(goal -> !goal.completed())
        .toList();
  }
}
