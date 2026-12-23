package com.projecttheme.goals.adapter.out.persistence;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

interface GoalJpaRepository extends JpaRepository<GoalJpaEntity, Long> {

  List<GoalJpaEntity> findByTargetDateBetween(LocalDate start, LocalDate end);
}
