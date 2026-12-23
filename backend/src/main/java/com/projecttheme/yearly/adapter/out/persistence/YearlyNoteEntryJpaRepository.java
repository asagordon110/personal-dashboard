package com.projecttheme.yearly.adapter.out.persistence;

import com.projecttheme.yearly.domain.YearlyNotePanel;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

interface YearlyNoteEntryJpaRepository extends JpaRepository<YearlyNoteEntryJpaEntity, Long> {

  List<YearlyNoteEntryJpaEntity> findByYearAndPanelOrderByCreatedAt(
      int year, YearlyNotePanel panel);
}
