package com.projecttheme.goals.application.port.out;

import com.projecttheme.goals.domain.Goal;
import java.util.List;
import java.util.Optional;

public interface GoalRepository {

  List<Goal> findAll();

  Optional<Goal> findById(long id);

  void updateProgress(long id, int progressPercent);
}
