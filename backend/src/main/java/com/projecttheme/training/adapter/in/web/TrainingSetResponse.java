package com.projecttheme.training.adapter.in.web;

import com.projecttheme.training.domain.TrainingSet;
import java.math.BigDecimal;
import java.time.LocalDate;

public record TrainingSetResponse(
    LocalDate date,
    String exerciseName,
    int setNumber,
    int reps,
    BigDecimal weightLb,
    int repRangeLow,
    int repRangeHigh) {

  public static TrainingSetResponse from(TrainingSet set) {
    return new TrainingSetResponse(
        set.date(),
        set.exerciseName(),
        set.setNumber(),
        set.reps(),
        set.weightLb(),
        set.repRangeLow(),
        set.repRangeHigh());
  }
}
