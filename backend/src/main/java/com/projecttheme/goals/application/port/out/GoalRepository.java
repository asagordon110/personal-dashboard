package com.projecttheme.goals.application.port.out;

import com.projecttheme.goals.domain.Goal;
import com.projecttheme.goals.domain.LinkedComponent;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface GoalRepository {

  List<Goal> findAll();

  Optional<Goal> findById(long id);

  void updateProgress(long id, int progressPercent);

  Goal create(String title, LocalDate targetDate, LinkedComponent linkedComponent);

  void complete(long id);

  List<Goal> findByTargetDateBetween(LocalDate start, LocalDate end);
}
