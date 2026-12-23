package com.projecttheme.goals.application;

import com.projecttheme.goals.application.port.in.CreateGoal;
import com.projecttheme.goals.application.port.out.GoalRepository;
import com.projecttheme.goals.domain.Goal;
import com.projecttheme.goals.domain.LinkedComponent;
import java.time.LocalDate;
import org.springframework.stereotype.Service;

@Service
public class CreateGoalService implements CreateGoal {

  private final GoalRepository goalRepository;

  public CreateGoalService(GoalRepository goalRepository) {
    this.goalRepository = goalRepository;
  }

  @Override
  public Goal createGoal(String title, LocalDate targetDate, LinkedComponent linkedComponent) {
    if (title == null || title.isBlank()) {
      throw new IllegalArgumentException("title must not be blank");
    }
    if (targetDate == null) {
      throw new IllegalArgumentException("targetDate must not be null");
    }
    return goalRepository.create(title, targetDate, linkedComponent);
  }
}
