package com.projecttheme.training.application;

import com.projecttheme.training.application.port.in.GetExerciseHistory;
import com.projecttheme.training.application.port.out.TrainingSetRepository;
import com.projecttheme.training.domain.ExerciseHistory;
import com.projecttheme.training.domain.TrainingSet;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

/**
 * Double progression (SPEC.md 4.3): stay in the rep range; add weight once every set hits its top.
 */
@Service
public class GetExerciseHistoryService implements GetExerciseHistory {

  private static final BigDecimal PROGRESSION_INCREMENT_LB = BigDecimal.valueOf(5);

  private final TrainingSetRepository trainingSetRepository;

  public GetExerciseHistoryService(TrainingSetRepository trainingSetRepository) {
    this.trainingSetRepository = trainingSetRepository;
  }

  @Override
  public ExerciseHistory getExerciseHistory(String exerciseName) {
    List<TrainingSet> recentSets = trainingSetRepository.findMostRecentSessionSets(exerciseName);

    if (recentSets.isEmpty()) {
      return new ExerciseHistory(recentSets, Optional.empty());
    }

    BigDecimal lastWeightLb = recentSets.get(0).weightLb();
    boolean everySetHitTopOfRange =
        recentSets.stream().allMatch(set -> set.reps() >= set.repRangeHigh());
    BigDecimal suggestedNextWeightLb =
        everySetHitTopOfRange ? lastWeightLb.add(PROGRESSION_INCREMENT_LB) : lastWeightLb;

    return new ExerciseHistory(recentSets, Optional.of(suggestedNextWeightLb));
  }
}
