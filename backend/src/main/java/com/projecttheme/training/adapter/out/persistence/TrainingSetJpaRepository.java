package com.projecttheme.training.adapter.out.persistence;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

interface TrainingSetJpaRepository extends JpaRepository<TrainingSetJpaEntity, Long> {

  Optional<TrainingSetJpaEntity> findTopByExerciseNameOrderBySessionDateDesc(String exerciseName);

  List<TrainingSetJpaEntity> findByExerciseNameAndSessionDate(
      String exerciseName, LocalDate sessionDate);

  List<TrainingSetJpaEntity> findAllByOrderBySessionDateDescIdDesc(Pageable pageable);
}
