package com.projecttheme.training.adapter.in.web;

import com.projecttheme.training.application.port.in.BuildWeeklyPlan;
import com.projecttheme.training.application.port.in.GetDeloadStatus;
import com.projecttheme.training.application.port.in.GetExerciseHistory;
import com.projecttheme.training.application.port.in.LogTrainingSet;
import com.projecttheme.training.domain.SessionType;
import com.projecttheme.training.domain.TrainingGoal;
import com.projecttheme.training.domain.TrainingSet;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import java.util.List;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/training", produces = MediaType.APPLICATION_JSON_VALUE)
public class TrainingController {

  private final BuildWeeklyPlan buildWeeklyPlan;
  private final GetDeloadStatus getDeloadStatus;
  private final LogTrainingSet logTrainingSet;
  private final GetExerciseHistory getExerciseHistory;

  public TrainingController(
      BuildWeeklyPlan buildWeeklyPlan,
      GetDeloadStatus getDeloadStatus,
      LogTrainingSet logTrainingSet,
      GetExerciseHistory getExerciseHistory) {
    this.buildWeeklyPlan = buildWeeklyPlan;
    this.getDeloadStatus = getDeloadStatus;
    this.logTrainingSet = logTrainingSet;
    this.getExerciseHistory = getExerciseHistory;
  }

  @GetMapping("/plan")
  public WeeklyPlanResponse plan(
      @RequestParam TrainingGoal goal,
      @RequestParam @Min(3) @Max(5) int liftDays,
      @RequestParam @Min(0) @Max(3) int cardioDays,
      @RequestParam @Min(1) int week) {
    List<SessionType> sessions = buildWeeklyPlan.buildWeeklyPlan(goal, liftDays, cardioDays);
    return new WeeklyPlanResponse(sessions, getDeloadStatus.isDeloadWeek(week));
  }

  @PostMapping("/sets")
  public TrainingSetResponse logSet(@Valid @RequestBody TrainingSetRequest request) {
    TrainingSet saved =
        logTrainingSet.logTrainingSet(
            new TrainingSet(
                request.date(),
                request.exerciseName(),
                request.setNumber(),
                request.reps(),
                request.weightLb(),
                request.repRangeLow(),
                request.repRangeHigh()));
    return TrainingSetResponse.from(saved);
  }

  @GetMapping("/sets")
  public ExerciseHistoryResponse exerciseHistory(@RequestParam @NotBlank String exercise) {
    return ExerciseHistoryResponse.from(getExerciseHistory.getExerciseHistory(exercise));
  }
}
