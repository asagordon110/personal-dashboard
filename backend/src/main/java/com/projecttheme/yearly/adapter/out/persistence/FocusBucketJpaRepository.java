package com.projecttheme.yearly.adapter.out.persistence;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

interface FocusBucketJpaRepository extends JpaRepository<FocusBucketJpaEntity, Long> {

  List<FocusBucketJpaEntity> findAllByYearOrderByIdAsc(int year);
}
