package com.projecttheme.goals.adapter.in.web;

import com.projecttheme.goals.application.port.in.CompleteGoal;
import com.projecttheme.goals.application.port.in.CreateGoal;
import com.projecttheme.goals.application.port.in.GetGoals;
import com.projecttheme.goals.application.port.in.UpdateGoalProgress;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/goals", produces = MediaType.APPLICATION_JSON_VALUE)
public class GoalsController {

  private final GetGoals getGoals;
  private final CreateGoal createGoal;
  private final UpdateGoalProgress updateGoalProgress;
  private final CompleteGoal completeGoal;

  public GoalsController(
      GetGoals getGoals,
      CreateGoal createGoal,
      UpdateGoalProgress updateGoalProgress,
      CompleteGoal completeGoal) {
    this.getGoals = getGoals;
    this.createGoal = createGoal;
    this.updateGoalProgress = updateGoalProgress;
    this.completeGoal = completeGoal;
  }

  @GetMapping
  public List<GoalResponse> list() {
    return getGoals.getGoals().stream().map(GoalResponse::from).toList();
  }

  @PostMapping
  public GoalResponse create(@Valid @RequestBody CreateGoalRequest request) {
    return GoalResponse.from(
        createGoal.createGoal(request.title(), request.targetDate(), request.linkedComponent()));
  }

  @PatchMapping("/{id}/progress")
  public GoalResponse updateProgress(
      @PathVariable long id, @Valid @RequestBody UpdateGoalProgressRequest request) {
    return GoalResponse.from(updateGoalProgress.updateGoalProgress(id, request.progressPercent()));
  }

  @PatchMapping("/{id}/complete")
  public GoalResponse complete(@PathVariable long id) {
    return GoalResponse.from(completeGoal.completeGoal(id));
  }
}
