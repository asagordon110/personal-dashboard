package com.projecttheme.habits.adapter.out.persistence;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

interface HabitCheckInJpaRepository extends JpaRepository<HabitCheckInJpaEntity, Long> {

  Optional<HabitCheckInJpaEntity> findByHabitIdAndCheckDate(Long habitId, LocalDate checkDate);

  List<HabitCheckInJpaEntity> findByHabitIdAndCheckDateBetween(
      Long habitId, LocalDate start, LocalDate end);
}
