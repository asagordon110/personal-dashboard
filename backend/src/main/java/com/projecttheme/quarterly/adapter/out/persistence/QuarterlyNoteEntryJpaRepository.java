package com.projecttheme.quarterly.adapter.out.persistence;

import com.projecttheme.quarterly.domain.QuarterlyNotePanel;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

interface QuarterlyNoteEntryJpaRepository extends JpaRepository<QuarterlyNoteEntryJpaEntity, Long> {

  List<QuarterlyNoteEntryJpaEntity> findByPeriodKeyAndPanelOrderByCreatedAt(
      String periodKey, QuarterlyNotePanel panel);
}
