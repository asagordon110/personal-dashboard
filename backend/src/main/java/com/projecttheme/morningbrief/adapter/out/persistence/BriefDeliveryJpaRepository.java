package com.projecttheme.morningbrief.adapter.out.persistence;

import java.time.LocalDate;
import org.springframework.data.jpa.repository.JpaRepository;

interface BriefDeliveryJpaRepository extends JpaRepository<BriefDeliveryJpaEntity, Long> {

  boolean existsByDeliveryDate(LocalDate deliveryDate);
}
