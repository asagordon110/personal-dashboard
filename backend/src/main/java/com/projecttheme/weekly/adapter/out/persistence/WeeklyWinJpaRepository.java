package com.projecttheme.weekly.adapter.out.persistence;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

interface WeeklyWinJpaRepository extends JpaRepository<WeeklyWinJpaEntity, Long> {

  List<WeeklyWinJpaEntity> findByWeekStartOrderByCreatedAtAsc(LocalDate weekStart);
}
