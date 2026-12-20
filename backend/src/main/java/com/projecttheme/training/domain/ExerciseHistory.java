package com.projecttheme.training.domain;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public record ExerciseHistory(
    List<TrainingSet> recentSets, Optional<BigDecimal> suggestedNextWeightLb) {}
