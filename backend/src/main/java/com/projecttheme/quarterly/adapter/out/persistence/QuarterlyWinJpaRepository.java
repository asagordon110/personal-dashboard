package com.projecttheme.quarterly.adapter.out.persistence;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

interface QuarterlyWinJpaRepository extends JpaRepository<QuarterlyWinJpaEntity, Long> {

  List<QuarterlyWinJpaEntity> findByPeriodKeyOrderByCreatedAt(String periodKey);
}
