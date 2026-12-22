package com.projecttheme.training.application.port.out;

import com.projecttheme.training.domain.TrainingSet;
import java.time.LocalDate;
import java.util.List;

public interface TrainingSetRepository {

  void save(TrainingSet set);

  List<TrainingSet> findRecent(int limit);

  /** All sets sharing the given exercise's most-recently-logged date, or empty if none logged. */
  List<TrainingSet> findMostRecentSessionSets(String exerciseName);

  List<TrainingSet> findBySessionDate(LocalDate date);

  List<LocalDate> findDistinctSessionDatesBetween(LocalDate start, LocalDate end);
}
