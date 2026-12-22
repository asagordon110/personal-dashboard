package com.projecttheme.yearly.adapter.out.persistence;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

interface YearlyWinJpaRepository extends JpaRepository<YearlyWinJpaEntity, Long> {

  List<YearlyWinJpaEntity> findAllByYearOrderByCreatedAtAsc(int year);
}
