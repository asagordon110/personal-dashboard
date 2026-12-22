package com.projecttheme.training.adapter.out.persistence;

import com.projecttheme.training.application.port.out.TrainingSetRepository;
import com.projecttheme.training.domain.TrainingSet;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

@Component
public class TrainingSetRepositoryAdapter implements TrainingSetRepository {

  private final TrainingSetJpaRepository jpaRepository;

  public TrainingSetRepositoryAdapter(TrainingSetJpaRepository jpaRepository) {
    this.jpaRepository = jpaRepository;
  }

  @Override
  public void save(TrainingSet set) {
    jpaRepository.save(
        new TrainingSetJpaEntity(
            set.date(),
            set.exerciseName(),
            set.setNumber(),
            set.reps(),
            set.weightLb(),
            set.repRangeLow(),
            set.repRangeHigh()));
  }

  @Override
  public List<TrainingSet> findRecent(int limit) {
    return jpaRepository.findAllByOrderBySessionDateDescIdDesc(PageRequest.of(0, limit)).stream()
        .map(TrainingSetRepositoryAdapter::toDomain)
        .toList();
  }

  @Override
  public List<TrainingSet> findMostRecentSessionSets(String exerciseName) {
    return jpaRepository
        .findTopByExerciseNameOrderBySessionDateDesc(exerciseName)
        .map(latest ->
            jpaRepository.findByExerciseNameAndSessionDate(exerciseName, latest.getSessionDate()))
        .orElseGet(List::of)
        .stream()
        .map(TrainingSetRepositoryAdapter::toDomain)
        .toList();
  }

  @Override
  public List<TrainingSet> findBySessionDate(LocalDate date) {
    return jpaRepository.findBySessionDate(date).stream()
        .map(TrainingSetRepositoryAdapter::toDomain)
        .toList();
  }

  @Override
  public List<LocalDate> findDistinctSessionDatesBetween(LocalDate start, LocalDate end) {
    return jpaRepository.findDistinctSessionDatesBetween(start, end);
  }

  private static TrainingSet toDomain(TrainingSetJpaEntity entity) {
    return new TrainingSet(
        entity.getSessionDate(),
        entity.getExerciseName(),
        entity.getSetNumber(),
        entity.getReps(),
        entity.getWeightLb(),
        entity.getRepRangeLow(),
        entity.getRepRangeHigh());
  }
}
