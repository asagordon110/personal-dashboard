package com.projecttheme.training.adapter.in.web;

import com.projecttheme.training.domain.ExerciseHistory;
import java.math.BigDecimal;
import java.util.List;

public record ExerciseHistoryResponse(
    List<TrainingSetResponse> recentSets, BigDecimal suggestedNextWeightLb) {

  public static ExerciseHistoryResponse from(ExerciseHistory history) {
    List<TrainingSetResponse> recentSets =
        history.recentSets().stream().map(TrainingSetResponse::from).toList();
    return new ExerciseHistoryResponse(recentSets, history.suggestedNextWeightLb().orElse(null));
  }
}
