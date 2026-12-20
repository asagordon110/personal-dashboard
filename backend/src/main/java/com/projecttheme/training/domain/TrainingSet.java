package com.projecttheme.training.domain;

import java.math.BigDecimal;
import java.time.LocalDate;

public record TrainingSet(
    LocalDate date,
    String exerciseName,
    int setNumber,
    int reps,
    BigDecimal weightLb,
    int repRangeLow,
    int repRangeHigh) {}
