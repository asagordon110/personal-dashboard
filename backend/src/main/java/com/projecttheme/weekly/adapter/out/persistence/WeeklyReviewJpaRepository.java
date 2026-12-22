package com.projecttheme.weekly.adapter.out.persistence;

import java.time.LocalDate;
import org.springframework.data.jpa.repository.JpaRepository;

interface WeeklyReviewJpaRepository extends JpaRepository<WeeklyReviewJpaEntity, LocalDate> {}
