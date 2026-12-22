package com.projecttheme.habits.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

interface HabitJpaRepository extends JpaRepository<HabitJpaEntity, Long> {}
