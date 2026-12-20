package com.projecttheme.nutrition.adapter.out.persistence;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

interface WeightEntryJpaRepository extends JpaRepository<WeightEntryJpaEntity, Long> {

  Optional<WeightEntryJpaEntity> findByEntryDate(LocalDate entryDate);

  List<WeightEntryJpaEntity> findAllByOrderByEntryDateAsc();

  List<WeightEntryJpaEntity> findByEntryDateGreaterThanEqualOrderByEntryDateAsc(
      LocalDate earliestDate);

  Optional<WeightEntryJpaEntity> findTopByOrderByEntryDateDesc();
}
