package com.projecttheme.goals.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

interface GoalJpaRepository extends JpaRepository<GoalJpaEntity, Long> {}
