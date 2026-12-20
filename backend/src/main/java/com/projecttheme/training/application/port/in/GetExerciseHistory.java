package com.projecttheme.training.application.port.in;

import com.projecttheme.training.domain.ExerciseHistory;

public interface GetExerciseHistory {

  ExerciseHistory getExerciseHistory(String exerciseName);
}
